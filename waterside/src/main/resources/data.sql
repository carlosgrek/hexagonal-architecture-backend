INSERT INTO waterside.purchase_order (purchase_order_number, purchase_date, buyer_id, fulfilled)
VALUES ('550e8400-e29b-41d4-a716-446655440000', '2025-08-19', '550e8400-e29b-41d4-a716-446655440002', false);

INSERT INTO waterside.purchase_order (purchase_order_number, purchase_date, buyer_id, fulfilled)
VALUES ('550e8400-e29b-41d4-a716-446655440001', '2025-08-19', '550e8400-e29b-41d4-a716-446655440003', true);

INSERT INTO waterside.purchase_order_line (id, material_type, amount_in_tons, price_per_ton, purchase_order_number)
VALUES ('650e8400-e29b-41d4-a716-446655440000', 'cement', 10.5, 95.00, '550e8400-e29b-41d4-a716-446655440000');

INSERT INTO waterside.purchase_order_line (id, material_type, amount_in_tons, price_per_ton, purchase_order_number)
VALUES ('650e8400-e29b-41d4-a716-446655440001', 'slag', 5.0, 160.00, '550e8400-e29b-41d4-a716-446655440000');

INSERT INTO waterside.purchase_order_line (id, material_type, amount_in_tons, price_per_ton, purchase_order_number)
VALUES ('650e8400-e29b-41d4-a716-446655440002', 'steel', 20.0, 500.00, '550e8400-e29b-41d4-a716-446655440001');

INSERT INTO waterside.purchase_order_line (id, material_type, amount_in_tons, price_per_ton, purchase_order_number)
VALUES ('650e8400-e29b-41d4-a716-446655440003', 'aluminum', 15.0, 1500.00, '550e8400-e29b-41d4-a716-446655440001');

INSERT INTO waterside.bunkering_operation (id, is_completed, planned_date, vessel_number)
VALUES ('750e8400-e29b-41d4-a716-446655440000', false, '2024-10-24', 1);

INSERT INTO waterside.bunkering_operation (id, is_completed, planned_date, vessel_number)
VALUES ('750e8400-e29b-41d4-a716-446655440001', true, '2024-10-25', 2);

INSERT INTO waterside.inspection_operation (id, is_completed, planned_date, vessel_number, inspection_officer)
VALUES ('850e8400-e29b-41d4-a716-446655440000', false, '2024-10-23', 1, 'Officer John Doe');

INSERT INTO waterside.inspection_operation (id, is_completed, planned_date, vessel_number, inspection_officer)
VALUES ('850e8400-e29b-41d4-a716-446655440001', true, '2024-10-24', 2, 'Officer Jane Smith');

INSERT INTO waterside.shipping_order (purchase_order_number, estimated_arrival_date, estimated_departure_date, vessel_number, bunkering_operation_id, inspection_operation_id)
VALUES ('550e8400-e29b-41d4-a716-446655440000', '2024-10-25', '2024-10-30', 1, '750e8400-e29b-41d4-a716-446655440000', '850e8400-e29b-41d4-a716-446655440000');

INSERT INTO waterside.shipping_order (purchase_order_number, estimated_arrival_date, estimated_departure_date, vessel_number, bunkering_operation_id, inspection_operation_id)
VALUES ('550e8400-e29b-41d4-a716-446655440001', '2024-10-26', '2024-10-31', 2, '750e8400-e29b-41d4-a716-446655440001', '850e8400-e29b-41d4-a716-446655440001');
