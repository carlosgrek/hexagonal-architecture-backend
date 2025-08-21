INSERT IGNORE INTO landside.raw_material (raw_material_name)
VALUES ('gypsum'),
       ('cement'),
       ('iron ore'),
       ('petcoke'),
       ('slag');

INSERT
    IGNORE INTO landside.truck (truck_license_plate, seller_id, status)
VALUES
    ('abc123',  '550e8400-e29b-41d4-a716-446655440002', 'warehouse_dock'),
    ('abc126', 'db722d55-8237-464c-b5f8-337857f09512', 'warehouse_dock'),
    ('abc127', 'db722d55-8237-464c-b5f8-337857f09512', 'weight_bridge'),
    ('abc128', 'db722d55-8237-464c-b5f8-337857f09512', 'warehouse_dock'),
    ('abc129', 'db722d55-8237-464c-b5f8-337857f09512', 'warehouse_dock'),
    ('abc130', 'db722d55-8237-464c-b5f8-337857f09512', 'weight_bridge'),
    ('abc131', 'db722d55-8237-464c-b5f8-337857f09512', 'exited'),
    ('abc132', '283f5e30-9848-4665-b0ad-2f174a780c060', 'weight_bridge');


INSERT IGNORE INTO landside.warehouse (warehouse_number, current_capacity, max_capacity, seller_id, raw_material)
VALUES
    (1, 250000, 500000, '550e8400-e29b-41d4-a716-446655440002', 'slag'),
    (2, 400000, 500000, '550e8400-e29b-41d4-a716-446655440002', 'petcoke'),
    (3, 450000, 500000, '550e8400-e29b-41d4-a716-446655440002', 'cement'),
    (4, 300000, 500000, '550e8400-e29b-41d4-a716-446655440002', 'gypsum'),
    (5, 200000, 500000, '550e8400-e29b-41d4-a716-446655440002', 'iron ore');


INSERT INTO landside.schedule (appointment_id, arrived_time, is_completed, scheduled_time, raw_material, truck_license_plate)
VALUES
    ('22222222-aaaa-4bbb-cccc-222222222222', '2025-08-21 10:05:00', 0, '2025-08-21 10:00:00', 'petcoke', 'abc126'),
    ('33333333-aaaa-4bbb-cccc-333333333333', '2025-08-21 11:10:00', 0, '2025-08-21 11:00:00', 'cement', 'abc127'),
    ('44444444-aaaa-4bbb-cccc-444444444444', '2025-08-21 13:40:00', 0, '2025-08-21 12:00:00', 'gypsum', 'abc128'),
    ('55555555-aaaa-4bbb-cccc-555555555555', '2025-08-21 13:20:00', 0, '2025-08-21 13:00:00', 'iron ore', 'abc129'),
    ('66666666-aaaa-4bbb-cccc-666666666666', '2025-08-21 14:30:00', 0, '2025-08-21 14:00:00', 'slag', 'abc130'),
    ('77777777-aaaa-4bbb-cccc-777777777777', '2025-08-21 15:05:00', 0, '2025-08-21 14:00:00', 'slag', 'abc131'),
    ('88888888-aaaa-4bbb-cccc-888888888888', '2025-08-21 15:50:00', 0, '2025-08-21 15:30:00', 'petcoke', 'abc132');
