-- Sample Hotels Data
INSERT INTO hotels (name, city, price_per_night, rating, description, image_url) VALUES
('Grand Paris Hotel', 'Paris', 250.00, 4.8, 'Luxurious hotel in the heart of Paris with stunning Eiffel Tower views', 'https://example.com/grand-paris.jpg'),
('Budget Inn Paris', 'Paris', 75.00, 4.2, 'Affordable accommodation near major attractions', 'https://example.com/budget-paris.jpg'),
('Le Marais Boutique', 'Paris', 180.00, 4.6, 'Charming boutique hotel in the historic Marais district', 'https://example.com/marais.jpg'),
('London Royal Suite', 'London', 320.00, 4.9, 'Five-star luxury in central London with royal treatment', 'https://example.com/london-royal.jpg'),
('Cozy London Stay', 'London', 95.00, 4.0, 'Comfortable budget hotel near Hyde Park', 'https://example.com/cozy-london.jpg'),
('Thames View Hotel', 'London', 210.00, 4.5, 'Modern hotel with beautiful Thames river views', 'https://example.com/thames.jpg'),
('Tokyo Luxury Tower', 'Tokyo', 280.00, 4.7, 'Sky-high luxury in Shibuya with panoramic city views', 'https://example.com/tokyo-luxury.jpg'),
('Capsule Hotel Tokyo', 'Tokyo', 45.00, 3.8, 'Authentic Japanese capsule hotel experience', 'https://example.com/capsule.jpg'),
('Asakusa Traditional Inn', 'Tokyo', 150.00, 4.4, 'Traditional Japanese ryokan near Senso-ji Temple', 'https://example.com/asakusa.jpg'),
('NYC Premium Plaza', 'New York', 350.00, 4.9, 'Luxury hotel in Times Square with world-class amenities', 'https://example.com/nyc-premium.jpg'),
('Manhattan Budget Hotel', 'New York', 120.00, 4.1, 'Affordable Manhattan location near subway', 'https://example.com/manhattan-budget.jpg'),
('Brooklyn Boutique', 'New York', 190.00, 4.5, 'Trendy boutique hotel in hip Brooklyn neighborhood', 'https://example.com/brooklyn.jpg'),
('Barcelona Beach Resort', 'Barcelona', 200.00, 4.6, 'Beachfront hotel with Mediterranean views', 'https://example.com/barcelona-beach.jpg'),
('Barcelona City Center', 'Barcelona', 110.00, 4.3, 'Central location near La Rambla', 'https://example.com/barcelona-city.jpg'),
('Gaudi Boutique Hotel', 'Barcelona', 175.00, 4.7, 'Artistic hotel inspired by Gaudi architecture', 'https://example.com/gaudi.jpg'),
('Sydney Harbor Hotel', 'Sydney', 290.00, 4.8, 'Stunning harbor views and Opera House proximity', 'https://example.com/sydney-harbor.jpg'),
('Bondi Beach Hotel', 'Sydney', 160.00, 4.4, 'Beachside accommodation near famous Bondi Beach', 'https://example.com/bondi.jpg'),
('Sydney Budget Stay', 'Sydney', 85.00, 3.9, 'Clean, affordable accommodation in Sydney CBD', 'https://example.com/sydney-budget.jpg'),
('Dubai Luxury Palace', 'Dubai', 450.00, 5.0, 'Ultra-luxury 7-star experience with butler service', 'https://example.com/dubai-palace.jpg'),
('Dubai Business Hotel', 'Dubai', 180.00, 4.5, 'Modern business hotel near Dubai Mall', 'https://example.com/dubai-business.jpg');

-- Amenities for each hotel
INSERT INTO hotel_amenities (hotel_id, amenity) VALUES
-- Grand Paris Hotel
(1, 'WiFi'), (1, 'Pool'), (1, 'Spa'), (1, 'Restaurant'), (1, 'Gym'), (1, 'Room Service'),
-- Budget Inn Paris
(2, 'WiFi'), (2, 'Breakfast'),
-- Le Marais Boutique
(3, 'WiFi'), (3, 'Restaurant'), (3, 'Bar'), (3, 'Concierge'),
-- London Royal Suite
(4, 'WiFi'), (4, 'Pool'), (4, 'Spa'), (4, 'Restaurant'), (4, 'Gym'), (4, 'Room Service'), (4, 'Butler'), (4, 'Concierge'),
-- Cozy London Stay
(5, 'WiFi'), (5, 'Breakfast'),
-- Thames View Hotel
(6, 'WiFi'), (6, 'Restaurant'), (6, 'Gym'), (6, 'Bar'),
-- Tokyo Luxury Tower
(7, 'WiFi'), (7, 'Pool'), (7, 'Spa'), (7, 'Restaurant'), (7, 'Bar'), (7, 'Gym'),
-- Capsule Hotel Tokyo
(8, 'WiFi'), (8, 'Locker'),
-- Asakusa Traditional Inn
(9, 'WiFi'), (9, 'Breakfast'), (9, 'Traditional Bath'), (9, 'Garden'),
-- NYC Premium Plaza
(10, 'WiFi'), (10, 'Pool'), (10, 'Spa'), (10, 'Restaurant'), (10, 'Gym'), (10, 'Room Service'), (10, 'Concierge'), (10, 'Business Center'),
-- Manhattan Budget Hotel
(11, 'WiFi'), (11, 'Breakfast'),
-- Brooklyn Boutique
(12, 'WiFi'), (12, 'Restaurant'), (12, 'Bar'), (12, 'Rooftop Terrace'),
-- Barcelona Beach Resort
(13, 'WiFi'), (13, 'Pool'), (13, 'Beach Access'), (13, 'Restaurant'), (13, 'Bar'), (13, 'Gym'),
-- Barcelona City Center
(14, 'WiFi'), (14, 'Breakfast'), (14, 'Tour Desk'),
-- Gaudi Boutique Hotel
(15, 'WiFi'), (15, 'Restaurant'), (15, 'Art Gallery'), (15, 'Terrace'),
-- Sydney Harbor Hotel
(16, 'WiFi'), (16, 'Pool'), (16, 'Spa'), (16, 'Restaurant'), (16, 'Gym'), (16, 'Harbor Views'),
-- Bondi Beach Hotel
(17, 'WiFi'), (17, 'Beach Access'), (17, 'Surfboard Rental'), (17, 'Restaurant'),
-- Sydney Budget Stay
(18, 'WiFi'), (18, 'Breakfast'),
-- Dubai Luxury Palace
(19, 'WiFi'), (19, 'Pool'), (19, 'Spa'), (19, 'Restaurant'), (19, 'Gym'), (19, 'Butler'), (19, 'Concierge'), (19, 'Helicopter Pad'), (19, 'Private Beach'),
-- Dubai Business Hotel
(20, 'WiFi'), (20, 'Gym'), (20, 'Business Center'), (20, 'Restaurant'), (20, 'Pool');
