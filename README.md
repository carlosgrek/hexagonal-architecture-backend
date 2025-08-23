# Krystal Distribution Group

---

- Student Name - Carlos Grék
- Group - ACS301
- Student number - 0153473-19
- Academic Year - 2024/2025


# Domain Models Catalog

---

## **Landside Domain**

### `Appointment`
Truck appointment.  
**Fields:**
- `appointmentId` – UUID
- `truck` – Truck
- `rawMaterial` – Material to deliver
- `scheduledTime` – Planned time
- `arrivedTime` – Actual arrival
- `isCompleted` – Status

### `Schedule`
Manages daily appointments.  
**Responsibilities:**
- Register appointments (`registerTruckAppointment`)
- Check max trucks per hour (40)
- Start appointments and validate 1-hour arrival window
- Query appointments by truck/time

### `Truck`
Truck entity.  
**Fields:**
- `licensePlate` – Truck identifier
- `sellerId` – Owner
- `status` – `TruckStatus` enum

### `TruckStatus` (enum)
- `WEIGHT_BRIDGE`, `WAREHOUSE_DOCK`, `EXITED`

### `Warehouse`
Warehouse with raw material.  
**Fields:**
- `warehouseNumber` – ID
- `currentCapacity` – Current stored weight
- `MAX_CAPACITY` – Max capacity (500k kg)
- `sellerId` – Owner
- `rawMaterial` – Material stored  
  **Behavior:**
- `modifyCapacity(type, weight)` – Add/remove stock
- `isAboveMaxCapacity()` – Check if >80%

### `WBT` (WeighBridge Ticket)
Truck weight measurement.  
**Fields:**
- `uuid` – Unique ID
- `truck` – Truck
- `startWeight`, `endWeight`, `netWeight` – Weights
- `startTime`, `endTime` – Timestamps  
  **Behavior:**
- `enrichWBT(endWeight, netWeight, endTime)` – Update weights

---

## **Warehouse Domain**

### `Capacity`
Snapshot of warehouse capacity.  
**Fields:**
- `timestamp` – Time of measurement
- `capacity` – Weight

### `Warehouse`
Warehouse entity.  
**Fields:**
- `warehouseNumber`, `rawMaterial`, `customerId`
- `initialCapacity` – Starting capacity
- `warehouseActivityWindow` – Track all stock changes  
  **Behavior:**
- `calculateCurrentCapacity()` – Returns current capacity
- `addStock(weight)` – Registers new stock activity

### `WarehouseActivity`
Represents stock addition/removal.  
**Fields:**
- `warehouseActivityId` – ID
- `timestamp` – Time of activity
- `type` – `StockActivityType` (ADD/REMOVE)
- `quantity` – Stock quantity (>0)  
  **Behavior:**
- `getChangeToCapacity()` – Returns +quantity or -quantity

### `WarehouseActivityId`
Unique identifier (warehouseNumber + UUID)

### `WarehouseActivityWindow`
Tracks warehouse activity history.  
**Fields:**
- `warehouseId` – Warehouse ID
- `storageActivities` – List of `WarehouseActivity`  
  **Behavior:**
- `calculateCapacity(initialCapacity)` – Current capacity
- `addActivity(type, amount)` – Adds new activity

---

## **Waterside Domain**

### `OrderNumber`
Wrapper for UUID.

### `PurchaseOrder`
Customer purchase order.  
**Fields:**
- `purchaseOrderNumber`, `purchaseDate`, `buyerId`
- `orderLines` – List of `PurchaseOrderLine`
- `fulfilled` – Status

### `PurchaseOrderLine`
Represents one item in a purchase order.  
**Fields:**
- `rawMaterial` – Material
- `quantity` – Quantity ordered
- `pricePerTon` – Unit price

### `ShippingOrder`
Represents a vessel order.  
**Fields:**
- `shippingOrderNumber` – UUID
- `vesselNumber` – Vessel ID
- `estimatedArrivalDate`, `estimatedDepartureDate`
- `inspectionOperation`, `bunkeringOperation` – Operations  
  **Behavior:**
- `planBunkeringOperation(countsByDate)` – Schedule bunkering
- `planInspectionOperation()` – Schedule inspection
- `matchWithPurchaseOrder(purchaseOrder)` – Compare IDs

### `BunkeringOperation`
Represents bunkering on a vessel.  
**Fields:**
- `bunkeringId` – UUID
- `bunkeringDate` – Date
- `isCompleted` – Status

### `InspectionOperation`
Vessel inspection operation.  
**Fields:**
- `inspectionId` – UUID
- `inspectionDate` – Date
- `inspectorSignature` – Inspector
- `isCompleted` – Status

### `VesselNumber`
Wrapper for vessel number (must be positive)

---

## **Invoicing Domain**

### `PDT` (Pre-Delivery Ticket)
Represents a ticket for a truck’s delivery.  
**Fields:**
- `pdtId` – UUID
- `rawMaterial` – Type of raw material
- `deliveryTime` – Delivery timestamp
- `warehouseNumber` – Warehouse ID
- `warehouseConveyorBeltNumber` – Conveyor belt number
- `recordedWeight` – Weight of the material (modifiable)
- `licensePlate` – Truck license plate

---

# Commands and Events Catalog

---

## Events

### `PayloadDumpedEvent`
Triggered when a truck offloads raw material at a warehouse dock.  
**Fields:**
- `rawMaterial` – Type of raw material dumped
- `licensePlate` – Truck license plate
- `warehouseNum` – Warehouse identifier
- `warehouseDockNumber` – Dock number within the warehouse
- `deliveryTime` – Time of delivery

**Routing key pattern:**  
`warehouse.{warehouseNum}.dock.{dockNum}.materials.dumped`

---

