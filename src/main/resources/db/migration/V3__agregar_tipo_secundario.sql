ALTER TABLE pokemon ADD COLUMN tipo_secundario VARCHAR(30);

UPDATE pokemon SET tipo_secundario = 'Veneno' WHERE nombre = 'Bulbasaur';