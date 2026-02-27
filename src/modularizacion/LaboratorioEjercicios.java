package modularizacion;
import java.util.Scanner;
import java.util.Random;


public class LaboratorioEjercicios {
    
    public static void main(String[] args) {
        MenuPrincipal menu = new MenuPrincipal();
        menu.iniciar();
    }
}

// Clase separada para el menú principal
class MenuPrincipal {
    private Scanner scanner;
    private ValidadorEntradas validador;
    private Ejercicios ejercicios;
    
    public MenuPrincipal() {
        this.scanner = new Scanner(System.in);
        this.validador = new ValidadorEntradas(scanner);
        this.ejercicios = new Ejercicios(scanner, validador);
    }
    
    public void iniciar() {
        int opcion;
        
        do {
            mostrarMenu();
            opcion = validador.leerEnteroValidado("Seleccione una opción: ", 0, 10);
            
            ejecutarOpcion(opcion);
            
            if (opcion != 0) {
                System.out.println("\nPresione Enter para continuar...");
                scanner.nextLine();
            }
            
        } while (opcion != 0);
        
        scanner.close();
    }
    
    private void mostrarMenu() {
        System.out.println("\n=== LABORATORIO DE EJERCICIOS JAVA ===");
        System.out.println("1.  Calculadora básica");
        System.out.println("2.  Validación de contraseña");
        System.out.println("3.  Números primos");
        System.out.println("4.  Suma de números pares");
        System.out.println("5.  Conversión de temperatura");
        System.out.println("6.  Contador de vocales");
        System.out.println("7.  Cálculo de factorial");
        System.out.println("8.  Juego de adivinanza");
        System.out.println("9.  Paso por referencia (intercambio)");
        System.out.println("10. Tabla de multiplicar");
        System.out.println("0.  Salir");
        System.out.println("========================================");
    }
    
    private void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1: ejercicios.ejercicioCalculadora(); break;
            case 2: ejercicios.ejercicioValidacionPassword(); break;
            case 3: ejercicios.ejercicioNumerosPrimos(); break;
            case 4: ejercicios.ejercicioSumaPares(); break;
            case 5: ejercicios.ejercicioConversionTemperatura(); break;
            case 6: ejercicios.ejercicioContadorVocales(); break;
            case 7: ejercicios.ejercicioFactorial(); break;
            case 8: ejercicios.ejercicioAdivinanza(); break;
            case 9: ejercicios.ejercicioPasoPorReferencia(); break;
            case 10: ejercicios.ejercicioTablaMultiplicar(); break;
            case 0: System.out.println("¡Gracias por usar el programa! Hasta luego."); break;
            default: System.out.println("Opción no válida");
        }
    }
}

// Clase separada para validación de entradas
class ValidadorEntradas {
    private Scanner scanner;
    
    public ValidadorEntradas(Scanner scanner) {
        this.scanner = scanner;
    }
    
    public int leerEnteroValidado(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número entero válido.");
            }
        }
    }
    
    public int leerEnteroValidado(String mensaje, int min, int max) {
        while (true) {
            int numero = leerEnteroValidado(mensaje);
            if (numero >= min && numero <= max) {
                return numero;
            }
            System.out.println("Error: El número debe estar entre " + min + " y " + max);
        }
    }
    
    public double leerDoubleValidado(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un número válido.");
            }
        }
    }
}

// Clase separada con operaciones matemáticas
class OperacionesMatematicas {
    public static double sumar(double a, double b) { return a + b; }
    public static double restar(double a, double b) { return a - b; }
    public static double multiplicar(double a, double b) { return a * b; }
    public static double dividir(double a, double b) { return a / b; }
    
    public static boolean esPrimo(int numero) {
        if (numero <= 1) return false;
        if (numero == 2) return true;
        if (numero % 2 == 0) return false;
        
        for (int i = 3; i <= Math.sqrt(numero); i += 2) {
            if (numero % i == 0) return false;
        }
        return true;
    }
    
