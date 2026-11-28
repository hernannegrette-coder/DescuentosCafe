# Calculadora de descuentos para una cafetería

Proyecto integrador de Programación Orientada a Objetos II (Unidades I, II y III).
La app recibe el monto de una compra, aplica una regla de descuento y muestra el total final en una ventana Swing. Al abrirse, intenta conectarse a una base SQLite local y muestra el resultado en pantalla.

## Estructura

```
src/
  modelo/        Producto (abstracta), Bebida, Comida, Pedido, ReglaDescuento (interfaz)
  logica/        CalculoDescuento (interfaz funcional), ReglaPorMonto (lambda), ServicioDescuento
  controlador/   ControladorDescuentos (valida la entrada y arma el mensaje)
  vista/         VentanaDescuentos (JFrame, JPanel, JTextField, JButton, JTextArea)
  datos/         GestorBD (JDBC + SQLite, try-with-resources)
  Main.java      Arma las piezas y abre la ventana
test/            PruebasLogica.java (pruebas sin JUnit)
docs/            Informe Proyecto Integrador.pdf y diagrama de clases (SVG y código Mermaid)
lib/             Driver sqlite-jdbc (jar)
ejecutar.sh / .bat   Compilan y abren la aplicación
```

## Cómo ejecutarlo

El driver de SQLite (`lib/sqlite-jdbc.jar`) ya viene incluido. Hace falta tener instalado el JDK 17 o superior.

- **Linux / macOS:** `./ejecutar.sh`
- **Windows:** doble clic en `ejecutar.bat`

Los scripts compilan el código y abren la ventana. Para hacerlo a mano:

```
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp "out:lib/*" Main          (en Windows: "out;lib/*")
```

En IntelliJ IDEA: abre la carpeta, marca `src` como *Sources Root*, agrega `lib/sqlite-jdbc.jar` en *Project Structure > Libraries* y ejecuta `Main`. En NetBeans o Eclipse, agrega el mismo jar a las librerías del proyecto.

Al abrir, el `JTextArea` muestra "Conexión exitosa a la base de datos (SQLite ...)" y se crea el archivo `descuentos.db`. Si el jar no está en el classpath, la app abre igual y muestra un mensaje de error de conexión; el cálculo de descuentos funciona sin base de datos.

## Pruebas

```
javac -d out $(find src test -name "*.java")
java -cp out PruebasLogica
```

## Diagrama de clases

![Diagrama de clases](docs/Diagrama%20de%20clases%20del%20proyecto.svg)

## Dónde se cumple cada requisito

| Requisito | Dónde |
|---|---|
| Producto como clase base, Bebida y Comida heredan (herencia y polimorfismo) | `modelo/Producto`, `Bebida`, `Comida` (`getCategoria()` y `descripcion()` se sobrescriben) |
| ReglaDescuento como interfaz | `modelo/ReglaDescuento` |
| Abierto/cerrado: reglas nuevas sin tocar el código existente | `ServicioDescuento` solo conoce la interfaz; se agrega una regla con `agregarRegla(...)` |
| Bajo acoplamiento entre lógica y vista | La vista solo habla con `ControladorDescuentos`; la lógica no importa nada de Swing |
| Interfaz funcional y lambda (>$10 → 15 %, si no 0 %) | `logica/CalculoDescuento` y `ReglaPorMonto.reglaEstandar()` |
| GUI con JFrame, JPanel, JTextField, JButton y JTextArea | `vista/VentanaDescuentos` |
| ActionListener: leer monto, aplicar lambda, mostrar total | `VentanaDescuentos.alCalcular()` |
| Conexión JDBC con try-catch de SQLException y try-with-resources | `datos/GestorBD.probarConexion()` |
| Error de conexión visible en el JTextArea | `VentanaDescuentos` muestra lo que devuelve `verificarConexion()` |

## Git

Historial del proyecto:

1. Estructura inicial y modelo POO
2. Lógica de descuento con interfaz funcional y lambda
3. GUI con Swing y controlador MVC
4. Conexión JDBC a SQLite con try-with-resources
5. README y diagrama de clases

Para subirlo a la nube:

```
git remote add origin https://github.com/TU_USUARIO/DescuentosCafe.git
git push -u origin main
```

Los commits quedaron con un autor de relleno. Para poner el tuyo antes de subir:

```
git config user.name "Tu nombre"
git config user.email "tu_correo@ejemplo.com"
git rebase --root --exec "git commit --amend --reset-author --no-edit"
```
