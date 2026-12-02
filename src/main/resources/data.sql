INSERT INTO SEGUROS (NOMBRE, DESCRIPCION, COSTO) VALUES 
('VIDA', 'Protección económica integral para tus seres queridos en caso de fallecimiento o invalidez total.', 450.00),
('INFARTO', 'Cobertura especializada con indemnización directa ante el diagnóstico de primer infarto al miocardio.', 320.50),
('MUJER', 'Seguro diseñado para la prevención, detección oportuna y atención de padecimientos exclusivos de la mujer.', 580.00),
('ACCIDENTES PERSONALES', 'Respaldo económico inmediato para gastos médicos hospitalarios e incapacidad por accidente.', 210.00);

-- 2. GENEROS
INSERT INTO GENEROS (NOMBRE, ABREVIATURA) VALUES 
('Masculino', 'M'),
('Femenino', 'F');

-- 3. BENEFICIOS (3 beneficios por cada seguro)
INSERT INTO BENEFICIOS (NOMBRE, DESCRIPCION, ID_SEGURO) VALUES 
-- Seguro 1: VIDA
('Indemnización por fallecimiento', 'Entrega del 100% de la suma asegurada a los beneficiarios designados.', 1),
('Asistencia funeraria completa', 'Cobertura de servicios funerarios, gestoría y traslado a nivel nacional.', 1),
('Anticipo por enfermedad terminal', 'Adelanto del 30% de la suma asegurada ante diagnóstico terminal.', 1),

-- Seguro 2: INFARTO
('Pago directo por diagnóstico', 'Indemnización en una sola exhibición al confirmar el evento cardíaco.', 2),
('Ambulancia terrestre 24/7', 'Traslado de emergencia sin costo adicional los 365 días del año.', 2),
('Consulta cardiológica anual', 'Evaluación preventiva con electrocardiograma incluido.', 2),

-- Seguro 3: MUJER
('Check-up ginecológico anual', 'Incluye mastografía, papanicolaou y consulta de especialidad sin costo.', 3),
('Cobertura cáncer femenino', 'Indemnización directa ante primer diagnóstico de cáncer de mama o cervicouterino.', 3),
('Apoyo por maternidad', 'Bono económico por nacimiento de hijo o complicaciones del embarazo.', 3),

-- Seguro 4: ACCIDENTES PERSONALES
('Reembolso de gastos médicos', 'Cobertura de hospitalización, cirugías y medicamentos derivados de un accidente.', 4),
('Indemnización por pérdidas orgánicas', 'Pago porcentual según la escala de lesiones sufridas.', 4),
('Rehabilitación física', 'Hasta 15 sesiones de fisioterapia incluidas tras el alta hospitalaria.', 4);

-- 4. RESTRICCIONES (1 regla de edad por cada seguro)
INSERT INTO RESTRICCIONES (EDAD_MINIMA, EDAD_MAXIMA, ID_SEGURO) VALUES 
(18, 65, 1), -- Restricción 1 -> Seguro VIDA (18 a 65 años)
(25, 70, 2), -- Restricción 2 -> Seguro INFARTO (25 a 70 años)
(18, 60, 3), -- Restricción 3 -> Seguro MUJER (18 a 60 años)
(18, 75, 4); -- Restricción 4 -> Seguro ACCIDENTES PERSONALES (18 a 75 años)

-- 5. GENERO_RESTRICCIONES (Relación de qué géneros aplican a cada restricción)
INSERT INTO GENERO_RESTRICCIONES (ID_GENERO, ID_RESTRICCION) VALUES 
-- Seguro VIDA (Restricción 1): Ambos géneros
(1, 1),
(2, 1),
-- Seguro INFARTO (Restricción 2): Ambos géneros
(1, 2),
(2, 2),
-- Seguro MUJER (Restricción 3): Solo Femenino
(2, 3),
-- Seguro ACCIDENTES PERSONALES (Restricción 4): Ambos géneros
(1, 4),
(2, 4);