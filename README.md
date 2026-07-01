#Sistema de Gestión de Empleados
Este proyecto es una aplicación en Java que implementa un sistema básico de gestión de nóminas y empleados utilizando los principios de Programación Orientada a Objetos (POO), específicamente herencia y polimorfismo.

Descripción
El sistema permite administrar diferentes tipos de empleados, calculando sus ingresos (salarios) de acuerdo con sus condiciones laborales específicas (asalariado, por horas, por comisión, o base más comisión).

Estructura de Clases
El diseño se basa en una jerarquía de clases donde Empleado actúa como la clase base abstracta.

Empleado (Abstracta): Define los atributos comunes como nombre, apellido, número de seguro social y tipo de empleado, además de declarar el método abstracto Ingreso().

EmpleadoAsalariado: Empleados con un sueldo fijo semanal.

EmpleadoPorHoras: Empleados cuyo sueldo depende de las horas trabajadas y una tarifa por hora.

EmpleadoComision: Empleados que reciben ingresos basados en ventas brutas y una tarifa de comisión.

EmpleadoBaseMasComision: Empleados que combinan un salario base con una comisión por ventas.

Tecnologías utilizadas
Lenguaje: Java

Paradigma: Programación Orientada a Objetos (POO)

Cómo ejecutar el proyecto
Asegúrate de tener instalado el JDK (Java Development Kit).

Copia el código en un archivo llamado Main.java (o separa las clases en sus archivos correspondientes).

Compila el archivo desde tu terminal:

Bash
javac Main.java
Ejecuta el programa:

Bash
java Main
Ejemplo de uso
El sistema instancia diversos objetos de las clases hijas y muestra sus datos junto con el cálculo de su ingreso total.

Java
// Ejemplo rápido de instanciación
EmpleadoAsalariado emp = new EmpleadoAsalariado("LISSEL", "POLVO", 132421, "ASALARIADO", 2500);
emp.mostrarEmpleado();
emp.Ingreso();
Este proyecto fue desarrollado como ejercicio práctico para comprender el uso de clases abstractas y el método @Override en Java.
