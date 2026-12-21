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




INSERT INTO director (first_name, last_name)
VALUES ('Ridley', 'Scott'),
       ('Christopher', 'Nolan'),
       ('Quentin', 'Tarantino'),
       ('Steven', 'Spielberg'),
       ('Luc', 'Besson');

INSERT INTO actor (first_name, last_name) VALUES
  ('Sigourney', 'Weaver'),
  ('Tom', 'Skerritt'),
  ('John', 'Hurt'),
  ('Leonardo', 'DiCaprio'),
  ('Joseph', 'Gordon-Levitt'),
  ('Marion', 'Cotillard'),
  ('John', 'Travolta'),
  ('Samuel L.', 'Jackson'),
  ('Uma', 'Thurman'),
  ('Roy', 'Scheider'),
  ('Robert', 'Shaw'),
  ('Richard', 'Dreyfuss'),
  ('Jean', 'Reno'),
  ('Gary', 'Oldman'),
  ('Natalie', 'Portman');

INSERT INTO movie (title, genre, release_year, duration_minutes, director_id) VALUES
  ('Alien', 'Science-fiction', 1979, 117, 1),
  ('Inception', 'Science-fiction', 2010, 148, 2),
  ('Pulp Fiction', 'Policier', 1994, 154, 3),
  ('Les Dents de la mer', 'Thriller', 1975, 124, 4),
  ('Léon', 'Thriller', 1994, 110, 5);

INSERT INTO movie_actor (movie_id, actor_id) VALUES
  (1, 1), (1, 2), (1, 3),
  (2, 4), (2, 5), (2, 6),
  (3, 7), (3, 8), (3, 9),
  (4, 10), (4, 11), (4, 12),
  (5, 13), (5, 14), (5, 15);