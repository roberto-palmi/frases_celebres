-- Categorías
INSERT INTO categorias (nombre) VALUES ('Ciencia');
INSERT INTO categorias (nombre) VALUES ('Filosofía');
INSERT INTO categorias (nombre) VALUES ('Literatura');

-- Autores
INSERT INTO autores (nombre, birth_year, death_year, profession) VALUES ('Albert Einstein', 1879, 1955, 'Físico teórico');
INSERT INTO autores (nombre, birth_year, death_year, profession) VALUES ('Marie Curie', 1867, 1934, 'Física y Química');
INSERT INTO autores (nombre, birth_year, death_year, profession) VALUES ('René Descartes', 1596, 1650, 'Filósofo y Matemático');
INSERT INTO autores (nombre, birth_year, death_year, profession) VALUES ('Aristóteles', -384, -322, 'Filósofo');
INSERT INTO autores (nombre, birth_year, death_year, profession) VALUES ('Miguel de Cervantes', 1547, 1616, 'Escritor');
INSERT INTO autores (nombre, birth_year, death_year, profession) VALUES ('William Shakespeare', 1564, 1616, 'Dramaturgo');

-- Frases
-- Einstein (Ciencia)
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('La imaginación es más importante que el conocimiento.', '2024-02-12', 10, 1, 1);
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('Triste época la nuestra! Es más fácil desintegrar un átomo que un prejuicio.', NULL, 5, 1, 1);

-- Curie (Ciencia)
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('Nada en la vida es para ser temido, es sólo para ser comprendido.', '2024-02-13', 0, 2, 1);
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('Debemos tener perseverancia y sobre todo confianza en nosotros mismos.', NULL, 2, 2, 1);

-- Descartes (Filosofía)
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('Pienso, luego existo.', '2024-02-14', 100, 3, 2);
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('Daría todo lo que sé por la mitad de lo que ignoro.', NULL, 12, 3, 2);

-- Aristóteles (Filosofía)
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('La inteligencia consiste no sólo en el conocimiento, sino también en la destreza de aplicar los conocimientos en la práctica.', '2024-02-15', 8, 4, 2);
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('El ignorante afirma, el sabio duda y reflexiona.', NULL, 45, 4, 2);

-- Cervantes (Literatura)
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('Donde una puerta se cierra, otra se abre.', '2024-02-16', 7, 5, 3);
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('El que lee mucho y anda mucho, ve mucho y sabe mucho.', NULL, 22, 5, 3);

-- Shakespeare (Literatura)
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('Ser o no ser, esa es la cuestión.', '2024-02-17', 150, 6, 3);
INSERT INTO frases (texto, fecha_programada, visualizaciones, autor_id, categoria_id) VALUES ('El destino es el que baraja las cartas, pero nosotros somos los que jugamos.', NULL, 30, 6, 3);

-- Usuarios
-- Password is 'password' -> $2a$10$tJ9.vdf9/u41e/0J7h0yI.qH5j.9z5.z8/w..b5.b5.b5.b5.b5.b

INSERT INTO usuarios (username, password, role) VALUES ('admin', '$2a$10$VBW4FYW49Cb0XTdztvw7XOw2aFXvqDHPVYFAcZ2HnB7ucHrWDgXoen', 'ADMIN');
INSERT INTO usuarios (username, password, role) VALUES ('user', '$2a$10$VBW4FYW49Cb0XTdztvw7XOw2aFXvqDHPVYFAcZ2HnB7ucHrWDgXoen', 'STANDARD');