### `PayloadWeightedEvent`
Triggered when the payload from a truck is weighed.  
**Fields:**
- `truckLicensePlate` – Truck license plate
- `netMaterialWeight` – Net weight of raw material (kg/ton)
- `materialWeightTime` – Timestamp of the weighing
- `warehouseNum` – Warehouse identifier

**Routing key pattern:**  
`truck.{licensePlate}.material.weight.{weight}`

---

### `WarehouseActivityCreatedEvent`
Represents a warehouse stock activity (addition or removal).  
**Fields:**
- `warehouseNumber` – Warehouse identifier
- `eventType` – Type of stock activity (`ADD_STOCK`, `REMOVE_STOCK`)
- `weight` – Quantity of stock moved

**Routing key pattern:**  
`warehouse.{warehouseNumber}.activity.created`

---

### `StockActivityType` (enum)
Defines the type of warehouse activity:
- `ADD_STOCK` – Increase warehouse inventory
- `REMOVE_STOCK` – Decrease warehouse inventory

---

## Commands




### **Invoicing / Warehouse Commands**

#### `CreatePDTCommand`
Create a Pre-Delivery Ticket (PDT) after payload dump.  
**Parameters:**
- `licensePlate` – Truck license plate
- `rawMaterial` – Raw material type
- `warehouseNum` – Warehouse number
- `dockNum` – Dock number
- `deliveryTime` – Delivery timestamp

#### `EnrichPDTCommand`
Update a PDT with weight information after weighing.  
**Parameters:**
- `licensePlate` – Truck license plate
- `weight` – Net payload weight
- `time` – Timestamp of weighing

#### `AddStockCommand`
Add stock to a warehouse after payload weighing.  
**Parameters:**
- `warehouseNum` – Warehouse number
- `weight` – Net payload weight
- `licensePlate` – Truck license plate

---

### **Waterside Commands**

#### `UpdateOperationCommand`
Update the status of an operation.  
**Parameters:**
- `orderNumber` – Order number
- `isCompleted` – Completion status

#### `IssuePurchaseOrderCommand`
Issue a purchase order for a customer.  
**Parameters:**
- `purchaseDate` – Date of purchase
- `buyerId` – Customer ID
- `purchaseOrderLines` – List of order lines
- `fulfilled` – Fulfillment status

#### `InputShippingOrderCommand`
Record shipping order details for a vessel.  
**Parameters:**
- `purchaseOrderNumber` – Purchase order number
- `vesselNumber` – Vessel number
- `estimatedArrivalDate` – Estimated arrival date
- `estimatedDepartureDate` – Estimated departure date

---

### **Landside Commands**

#### `StartAppointmentCommand`
Mark a truck appointment as started.  
**Parameters:**
- `arrivedTruck` – Truck object
- `scheduledTime` – Scheduled arrival time

#### `MakeAppointmentCommand`
Schedule a truck appointment for delivering raw material.  
**Parameters:**
- `truckLicensePlate` – Truck license plate
- `rawMaterial` – Raw material type
- `dateTime` – Scheduled datetime
- `sellerId` – Customer ID of seller

#### `DumpPayloadCommand`
Register the dumping of payload at a warehouse.  
**Parameters:**
- `rawMaterial` – Type of raw material
- `licensePlate` – Truck license plate
- `warehouseNumber` – Warehouse number
- `dockNumber` – Dock number

#### `CreateWBTCommand`
Create a weighbridge ticket (WBT) for a truck.  
**Parameters:**
- `rawMaterial` – Raw material type
- `licensePlate` – Truck license plate
- `sellerId` – Customer ID of seller
- `measureTime` – Timestamp of weight measurement

#### `AssignWarehouseNumberCommand`
Assign a warehouse number for a truck delivery.  
**Parameters:**
- `licensePlate` – Truck license plate
- `customerId` – Customer ID
- `rawMaterial` – Type of raw material

---

## Event Flow (High-Level)

1. **Truck dumps material** → `PayloadDumpedEvent` published  
   → Invoicing service consumes → issues `CreatePDTCommand`

2. **Truck weighed** → `PayloadWeightedEvent` published  
   → Invoicing service consumes → issues `EnrichPDTCommand`  
   → Warehouse service consumes → issues `AddStockCommand`

3. **Warehouse stock updated** → `WarehouseActivityCreatedEvent` published  
   → Landside service consumes → projects capacity

# Test Overview

---

## Architecture Tests (ArchUnit)

**Packages tested:**
- `be.kdg.prog6.invoicing.architecture`
- `be.kdg.prog6.landside.architecture`
- `be.kdg.prog6.warehouse.architecture`
- `be.kdg.prog6.waterside.architecture`

## Integration Test (Spring + Testcontainers)

**Package tested:**
`be.kdg.prog6.waterside.integration`

`AbstractDatabaseTest` → ensures container is running

## Unit Tests (Mock and Stub)
**Packages tested:**
- `be.kdg.prog6.waterside.mock`
- `be.kdg.prog6.waterside.stub`

`ManageOperationsUseCaseImplMockTest` → tests bunker & inspection operations.

`MatchPOWithSOUseCaseImplStubTest` → tests purchase order / shipping order matching.


**Packages tested:**
`be.kdg.prog6.waterside.integration`

**How to run:**
```bash
.\gradlew.bat test --info
```

## Results:
- [Test Results - ArchitectureTest.html](Test%20Results%20-%20ArchitectureTest.html)  
- [Test Results - IssuePurchaseOrderUseCaseImplIntegrationTest.html](Test%20Results%20-%20IssuePurchaseOrderUseCaseImplIntegrationTest.html)  
- [Test Results - MatchPOWithSOUseCaseImplStubTest.html](Test%20Results%20-%20MatchPOWithSOUseCaseImplStubTest.html)