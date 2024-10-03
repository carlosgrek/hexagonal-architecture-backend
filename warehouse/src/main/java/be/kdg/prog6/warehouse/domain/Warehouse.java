//package be.kdg.prog6.boundedcontextB.domain;
//
//import java.util.HashMap;
//import java.util.Map;
//
//public class Warehouse {
//    private final String warehouseId;
//    private final String materialType;
//    private final double totalCapacity;
//    private double currentStorage;
//    private final Map<Long, Double> storageHistory;
//    private static final double CAPACITY_THRESHOLD = 0.80;
//    private static final double OVERFLOW_CAPACITY = 1.10;
//
//    public Warehouse(String warehouseId, String materialType, double totalCapacity) {
//        this.warehouseId = warehouseId;
//        this.materialType = materialType;
//        this.totalCapacity = totalCapacity;
//        this.currentStorage = 0.0;
//        this.storageHistory = new HashMap<>();
//    }
//
//    public String getWarehouseId() {
//        return warehouseId;
//    }
//
//    public String getMaterialType() {
//        return materialType;
//    }
//
//    public double getTotalCapacity() {
//        return totalCapacity;
//    }
//
//    public double getCurrentStorage() {
//        return currentStorage;
//    }
//
//    public boolean hasCapacityFor(double quantity) {
//        return (currentStorage + quantity) <= totalCapacity * OVERFLOW_CAPACITY;
//    }
//
//    public boolean canAcceptNewAppointment() {
//        return currentStorage <= totalCapacity * CAPACITY_THRESHOLD;
//    }
//
//    public boolean canHandleOverflow(double quantity) {
//        return (currentStorage + quantity) <= totalCapacity * OVERFLOW_CAPACITY;
//    }
//
//    public void addMaterial(double quantity, long timestamp) {
//        if (!hasCapacityFor(quantity)) {
//            throw new IllegalStateException("Not enough available capacity to store material.");
//        }
//        this.currentStorage += quantity;
//        storageHistory.put(timestamp, quantity);
//    }
//
//    public void removeMaterial(double quantity) {
//        if (quantity > currentStorage) {
//            throw new IllegalStateException("Not enough material in storage to remove the requested quantity.");
//        }
//        this.currentStorage -= quantity;
//
//        // update the storage history by removing from the oldest stock first
//        long oldestTimestamp = getOldestStockTimestamp();
//        double oldestQuantity = storageHistory.get(oldestTimestamp);
//        if (quantity >= oldestQuantity) {
//            storageHistory.remove(oldestTimestamp);
//            removeMaterial(quantity - oldestQuantity);
//        } else {
//            storageHistory.put(oldestTimestamp, oldestQuantity - quantity);
//        }
//    }
//
//    private long getOldestStockTimestamp() {
//        return storageHistory.keySet().stream().min(Long::compareTo)
//                .orElseThrow(() -> new IllegalStateException("No stock available in the warehouse."));
//    }
//
//    public double getOldestStock() {
//        return storageHistory.values().stream().findFirst()
//                .orElseThrow(() -> new IllegalStateException("No stock available in the warehouse."));
//    }
//
//}