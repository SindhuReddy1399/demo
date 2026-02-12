 INSERT INTO movie ( title, genre, duration_minutes, rating, poster_url) VALUES
( 'Spider-Man: No Way Home', 'Action', 148, 8, 'https://example.com/spiderman.jpg'),
('Avatar: The Way of Water', 'Sci-Fi', 192, 9, 'https://example.com/avatar.jpg');

 INSERT INTO theater ( name, location, total_rows, seats_per_row, capacity) VALUES
('PVR Chennai', 'Chennai', 10, 20, 200),
('INOX Hyderabad', 'Hyderabad', 12, 18, 216);

 INSERT INTO showtime ( movie_id, theater_id, start_time, status) VALUES
( 1, 1, '2026-02-10 19:00:00', 'UPCOMING'),
( 2, 1, '2026-02-10 21:30:00', 'UPCOMING');

 INSERT INTO seat (showtime_id, row_number, seat_number, seat_type, status, version) VALUES
(1, 1, 1, 'REGULAR', 'AVAILABLE', 0),
(1, 1, 2, 'REGULAR', 'AVAILABLE', 0),
(1, 1, 3, 'PREMIUM', 'AVAILABLE', 0),
(1, 1, 4, 'PREMIUM', 'AVAILABLE', 0),
 (1, 2, 1, 'REGULAR', 'AVAILABLE', 0);