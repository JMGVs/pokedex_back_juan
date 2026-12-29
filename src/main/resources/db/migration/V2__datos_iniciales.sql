INSERT INTO entrenador (nombre, ciudad, descripcion, imagen_url) VALUES
('Ash',   'Pueblo Paleta',   'Sueña con ser Maestro Pokémon',      'assets/entrenadores/Ash.png'),
('Misty', 'Ciudad Celeste',  'Especialista en Pokémon de agua',    'assets/entrenadores/Misty.png'),
('Brock', 'Ciudad Plateada', 'Especialista en Pokémon de roca',    'assets/entrenadores/Brock.png');

INSERT INTO pokemon (nombre, tipo, descripcion, imagen_url, nivel, hp, fecha_captura, entrenador_id) VALUES
('Pikachu',   'Eléctrico', 'Guarda electricidad en sus mejillas', 'assets/pokemon/pikachu.jpg',   25, 90, '2026-01-10', 1),
('Bulbasaur', 'Planta',    'Lleva una semilla en el lomo',        'assets/pokemon/bulbasaur.png', 12, 80, '2026-01-15', 1);