    public static long calcularFactorial(int numero) {
        if (numero == 0 || numero == 1) return 1;
        
        long resultado = 1;
        for (int i = 2; i <= numero; i++) {
            resultado *= i;
        }
        return resultado;
    }
}

// Clase separada para conversiones
class ConversorTemperatura {
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }
    
    public static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }
}

// Clase separada para procesamiento de texto
class ProcesadorTexto {
    public static int contarVocales(String texto) {
        int contador = 0;
        String vocales = "aeiouáéíóúAEIOUÁÉÍÓÚ";
        
        for (int i = 0; i < texto.length(); i++) {
            if (vocales.indexOf(texto.charAt(i)) != -1) {
                contador++;
            }
        }
        return contador;
    }
}

// Clase separada para el juego
class JuegoAdivinanza {
    private Random random;
    
    public JuegoAdivinanza() {
        this.random = new Random();
    }
    
    public int generarNumeroSecreto() {
        return random.nextInt(100) + 1;
    }
    
    public String verificarIntento(int intento, int secreto) {
        if (intento < secreto) {
            return "El número es mayor.";
        } else if (intento > secreto) {
            return "El número es menor.";
        } else {
            return "¡Correcto!";
        }
    }
}

// Clase para simular paso por referencia
class ParNumeros {
    private int a;
    private int b;
    
    public ParNumeros(int a, int b) {
        this.a = a;
        this.b = b;
    }
    
    public int getA() { return a; }
    public int getB() { return b; }
    
    public void intercambiar() {
        int temp = a;
        a = b;
        b = temp;
    }
    
    @Override
    public String toString() {
        return "a = " + a + ", b = " + b;
    }
}

// Clase principal que contiene TODOS los ejercicios
class Ejercicios {
    private Scanner scanner;
    private ValidadorEntradas validador;
    private JuegoAdivinanza juego;
    
    public Ejercicios(Scanner scanner, ValidadorEntradas validador) {
        this.scanner = scanner;
        this.validador = validador;
        this.juego = new JuegoAdivinanza();
    }
    
