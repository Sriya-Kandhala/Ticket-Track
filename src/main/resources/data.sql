--data.sql file
-- Insert some Users
INSERT INTO user (name, email, password) VALUES
('Alice', 'alice@example.com', 'alice123'),
('Bob', 'bob@example.com', 'bob123'),
('Charlie', 'charlie@example.com', 'charlie123');

-- Insert some Trains
INSERT INTO train (train_number, train_name, source, destination, total_seats) VALUES
('12345', 'Express A', 'CityX', 'CityY', 100),
('67890', 'Express B', 'CityY', 'CityZ', 120),
('54321', 'Express C', 'CityX', 'CityZ', 80);

-- Optionally, insert a sample Ticket
--INSERT INTO ticket (pnr, user_id, train_id, seats_booked) VALUES
--('PNR00001', 1, 1, 2);
