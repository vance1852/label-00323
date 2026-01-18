USE personal_website;
-- BCrypt hash for 'admin123' (cost factor 10)
UPDATE user SET password = '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZRGdjGj/n3.rsQ0fBXuKecHGqwzWS' WHERE username = 'admin';
