use pig_farm_archive;

insert into users(username, password_hash, real_name, role, status) values
('admin', '$2a$10$s876lhCWN3L6YlaAlYwm.eRPGzEdZ7mYpuOWo/oIKjkj2KffizjDO', '系统管理员', 'ADMIN', 'ACTIVE'),
('breeder', '$2a$10$s876lhCWN3L6YlaAlYwm.eRPGzEdZ7mYpuOWo/oIKjkj2KffizjDO', '养殖管理员', 'BREEDING_MANAGER', 'ACTIVE'),
('feeder', '$2a$10$s876lhCWN3L6YlaAlYwm.eRPGzEdZ7mYpuOWo/oIKjkj2KffizjDO', '一号饲养员', 'FEEDER', 'ACTIVE'),
('manager', '$2a$10$s876lhCWN3L6YlaAlYwm.eRPGzEdZ7mYpuOWo/oIKjkj2KffizjDO', '场长财务', 'FARM_MANAGER', 'ACTIVE');

insert into pens(code, name, type, capacity, current_count, manager, status, remark) values
('P-101', '育肥一舍', '育肥舍', 120, 2, '李建国', 'NORMAL', '主力育肥圈舍'),
('P-201', '妊娠二舍', '妊娠舍', 80, 1, '王海燕', 'NORMAL', '妊娠母猪管理'),
('P-301', '分娩三舍', '分娩舍', 60, 1, '赵丽', 'NORMAL', '分娩与哺乳'),
('P-401', '隔离观察舍', '隔离舍', 30, 0, '陈强', 'NORMAL', '异常个体观察');

insert into catalog_items(item_type, name, specification, manufacturer, usage_method, unit_price, enabled) values
('疫苗', '猪瘟活疫苗', '20头份/瓶', '中牧生物', '肌肉注射，每头1头份', 8.50, 1),
('疫苗', '口蹄疫O型灭活疫苗', '50ml/瓶', '天康生物', '耳根后肌肉注射2ml', 12.00, 1),
('药品', '阿莫西林可溶性粉', '100g/袋', '华畜制药', '饮水给药', 18.00, 1),
('药品', '氟苯尼考注射液', '10ml/支', '瑞普生物', '肌肉注射', 22.00, 1);

insert into pig_batches(batch_no, entry_date, breed, source, initial_pen_id, remark) values
('B20260601', '2026-06-01', '杜长大', '场内繁育', 1, '六月第一批育肥猪'),
('B20260520', '2026-05-20', '大白', '外购入栏', 2, '五月下旬引入批次');

insert into pigs(ear_tag, gender, birth_date, breed, father_line, mother_line, batch_id, current_pen_id, status) values
('ET20260614001', '公', '2026-03-12', '杜长大', 'D001', 'M018', 1, 1, '在养'),
('ET20260614002', '母', '2026-03-13', '杜长大', 'D001', 'M021', 1, 1, '在养'),
('ET20260520001', '母', '2026-02-10', '大白', 'LW011', 'LW219', 2, 2, '在养'),
('ET20260520002', '公', '2026-02-11', '大白', 'LW013', 'LW220', 2, 3, '在养'),
('ET20260401001', '公', '2025-12-20', '杜洛克', 'D889', 'M101', 2, 2, '已出栏');

insert into immunization_events(pig_id, catalog_item_id, vaccine_name, event_date, dose, operator, cost, remark) values
(1, 1, '猪瘟活疫苗', '2026-06-05', '1头份', '一号饲养员', 8.50, '正常免疫'),
(2, 1, '猪瘟活疫苗', '2026-06-05', '1头份', '一号饲养员', 8.50, '正常免疫'),
(3, 2, '口蹄疫O型灭活疫苗', '2026-06-02', '2ml', '一号饲养员', 12.00, '加强免疫'),
(5, 2, '口蹄疫O型灭活疫苗', '2026-05-25', '2ml', '一号饲养员', 12.00, '出栏前免疫记录');

insert into transfer_events(pig_id, source_pen_id, target_pen_id, transfer_date, reason, operator) values
(4, 2, 3, '2026-06-08', '进入分娩观察', '养殖管理员');

insert into other_events(pig_id, event_type, event_date, detail, operator, cost) values
(1, '称重', '2026-06-10', '体重52.4kg，采食正常', '一号饲养员', 0),
(3, '治疗', '2026-06-12', '轻微咳嗽，饮水给药', '一号饲养员', 18.00),
(5, '饲喂调整', '2026-05-30', '出栏前提高能量饲料比例', '一号饲养员', 35.00);

insert into outbound_records(pig_id, outbound_date, outbound_type, weight, sale_price, destination, income, operator) values
(5, '2026-06-12', '销售', 118.60, 17.80, '本地屠宰场', 2111.08, '养殖管理员');
