Sistema de Gestión y Control de Inventario para La Universal Ferretería y Herramientas
Resumen
Prototipo académico desarrollado en Java para apoyar el control básico de inventario de La Universal Ferretería y Herramientas. Permite registrar productos, consultar existencias, buscar por ID, actualizar cantidades y registrar entradas y salidas de mercancía.

La aplicación cuenta con una interfaz de consola. Los datos se almacenan temporalmente en memoria y se pierden al cerrar el programa. Esta versión no utiliza una base de datos.
Funcionalidades
- Registrar productos con ID, nombre, precio y cantidad inicial.
- Consultar el inventario.
- Buscar productos por ID.
- Actualizar la cantidad disponible.
- Registrar entradas de mercancía.
- Registrar salidas de mercancía.
- Validar cantidades para evitar valores negativos y salidas superiores a las existencias.
Tecnologías
- Java 17
- Apache Maven 3.10.2
- JUnit 5
- Git y GitHub
- GitHub Projects
Requisitos
- JDK 17 o superior.
- Apache Maven 3.10.2 o superior.
- Git (opcional, para clonar el repositorio).
Instalación
Clona el repositorio:
git clone https://github.com/danielal23/sistema-inventario-ferreteria.git
cd sistema-inventario-ferreteria
Compilar y ejecutar pruebas
mvn clean package
Este comando compila el proyecto, ejecuta las pruebas automatizadas y genera el JAR.

Resultado verificado localmente el 3 de diciembre de 2026:
- Pruebas ejecutadas: 7
- Fallos: 0
- Errores: 0
- Omitidas: 0
- Resultado: BUILD SUCCESS
Ejecutar la aplicación
java -jar target/sistema-inventario-1.0-SNAPSHOT.jar
Menú del sistema
1. Registrar producto
2. Consultar inventario
3. Buscar producto por ID
4. Actualizar inventario
5. Registrar entrada
6. Registrar salida
7. Salir
Pruebas manuales realizadas
Se registró un producto de prueba (Martillo, ID 1) con 10 unidades. Después se registró una entrada de 5 unidades y una salida de 3 unidades. El inventario quedó en 12 unidades. Al intentar retirar 20 unidades, el sistema rechazó la operación con el mensaje Error: No hay suficiente inventario.
Estructura principal
sistema-inventario-ferreteria/
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── Main.java
│   │       └── Producto.java
│   └── test/
│       └── java/
│           └── ProductoTest.java
├── pom.xml
├── .travis.yml
└── README.md
Configuración de CI
El repositorio contiene .travis.yml, configurado para utilizar OpenJDK 17 y ejecutar mvn clean test. La existencia del archivo no significa que una ejecución remota de Travis CI haya sido verificada; los resultados de pruebas indicados arriba corresponden a Maven ejecutado localmente.
Flujo de trabajo y contribución
1. Crear una rama para la funcionalidad o corrección.
2. Realizar los cambios.
3. Ejecutar mvn clean package.
4. Crear un commit descriptivo.
5. Subir la rama al repositorio.
6. Abrir un Pull Request hacia develop.
El proyecto utiliza las ramas principales master y develop, ramas feature para funcionalidades, Issues, Pull Requests, milestones Beta y General Availability (GA), y GitHub Projects para el seguimiento de actividades.
Mejoras futuras
- Agregar una base de datos para conservar los registros.
- Incorporar historial de movimientos y reportes.
- Desarrollar una interfaz gráfica.
- Ampliar las pruebas automatizadas.
- Verificar la ejecución remota de la integración continua.
Repositorio
https://github.com/danielal23/sistema-inventario-ferreteria
