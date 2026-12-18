-- 菜单 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('物料档案', '2006', '1', 'material', 'material/material/index', 1, 0, 'C', '0', '0', 'material:material:list', '#', 'admin', sysdate(), '', null, '物料档案菜单');

-- 按钮父菜单ID
SELECT @parentId := LAST_INSERT_ID();

-- 按钮 SQL
insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('物料档案查询', @parentId, '1',  '#', '', 1, 0, 'F', '0', '0', 'material:material:query',        '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('物料档案新增', @parentId, '2',  '#', '', 1, 0, 'F', '0', '0', 'material:material:add',          '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('物料档案修改', @parentId, '3',  '#', '', 1, 0, 'F', '0', '0', 'material:material:edit',         '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('物料档案删除', @parentId, '4',  '#', '', 1, 0, 'F', '0', '0', 'material:material:remove',       '#', 'admin', sysdate(), '', null, '');

insert into sys_menu (menu_name, parent_id, order_num, path, component, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, update_by, update_time, remark)
values('物料档案导出', @parentId, '5',  '#', '', 1, 0, 'F', '0', '0', 'material:material:export',       '#', 'admin', sysdate(), '', null, '');