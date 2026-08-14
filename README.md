# Proyecto VS Code - Persona

Proyecto para la actividad "Cinturón negro de VS Code: atajos para Java".

## Archivos
- `src/Persona.java`: POJO con nombre, edad y email.
- `src/PersonaTest.java`: pruebas unitarias JUnit.
- `src/Main.java`: ejecución de dos objetos Persona.
- `pom.xml`: configuración Maven y JUnit.

## Ejecución
Si se usa Maven:
- `mvn test` para ejecutar las pruebas.
- Ejecutar `Main.java` desde VS Code con Ctrl+F5.

## Depuración
1. Abrir `Main.java`.
2. Colocar el cursor en `persona1.setEdad(19);`.
3. Presionar F9.
4. Presionar F5.
5. Avanzar con F10 y observar Variables.
6. Detener con Shift+F5.
