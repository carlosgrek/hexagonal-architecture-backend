package be.kdg.prog6.landside.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ActivityWindow {

    private final List<WarehouseActivity> activities = new ArrayList<>();

    public Optional<LocalDateTime> getStartTimestamp() {
        return activities.stream()
                .min(Comparator.comparing(WarehouseActivity::pit))
                .map(WarehouseActivity::pit);
    }

    public LocalDateTime getEndTimestamp() {
        return activities.stream()
                .max(Comparator.comparing(WarehouseActivity::pit))
                .orElseThrow(IllegalStateException::new)
                .pit();
    }

    public BigDecimal calculateStorage() {
        BigDecimal amount = BigDecimal.ZERO;
        for (WarehouseActivity activity : activities) {
            if (activity.action() == WarehouseAction.PUT_IN) {
                amount = amount.add(activity.amount());
            } else {
                amount = amount.subtract(activity.amount());
            }
        }
        return amount;
    }

    public boolean add(WarehouseActivity activity){
        return activities.add(activity);
    }


    public List<WarehouseActivity> getActivities() {
        return new ArrayList<>(activities);
    }


}
