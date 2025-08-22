package be.kdg.prog6.waterside.architecture;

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

@AnalyzeClasses(packages = "be.kdg.prog6.waterside", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {
    private static final String DOMAIN_LAYER = "be.kdg.prog6.waterside.domain..";
    private static final String ADAPTER_LAYER = "be.kdg.prog6.waterside.adapters..";
    private static final String CORE_LAYER = "be.kdg.prog6.waterside.core..";
    private static final String PORT_LAYER = "be.kdg.prog6.waterside.port..";
    private static final String IN_ADAPTER_LAYER = "be.kdg.prog6.waterside.adapters.in..";
    private static final String USE_CASE_LAYER = "be.kdg.prog6.waterside.port.in..";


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

    @Test
    void givenApplicationClasses_thenNoLayerViolationsShouldExist() {
        JavaClasses jc = new ClassFileImporter()
                .importPackages("be.kdg.prog6.waterside");

        final Architectures.LayeredArchitecture arch = layeredArchitecture().consideringOnlyDependenciesInLayers()
                .layer("DRIVING_ADAPTERS").definedBy("be.kdg.prog6.waterside.adapters.in..")
                .layer("DRIVING_PORTS").definedBy("be.kdg.prog6.waterside.port.in..")
                .layer("CORE").definedBy("be.kdg.prog6.waterside.core..")
                .whereLayer("DRIVING_ADAPTERS").mayNotBeAccessedByAnyLayer()
                .whereLayer("DRIVING_PORTS").mayOnlyBeAccessedByLayers("DRIVING_ADAPTERS", "CORE");

        arch.check(jc);
    }

    @Test
    void fieldsOnCommandsShouldBeFinal() {
        classes().that().resideInAPackage("be.kdg.prog6.waterside.port.in.command..")
                .should().haveOnlyFinalFields()
                .check(new ClassFileImporter().importPackages("be.kdg.prog6.waterside"));
    }
}
