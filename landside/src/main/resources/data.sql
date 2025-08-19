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
