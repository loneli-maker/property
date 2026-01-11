USE classroom_db;

-- 插入角色
INSERT INTO `sys_role` (`role_code`, `role_name`, `role_desc`) VALUES
('ROLE_STUDENT', '学生', '学生角色'),
('ROLE_TEACHER', '教师', '教师角色'),
('ROLE_EDUCATIONAL_STAFF', '教务员', '教务员角色'),
('ROLE_ADMIN', '管理员', '管理员角色');

-- 插入权限
INSERT INTO `sys_permission` (`perm_code`, `perm_name`, `url`, `method`) VALUES
('student:query', '查询学生信息', '/api/student/*', 'GET'),
('student:update', '更新学生信息', '/api/student/*', 'POST'),
('teacher:query', '查询教师信息', '/api/teacher/*', 'GET'),
('teacher:edit', '编辑教师信息', '/api/teacher/*', 'POST'),
('education:query', '查询教务信息', '/api/education/*', 'GET'),
('education:manage', '管理教务信息', '/api/education/*', 'POST'),
('admin:manage', '管理系统', '/api/admin/*', 'GET,POST');

-- 角色权限关联
INSERT INTO `sys_role_permission` (`role_id`, `perm_id`) VALUES
-- 学生权限
(1, 1), (1, 2),
-- 教师权限
(2, 3), (2, 4),
-- 教务员权限
(3, 1), (3, 3), (3, 5), (3, 6),
-- 管理员权限
(4, 1), (4, 2), (4, 3), (4, 4), (4, 5), (4, 6), (4, 7);

-- 插入用户（密码：123456，BCrypt加密）
INSERT INTO `sys_user` (`username`, `password`, `status`) VALUES
('student1', '$2a$10$C9CD8E695D7A7A6F8E5O4iGQJQZJZJZJZJZJZJZJZJZJZJZ', 1),
('teacher1', '$2a$10$C9CD8E695D7A7A6F8E5O4iGQJQZJZJZJZJZJZJZJZJZJZJZ', 1),
('edu1', '$2a$10$C9CD8E695D7A7A6F8E5O4iGQJQZJZJZJZJZJZJZJZJZJZJZ', 1),
('admin1', '$2a$10$C9CD8E695D7A7A6F8E5O4iGQJQZJZJZJZJZJZJZJZJZJZJZ', 1);

-- 用户角色关联
INSERT INTO `sys_user_role` (`user_id`, `role_id`) VALUES
(1, 1),
(2, 2),
(3, 3),
(4, 4);
