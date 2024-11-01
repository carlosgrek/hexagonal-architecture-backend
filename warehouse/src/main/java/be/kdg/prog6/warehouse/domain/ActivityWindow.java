package be.kdg.prog6.warehouse.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ActivityWindow {

    private final List<WarehouseActivity> activities;

    public ActivityWindow(List<WarehouseActivity> activities) {
        this.activities = new ArrayList<>(activities);
    }

    public ActivityWindow() {
        this.activities = new ArrayList<>();
    }

    public Optional<LocalDateTime> getStartTimestamp() {
        return activities.stream()
                .min(Comparator.comparing(WarehouseActivity::pit))
                .map(WarehouseActivity::pit);
    }

    public Optional<LocalDateTime> getEndTimestamp() {
        return activities.stream()
                .max(Comparator.comparing(WarehouseActivity::pit))
                .map(WarehouseActivity::pit);
    }

    public BigDecimal calculateStorage() {
        return activities.stream()
                .map(activity -> activity.action() == WarehouseAction.PUT_IN
                        ? activity.amount()
                        : activity.amount().negate())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public boolean add(WarehouseActivity activity) {
        return activities.add(activity);
    }

    public List<WarehouseActivity> getActivities() {
        return Collections.unmodifiableList(activities);
    }
}
