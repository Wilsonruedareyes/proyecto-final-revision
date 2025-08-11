-- Categories
INSERT INTO categories (id, name) VALUES (1, 'Hamburguesas') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO categories (id, name) VALUES (2, 'Bebidas') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO categories (id, name) VALUES (3, 'Postres') ON DUPLICATE KEY UPDATE name=name;

-- Products
INSERT INTO products (id, name, description, price, image_url, category_id) VALUES
(1, 'Hamburguesa Clasica', 'Hamburguesa con queso, tomate y lechuga', 12000.00, 'https://example.com/images/burger1.jpg', 1)
ON DUPLICATE KEY UPDATE name=name;

INSERT INTO products (id, name, description, price, image_url, category_id) VALUES
(2, 'Gaseosa 500ml', 'Refresco de cola', 4000.00, 'https://example.com/images/soda.jpg', 2)
ON DUPLICATE KEY UPDATE name=name;

INSERT INTO products (id, name, description, price, image_url, category_id) VALUES
(3, 'Helado Vainilla', 'Copa de helado de vainilla', 7000.00, 'https://example.com/images/icecream.jpg', 3)
ON DUPLICATE KEY UPDATE name=name;
