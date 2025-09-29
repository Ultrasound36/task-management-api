-- Data initialization script for Task Management API
-- Insert default roles, users and sample tasks

-- Insert default roles with UUIDs
INSERT INTO roles (id, name, display_name, description, created_at) VALUES
('550e8400-e29b-41d4-a716-446655440000', 'USER', 'Usuario', 'Usuario estándar del sistema', CURRENT_TIMESTAMP),
('550e8400-e29b-41d4-a716-446655440001', 'ADMIN', 'Administrador', 'Administrador del sistema', CURRENT_TIMESTAMP),
('550e8400-e29b-41d4-a716-446655440002', 'MODERATOR', 'Moderador', 'Moderador del sistema', CURRENT_TIMESTAMP);

-- Insert default admin user (password: admin123)
-- BCrypt hash for 'admin123': $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy
INSERT INTO users (id, email, password, first_name, last_name, role_id, is_active, created_at, updated_at) VALUES 
('550e8400-e29b-41d4-a716-446655440010', 'admin@example.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'System', 'Administrator', '550e8400-e29b-41d4-a716-446655440001', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert default test user (password: user123)  
-- BCrypt hash for 'user123': $2a$10$dXJ3SW6G7P9wuJKJ2X1eIeOUPq3GIoGZWHCKShpM6kV4/LmECHMC6
INSERT INTO users (id, email, password, first_name, last_name, role_id, is_active, created_at, updated_at) VALUES 
('550e8400-e29b-41d4-a716-446655440011', 'user@example.com', '$2a$10$dXJ3SW6G7P9wuJKJ2X1eIeOUPq3GIoGZWHCKShpM6kV4/LmECHMC6', 'Test', 'User', '550e8400-e29b-41d4-a716-446655440000', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Insert sample permissions for roles
-- Admin permissions (full access to all resources)
INSERT INTO permissions (id, name, resource, action, role_id) VALUES 
('650e8400-e29b-41d4-a716-446655440000', 'Manage Users', 'USERS', 'MANAGE', '550e8400-e29b-41d4-a716-446655440001'),
('650e8400-e29b-41d4-a716-446655440001', 'Manage Tasks', 'TASKS', 'MANAGE', '550e8400-e29b-41d4-a716-446655440001'),
('650e8400-e29b-41d4-a716-446655440002', 'Manage Roles', 'ROLES', 'MANAGE', '550e8400-e29b-41d4-a716-446655440001'),
('650e8400-e29b-41d4-a716-446655440003', 'Manage Permissions', 'PERMISSIONS', 'MANAGE', '550e8400-e29b-41d4-a716-446655440001'),

-- Moderator permissions (can manage tasks and read users)
('650e8400-e29b-41d4-a716-446655440010', 'Create Tasks', 'TASKS', 'CREATE', '550e8400-e29b-41d4-a716-446655440002'),
('650e8400-e29b-41d4-a716-446655440011', 'Read Tasks', 'TASKS', 'READ', '550e8400-e29b-41d4-a716-446655440002'),
('650e8400-e29b-41d4-a716-446655440012', 'Update Tasks', 'TASKS', 'UPDATE', '550e8400-e29b-41d4-a716-446655440002'),
('650e8400-e29b-41d4-a716-446655440013', 'Delete Tasks', 'TASKS', 'DELETE', '550e8400-e29b-41d4-a716-446655440002'),
('650e8400-e29b-41d4-a716-446655440014', 'Read Users', 'USERS', 'READ', '550e8400-e29b-41d4-a716-446655440002'),

-- User permissions (basic task operations)
('650e8400-e29b-41d4-a716-446655440020', 'Create Own Tasks', 'TASKS', 'CREATE', '550e8400-e29b-41d4-a716-446655440000'),
('650e8400-e29b-41d4-a716-446655440021', 'Read Own Tasks', 'TASKS', 'READ', '550e8400-e29b-41d4-a716-446655440000'),
('650e8400-e29b-41d4-a716-446655440022', 'Update Own Tasks', 'TASKS', 'UPDATE', '550e8400-e29b-41d4-a716-446655440000'),
('650e8400-e29b-41d4-a716-446655440023', 'Read Own Profile', 'USERS', 'READ', '550e8400-e29b-41d4-a716-446655440000');

-- Insert sample tasks
INSERT INTO tasks (id, title, description, status, priority, assigned_to_id, created_by_id, due_date, completed, created_at, updated_at) VALUES 
('550e8400-e29b-41d4-a716-446655440020', 'Implementar autenticación JWT', 'Desarrollar el sistema de autenticación basado en JWT para la API', 'COMPLETED', 'HIGH', '550e8400-e29b-41d4-a716-446655440011', '550e8400-e29b-41d4-a716-446655440010', DATEADD('DAY', 7, CURRENT_TIMESTAMP), true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('550e8400-e29b-41d4-a716-446655440021', 'Crear documentación de API', 'Generar documentación completa de la API usando OpenAPI/Swagger', 'IN_PROGRESS', 'MEDIUM', '550e8400-e29b-41d4-a716-446655440011', '550e8400-e29b-41d4-a716-446655440010', DATEADD('DAY', 14, CURRENT_TIMESTAMP), false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('550e8400-e29b-41d4-a716-446655440022', 'Implementar tests unitarios', 'Crear tests unitarios para todos los servicios y controladores', 'PENDING', 'HIGH', '550e8400-e29b-41d4-a716-446655440011', '550e8400-e29b-41d4-a716-446655440010', DATEADD('DAY', 21, CURRENT_TIMESTAMP), false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('550e8400-e29b-41d4-a716-446655440023', 'Configurar CI/CD pipeline', 'Configurar pipeline de integración y despliegue continuo', 'PENDING', 'MEDIUM', NULL, '550e8400-e29b-41d4-a716-446655440010', DATEADD('DAY', 30, CURRENT_TIMESTAMP), false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);