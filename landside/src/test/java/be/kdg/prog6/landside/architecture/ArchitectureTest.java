package be.kdg.prog6.landside.architecture;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.library.Architectures;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

@AnalyzeClasses(packages = "be.kdg.prog6.landside", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {
    private static final String DOMAIN_LAYER = "be.kdg.prog6.landside.domain..";
    private static final String ADAPTER_LAYER = "be.kdg.prog6.landside.adapters..";
    private static final String CORE_LAYER = "be.kdg.prog6.landside.core..";
    private static final String PORT_LAYER = "be.kdg.prog6.landside.port..";
    private static final String IN_ADAPTER_LAYER = "be.kdg.prog6.landside.adapters.in..";
    private static final String USE_CASE_LAYER = "be.kdg.prog6.landside.port.in..";

    @ArchTest
    static final ArchRule inAdaptersShouldUseUseCases =
            classes().that().resideInAPackage(IN_ADAPTER_LAYER).and().haveSimpleNameEndingWith("Controller")
                    .should().dependOnClassesThat().resideInAPackage(USE_CASE_LAYER);

    @ArchTest
    static final ArchRule domainShouldNotDependOnAnyOtherLayerRule =
            noClasses().that().resideInAPackage(DOMAIN_LAYER)
                    .should().dependOnClassesThat().resideInAnyPackage(
                            ADAPTER_LAYER,
                            PORT_LAYER,
                            CORE_LAYER
                    )
                    .because("This conflicts with hexagonal architecture: Domain should not depend on other layers.");

    @ArchTest
    static final ArchRule coreShouldNotDependOnAdapterLayer =
            noClasses().that().resideInAPackage(CORE_LAYER)
                    .should().dependOnClassesThat().resideInAPackage(ADAPTER_LAYER)
                    .because("Core should not depend on adapter layer.");

    @ArchTest
    static final ArchRule portShouldNotDependOnAdapterLayer =
            noClasses().that().resideInAPackage(PORT_LAYER)
                    .should().dependOnClassesThat().resideInAPackage(ADAPTER_LAYER)
                    .because("Port should not depend on adapter layer.");

    @ArchTest
    static final ArchRule adapterShouldNotDependOnCoreLayer =
            noClasses().that().resideInAPackage(ADAPTER_LAYER)
                    .should().dependOnClassesThat().resideInAPackage(CORE_LAYER)
                    .because("Adapter should not depend on core layer.");


    @Test
    void givenApplicationClasses_thenNoLayerViolationsShouldExist() {
        JavaClasses jc = new ClassFileImporter()
                .importPackages("be.kdg.prog6.landside");

        final Architectures.LayeredArchitecture arch = layeredArchitecture().consideringOnlyDependenciesInLayers()
                .layer("DRIVING_ADAPTERS").definedBy("be.kdg.prog6.landside.adapters.in..")
                .layer("DRIVING_PORTS").definedBy("be.kdg.prog6.landside.port.in..")
                .layer("CORE").definedBy("be.kdg.prog6.landside.core..")
                .whereLayer("DRIVING_ADAPTERS").mayNotBeAccessedByAnyLayer()
                .whereLayer("DRIVING_PORTS").mayOnlyBeAccessedByLayers("DRIVING_ADAPTERS", "CORE");

        arch.check(jc);
    }

    @ArchTest
    static final ArchRule domainShouldOnlyUsePureJava =
            classes()
                    .that().resideInAPackage(DOMAIN_LAYER)
                    .should().onlyDependOnClassesThat().resideInAnyPackage(
                            "java..",
                            "java.time..",
                            "java.util..",
                            "be.kdg.prog6.landside.domain..",
                            "be.kdg.prog6.common..",
                            "org.slf4j.."
                    )
                    .because("Domain should only use pure Java and nothing else.");

    @Test
    void fieldsOnCommandsShouldBeFinal() {
        classes().that().resideInAPackage("be.kdg.prog6.landside.port.in.command..")
                .should().haveOnlyFinalFields()
                .check(new ClassFileImporter().importPackages("be.kdg.prog6.landside"));
    }
}