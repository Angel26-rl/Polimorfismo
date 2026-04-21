package animal;

import animal.UsoAnimal;
import figura.UsoFigura;
import empleado.UsoEmpleado;
import cuenta.UsoCuenta;
import transporte.UsoTransporte;
import persona.UsoPersona;
import vehiculo.UsoVehiculo;
import producto.UsoProducto;
import instrumento.UsoInstrumento;
import trabajador.UsoTrabajador;



/*
PROYECTO: Polimorfismo en Java

En este proyecto se aplicó el concepto de herencia en programación
orientada a objetos, utilizando clases base y clases hijas
que sobrescriben métodos.

Se utilizó la anotación @Override para redefinir comportamientos
en las clases hijas según el contexto del ejercicio.

Se implementó polimorfismo en todos los casos, utilizando
referencias del tipo base que apuntan a objetos del tipo hijo.

Esto permite que el método ejecutado dependa del objeto real
y no del tipo de referencia.

Se desarrollaron distintos ejercicios prácticos donde se
probaron los métodos mediante la creación de objetos
y la ejecución de sus comportamientos en consola.
*/




public class Main {

    public static void main(String[] args) {

        System.out.println("=== PROYECTO POLIMORFISMO ===");
        
        // Ejecutar Animal y Perro 
        UsoAnimal.ejecutar();
        
        /*
        Se aplicó herencia creando la clase Animal como base
        y la clase Perro como clase hija.

        Se sobrescribió el método hacerSonido() usando @Override.

        En el método main se utilizó polimorfismo, declarando
        una variable de tipo Animal que apunta a un objeto Perro.

        Al llamar al método hacerSonido(), se ejecuta el método
        de la clase Perro, demostrando que el comportamiento
        depende del objeto real.
        */
        
        System.out.println("=== 1 ===");
        System.out.println("=========");

        // Ejecutar Figura y Rectangulo
        UsoFigura.ejecutar();
        
        /*
        Se aplicó herencia utilizando la clase Figura como base
        y la clase Rectangulo como clase hija.

        Se sobrescribió el método area() usando @Override
        para calcular el área del rectángulo.

        Se utilizó polimorfismo, declarando una variable de tipo Figura
        que apunta a un objeto Rectangulo.

        Al llamar al método area(), se ejecuta el método de la clase Rectangulo,
        demostrando que el comportamiento depende del objeto real.
        */
        
        System.out.println("=== 2 ===");
        System.out.println("=========");
        
        // Ejecutar Empleado y Vendedor
        UsoEmpleado.ejecutar();
        
        /*
        Se aplicó herencia utilizando la clase Empleado como base
        y la clase Vendedor como clase hija.

        Se sobrescribió el método resumen() usando @Override
        para mostrar información adicional.

        Se utilizó polimorfismo, declarando una variable de tipo Empleado
        que apunta a un objeto Vendedor.

        Al llamar al método resumen(), se ejecuta el método
        de la clase Vendedor.
        */
        
        System.out.println("=== 3 ===");
        System.out.println("=========");
        
        // Ejecutar Cuenta y CuentaAhorro
        UsoCuenta.ejecutar();
        
        /*
        Se aplicó herencia utilizando la clase Cuenta como base
        y la clase CuentaAhorro como clase hija.

        Se sobrescribió el método depositar() usando @Override
        para agregar un interés al monto depositado.

        Se utilizó polimorfismo, declarando una variable de tipo Cuenta
        que apunta a un objeto CuentaAhorro.

        Al llamar al método depositar(), se ejecuta la versión
        de la clase CuentaAhorro, aplicando el interés.
        */
        
        System.out.println("=== 4 ===");
        System.out.println("=========");
        
        // Ejecutar Transporte y Avion
        UsoTransporte.ejecutar();
        
        /*
        Se aplicó herencia utilizando la clase Transporte como base
        y la clase Avion como clase hija.

        Se sobrescribió el método moverse() usando @Override
        para definir el comportamiento del avión.

        Se utilizó polimorfismo, declarando una variable de tipo Transporte
        que apunta a un objeto Avion.

        Al ejecutar el método moverse(), se ejecuta el método
        de la clase Avion.
        */
        
        System.out.println("=== 5 ===");
        System.out.println("=========");
        
        // Ejecutar Persona y Estudiante
        UsoPersona.ejecutar();
        
        /*
        Se aplicó herencia utilizando la clase Persona como base
        y la clase Estudiante como clase hija.

        Se sobrescribió el método presentarse() usando @Override
        para agregar información adicional del estudiante.

        Se utilizó polimorfismo, declarando una variable de tipo Persona
        que apunta a un objeto Estudiante.

        Al ejecutar el método presentarse(), se ejecuta el método
        de la clase Estudiante.
        */
        
        System.out.println("=== 6 ===");
        System.out.println("=========");
        
        // Ejecutar Vehículo y Motocicleta
        UsoVehiculo.ejecutar();
        
        /*
        Se aplicó herencia utilizando la clase Vehiculo como base
        y la clase Motocicleta como clase hija.

        Se sobrescribió el método encender() usando @Override
        para definir el comportamiento específico.

        Se utilizó polimorfismo, declarando una variable de tipo Vehiculo
        que apunta a un objeto Motocicleta.

        Al ejecutar el método encender(), se ejecuta el método
        de la clase Motocicleta.
        */
        
        System.out.println("=== 7 ===");
        System.out.println("=========");
        
        // Ejecutar Producto y Producto Digital
        UsoProducto.ejecutar();
        
        /*
        Se aplicó herencia utilizando la clase Producto como base
        y la clase ProductoDigital como clase hija.

        Se sobrescribió el método mostrarDescripcion() usando @Override
        para agregar información adicional.

        Se utilizó polimorfismo, declarando una variable de tipo Producto
        que apunta a un objeto ProductoDigital.

        Al ejecutar el método mostrarDescripcion(), se ejecuta
        el método de la clase ProductoDigital.
        */
        
        System.out.println("=== 8 ===");
        System.out.println("=========");
        
        // Ejecutar Instrumento y Guitarra
        UsoInstrumento.ejecutar();
        
        /*
        Se aplicó herencia utilizando la clase Instrumento como base
        y la clase Guitarra como clase hija.

        Se sobrescribió el método tocar() usando @Override
        para definir el comportamiento específico.

        Se utilizó polimorfismo, declarando una variable de tipo Instrumento
        que apunta a un objeto Guitarra.

        Al ejecutar el método tocar(), se ejecuta el método
        de la clase Guitarra.
        */
        
        System.out.println("=== 9 ===");
        System.out.println("=========");
        
        // Ejecutar Trabajador y Trabajador por Hora
        UsoTrabajador.ejecutar();
        
        /*
        Se aplicó herencia utilizando la clase Trabajador como base
        y la clase TrabajadorPorHora como clase hija.

        Se sobrescribió el método calcularPago() usando @Override
        para calcular el pago en base a horas trabajadas
        y pago por hora.

        Se utilizó polimorfismo, declarando una variable de tipo Trabajador
        que apunta a un objeto TrabajadorPorHora.

        Al ejecutar el método calcularPago(), se ejecuta el método
        de la clase TrabajadorPorHora.
        */
        
        System.out.println("=== 10 ===");
        System.out.println("==========");
        
       
    }
}