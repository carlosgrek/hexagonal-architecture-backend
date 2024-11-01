# INSERT INTO landside.appointments (uuid, selleruuid, license_plate, raw_material, start_time, end_time)
# VALUES
#     ('d0eafec4-809f-40b5-9462-3640e7268991', UNHEX(REPLACE('a1f5b22c-7e55-4d2e-8a92-1b0e6b8b3bba', '-', '')), 'AB123CD', 'CEMENT', '2024-10-02 08:00:00', '2024-10-02 09:00:00'),
#     ('5e7045cb-8f10-4e38-b73f-bd351495f1ad', UNHEX(REPLACE('a1f5b22c-7e55-4d2e-8a92-1b0e6b8b3bba', '-', '')), 'BC456EF', 'GYPSUM', '2024-10-02 09:00:00', '2024-10-02 10:00:00'),
#     ('748d7e2e-d2d5-4744-8f9a-144b214de45b', UNHEX(REPLACE('a1f5b22c-7e55-4d2e-8a92-1b0e6b8b3bba', '-', '')), 'CD789GH', 'IRON_ORE', '2024-10-02 11:00:00', '2024-10-02 12:00:00'),
#     ('9387b783-0229-4119-b8f9-65de2c1b6849', UNHEX(REPLACE('a1f5b22c-7e55-4d2e-8a92-1b0e6b8b3bba', '-', '')), 'DE321JK', 'PETCOKE', '2024-10-02 12:00:00', '2024-10-02 13:00:00'),
#     ('e50b6982-62d9-414a-bfa7-31b1a17f48d8', UNHEX(REPLACE('a1f5b22c-7e55-4d2e-8a92-1b0e6b8b3bba', '-', '')), 'EF654LM', 'SLAG', '2024-10-02 14:00:00', '2024-10-02 15:00:00');
#
#
# INSERT INTO landside.trucks (license_plate, gross_weight, tare_weight, net_weight)
# VALUES
#     ('AB123CD', 25000, 7000, 18000),
#     ('BC456EF', 15000, 6000, 9000),
#     ('CD789GH', 20000, 5000, 15000),
#     ('DE321JK', 8000, 3000, 5000);
#
# # INSERT INTO landside.landside_warehouses (base_storage, base_storage_date, seller, uuid)
# # VALUES
# #     (0.00, NOW(), 'a1f5b22c-7e55-4d2e-8a92-1b0e6b8b3bba', 'c9b0f7fa-9c72-4f1e-b9e1-2f3331f15a18');
