CREATE TABLE director (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(100) NOT NULL,
  last_name VARCHAR(100) NOT NULL
);

CREATE TABLE actor (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  first_name VARCHAR(100) NOT NULL,
  last_name VARCHAR(100) NOT NULL
);

CREATE TABLE movie (
  id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  genre VARCHAR(255) NOT NULL,
  release_year INT NOT NULL,
  duration_minutes INT NOT NULL,
  director_id INT NOT NULL,
  FOREIGN KEY (director_id) REFERENCES director (id)
);

CREATE TABLE movie_actor (
  movie_id INT NOT NULL,
  actor_id INT NOT NULL,
  PRIMARY KEY (movie_id, actor_id),
  FOREIGN KEY (movie_id) REFERENCES movie (id),
  FOREIGN KEY (actor_id) REFERENCES actor (id)
);

INSERT INTO director (first_name, last_name) VALUES
  ('Alice', 'Bidon'),
  ('Bruno', 'Factice'),
  ('Chloé', 'Exemple');

INSERT INTO actor (first_name, last_name) VALUES
  ('David', 'Test'),
  ('Emma', 'Dupont'),
  ('Farid', 'Martin'),
  ('Gina', 'Durand'),
  ('Hugo', 'Petit'),
  ('Inès', 'Moreau');

INSERT INTO movie (title, genre, release_year, duration_minutes, director_id) VALUES
  ('Le Film Bidon', 'Comédie', 2001, 90, 1),
  ('La Nuit Factice', 'Thriller', 2010, 105, 2),
  ('Un Exemple Parfait', 'Drame', 2020, 120, 3);

INSERT INTO movie_actor (movie_id, actor_id) VALUES
  (1, 1), (1, 2),
  (2, 3), (2, 4),
  (3, 5), (3, 6);