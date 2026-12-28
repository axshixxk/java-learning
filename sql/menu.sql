CREATE TABLE IF NOT EXISTS menu( id INT PRIMARY KEY, name VARCHAR(50), price INT);
INSERT OR IGNORE INTO menu VALUES (1, 'Dosa', 50);
INSERT OR IGNORE INTO menu VALUES (2, 'Idly' , 10);
SELECT * FROM menu;
CREATE TABLE IF NOT EXISTS orders (id int PRIMARY KEY, menuid int,qty int, FOREIGN KEY (menuid) REFERENCES menu(id));
INSERT OR IGNORE INTO orders VALUES (101,1,2);
SELECT menu.name,orders.qty FROM menu LEFT JOIN orders ON orders.menuid=menu.id;