    // 1. Calculadora básica
    public void ejercicioCalculadora() {
        System.out.println("\n--- CALCULADORA BÁSICA ---");
        
        double num1 = validador.leerDoubleValidado("Ingrese el primer número: ");
        double num2 = validador.leerDoubleValidado("Ingrese el segundo número: ");
        
        System.out.println("\nOperaciones disponibles:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        
        int opcion = validador.leerEnteroValidado("Seleccione operación (1-4): ", 1, 4);
        
        double resultado = 0;
        switch (opcion) {
            case 1: resultado = OperacionesMatematicas.sumar(num1, num2); break;
            case 2: resultado = OperacionesMatematicas.restar(num1, num2); break;
            case 3: resultado = OperacionesMatematicas.multiplicar(num1, num2); break;
            case 4: 
                if (num2 != 0) {
                    resultado = OperacionesMatematicas.dividir(num1, num2);
                } else {
                    System.out.println("Error: No se puede dividir entre cero.");
                    return;
                }
                break;
        }
        
        System.out.println("Resultado: " + resultado);
    }
    
    // 2. Validación de contraseña
    public void ejercicioValidacionPassword() {
        System.out.println("\n--- VALIDACIÓN DE CONTRASEÑA ---");
        String password;
        
        do {
            System.out.print("Ingrese la contraseña: ");
            password = scanner.nextLine();
            
            if (password.equals("1234")) {
                System.out.println("✅ Acceso concedido");
                break;
            } else {
                System.out.println("❌ Contraseña incorrecta. Intente nuevamente.");
            }
        } while (true);
    }
    
    // 3. Números primos
    public void ejercicioNumerosPrimos() {
        System.out.println("\n--- NÚMEROS PRIMOS ---");
        int numero = validador.leerEnteroValidado("Ingrese un número entero positivo: ", 1, Integer.MAX_VALUE);
        
        if (OperacionesMatematicas.esPrimo(numero)) {
            System.out.println(numero + " es un número primo.");
        } else {
            System.out.println(numero + " no es un número primo.");
        }
    }
    
    // 4. Suma de números pares
    public void ejercicioSumaPares() {
        System.out.println("\n--- SUMA DE NÚMEROS PARES ---");
        System.out.println("Ingrese números enteros (0 para terminar):");
        
        int suma = 0;
        int numero;
        
        while (true) {
            numero = validador.leerEnteroValidado("Número: ");
            if (numero == 0) break;
            
            if (numero % 2 == 0) {
                suma += numero;
            }
        }
        
        System.out.println("La suma de los números pares ingresados es: " + suma);
    }
    
    // 5. Conversión de temperatura
    public void ejercicioConversionTemperatura() {
        System.out.println("\n--- CONVERSIÓN DE TEMPERATURA ---");
        System.out.println("1. Celsius a Fahrenheit");
        System.out.println("2. Fahrenheit a Celsius");
        
        int opcion = validador.leerEnteroValidado("Seleccione conversión (1-2): ", 1, 2);
        
        double temperatura = validador.leerDoubleValidado("Ingrese la temperatura: ");
        double resultado;
        
        if (opcion == 1) {
            resultado = ConversorTemperatura.celsiusToFahrenheit(temperatura);
            System.out.println(temperatura + "°C = " + resultado + "°F");
        } else {
            resultado = ConversorTemperatura.fahrenheitToCelsius(temperatura);
            System.out.println(temperatura + "°F = " + resultado + "°C");
        }
    }
    
    // 6. Contador de vocales
    public void ejercicioContadorVocales() {
        System.out.println("\n--- CONTADOR DE VOCALES ---");
        System.out.print("Ingrese una cadena de texto: ");
        String texto = scanner.nextLine();
        
        int cantidadVocales = ProcesadorTexto.contarVocales(texto);
        System.out.println("La cadena contiene " + cantidadVocales + " vocal(es).");
    }
    
    // 7. Cálculo de factorial
    public void ejercicioFactorial() {
        System.out.println("\n--- CÁLCULO DE FACTORIAL ---");
        int numero = validador.leerEnteroValidado("Ingrese un número entero no negativo: ", 0, Integer.MAX_VALUE);
        
        long factorial = OperacionesMatematicas.calcularFactorial(numero);
        System.out.println(numero + "! = " + factorial);
    }
    
    // 8. Juego de adivinanza
    public void ejercicioAdivinanza() {
        System.out.println("\n--- JUEGO DE ADIVINANZA ---");
        System.out.println("He generado un número entre 1 y 100. ¿Puedes adivinarlo?");
        
        int numeroSecreto = juego.generarNumeroSecreto();
        int intento;
        int intentos = 0;
        
        do {
            intento = validador.leerEnteroValidado("Ingrese su número: ", 1, 100);
            intentos++;
            
            String resultado = juego.verificarIntento(intento, numeroSecreto);
            System.out.println(resultado);
            
        } while (intento != numeroSecreto);
        
        System.out.println("🎉 ¡Has adivinado en " + intentos + " intento(s)!");
    }
    
    // 9. Paso por referencia
    public void ejercicioPasoPorReferencia() {
        System.out.println("\n--- PASO POR REFERENCIA (INTERCAMBIO) ---");
        
        ParNumeros numeros = new ParNumeros(10, 20);
        
        System.out.println("Valores originales: " + numeros);
        
        numeros.intercambiar();
        
        System.out.println("Valores después del intercambio: " + numeros);
        System.out.println("\n✓ En Java, simulamos paso por referencia usando objetos.");
    }
    
    // 10. Tabla de multiplicar
    public void ejercicioTablaMultiplicar() {
        System.out.println("\n--- TABLA DE MULTIPLICAR ---");
        int numero = validador.leerEnteroValidado("Ingrese un número entero: ");
        
        mostrarTablaMultiplicar(numero);
    }
    
    private void mostrarTablaMultiplicar(int numero) {
        System.out.println("\nTabla de multiplicar del " + numero + ":");
        System.out.println("================================");
        
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%2d x %2d = %3d%n", numero, i, numero * i);
        }
    }
}