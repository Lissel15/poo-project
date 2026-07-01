Sistema de Gestión de Empleados en Java
Este proyecto es una implementación educativa de un sistema de nómina que utiliza los pilares de la Programación Orientada a Objetos (POO) en Java, tales como la herencia, el polimorfismo y el uso de clases abstractas.

📋 Descripción del Proyecto
El sistema permite gestionar diferentes perfiles de empleados dentro de una organización. Cada tipo de empleado tiene una lógica distinta para el cálculo de sus ingresos, lo cual se maneja a través de la clase base abstracta Empleado y sus respectivas extensiones.

Jerarquía de Clases
Empleado (Abstract): Clase base con atributos comunes (nombre, apellido, NSS).

EmpleadoAsalariado: Sueldo fijo semanal.

EmpleadoPorHoras: Salario calculado por horas trabajadas.

EmpleadoComision: Ingresos basados en porcentaje de ventas.

EmpleadoBaseMasComision: Salario base más comisión por ventas.

🚀 Características
Polimorfismo: Implementación de métodos abstractos para cálculos específicos por tipo de empleado.

Validación: Manejo básico de datos inválidos (ej. horas trabajadas fuera de rango o ventas nulas).

Modularidad: Estructura clara para facilitar la escalabilidad del sistema.

🛠️ Requisitos
JDK 8 o superior.

Cualquier editor de texto o IDE (IntelliJ IDEA, Eclipse, VS Code).

💻 Instalación y Ejecución
Clona el repositorio:

Bash
git clone https://github.com/tu-usuario/nombre-del-repo.git
Compila los archivos Java:

Bash
javac *.java
Ejecuta la clase principal:

Bash
java main
📝 Ejemplo de Uso
El programa genera objetos de cada tipo de empleado y despliega su información detallada y cálculo de ingresos en consola:

Java
EmpleadoAsalariado emp = new EmpleadoAsalariado("LISSEL", "POLVO", 132421, "ASALARIADO", 2500);
emp.mostrarEmpleado();
emp.Ingreso();
