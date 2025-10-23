package tarearecursividad;

import java.io.File;
import java.util.Arrays;

public class TareaRecursividad {

    //  EJERCICIO 1: Suma de elementos de un arreglo    
    // Versión Iterativa
    public static int sumaArregloIterativa(int[] arreglo) {
        int suma = 0;
      
        for (int elemento : arreglo) {
            suma += elemento;
        }
        return suma;
    }
    
    // Versión Recursiva
    public static int sumaArregloRecursiva(int[] arreglo, int indice) {
        
        // Caso Base: 
        if (indice >= arreglo.length) {
            return 0; 
        }
        
        // Caso Recursivo:
        else {
            return arreglo[indice] + sumaArregloRecursiva(arreglo, indice + 1);
        }
    }

    // Versión Iterativa
    public static int contarOcurrenciasIterativa(int[] arreglo, int x) {
        int contador = 0;
        
        for (int elemento : arreglo) {
            if (elemento == x) {
                contador++;
            }
        }
        return contador;
    }

    // Versión Recursiva 
    public static int contarOcurrenciasRecursiva(int[] arreglo, int x, int indice) {
        
        // Caso Base: 
        if (indice >= arreglo.length) {
            return 0; 
        }
        
        // Caso Recursivo:
        else {
            int cuentaActual = (arreglo[indice] == x) ? 1 : 0;
            return cuentaActual + contarOcurrenciasRecursiva(arreglo, x, indice + 1);
        }
    }

    // Versión Iterativa
    public static void imprimirArchivosIterativa(String rutaDirectorio) {

        File directorio = new File(rutaDirectorio);
        if (directorio.exists() && directorio.isDirectory()) {
            File[] archivos = directorio.listFiles();
            if (archivos != null) {
                for (File archivo : archivos) {
                    System.out.println("- " + archivo.getName() + (archivo.isDirectory() ? "/" : ""));
                }
            }
        } else {
            System.out.println("Ruta no valida o no es un directorio.");
        }
    }

    // Versión Recursiva
    public static void imprimirArchivosRecursiva(File directorio, int nivel) {
        
        // Caso Base: 
        if (!directorio.isDirectory()) {
            imprimirIndentacion(nivel);
            System.out.println("ARCHIVO: " + directorio.getName());
            return;
        }

        // Caso Recursivo: 
        imprimirIndentacion(nivel);
        System.out.println("CARPETA: " + directorio.getName() + "/");

        File[] contenidos = directorio.listFiles();
        if (contenidos != null) {
            for (File elemento : contenidos) {
                imprimirArchivosRecursiva(elemento, nivel + 1);
            }
        }
    }

    private static void imprimirIndentacion(int nivel) {
        for (int i = 0; i < nivel; i++) {
            System.out.print("|   ");
        }
    }

// Versión Iterativa
    public static String invertirCadenaIterativa(String cadena) {
        StringBuilder invertida = new StringBuilder();
        for (int i = cadena.length() - 1; i >= 0; i--) {
            invertida.append(cadena.charAt(i));
        }
        return invertida.toString();
    }
    
    // Versión Recursiva 
    public static String invertirCadenaRecursiva(String cadena) {
        
        // Caso Base:
        if (cadena == null || cadena.length() <= 1) {
            return cadena;
        }
        
        // Caso Recursivo: 
        else {
            return cadena.charAt(cadena.length() - 1) + invertirCadenaRecursiva(cadena.substring(0, cadena.length() - 1));
        }
    }

// Versión Iterativa
    public static boolean esPalindromoIterativa(int numero) {
       
        String s = String.valueOf(numero);
        int izquierda = 0;
        int derecha = s.length() - 1;
        
        while (izquierda < derecha) {
            if (s.charAt(izquierda) != s.charAt(derecha)) {
                return false;
            }
            izquierda++;
            derecha--;
        }
        return true;
    }
    
    // Versión Recursiva
    public static boolean esPalindromoRecursiva(String s) {
        
        // Caso Base 1: 
        if (s.length() <= 1) {
            return true;
        }
        
        // Caso Base 2: 
        if (s.charAt(0) != s.charAt(s.length() - 1)) {
            return false; 
        }

        // Caso Recursivo:
        else {
            return esPalindromoRecursiva(s.substring(1, s.length() - 1));
        }
    }
    
 public static void main(String[] args) {
        
        System.out.println("TAREA: RECURSIVIDAD E ITERACION ");

        int[] datosE1 = {4, 2, 7, 1};
        System.out.println("--- EJERCICIO 1: Suma de elementos ---");
        System.out.println("Arreglo: " + Arrays.toString(datosE1));
        System.out.println("Suma Iterativa: " + sumaArregloIterativa(datosE1)); 
        System.out.println("Suma Recursiva: " + sumaArregloRecursiva(datosE1, 0) + "\n");
        
        
        int[] datosE2 = {2, 4, 2, 8, 2, 3};
        int x = 2;
        System.out.println("EJERCICIO 2: Contar ocurrencias");
        System.out.println("Arreglo: " + Arrays.toString(datosE2) + ", Valor x=" + x);
        System.out.println("Cuenta Iterativa: " + contarOcurrenciasIterativa(datosE2, x));
        System.out.println("Cuenta Recursiva: " + contarOcurrenciasRecursiva(datosE2, x, 0) + "\n");


        String rutaE3 = System.getProperty("user.dir");
        File directorioRaiz = new File(rutaE3);
        System.out.println("--- EJERCICIO 3: Exploracion Recursiva de Archivos ---");
        System.out.println("Ruta de prueba: " + rutaE3);
        
        System.out.println("\n[Version Iterativa - Listado Basico del Raiz]");
        imprimirArchivosIterativa(rutaE3);
        
        System.out.println("\n[Version Recursiva - Jerarquica Completa]");
        imprimirArchivosRecursiva(directorioRaiz, 0);
        System.out.println("\n");
        

        String cadenaE4 = "hola"; // Ejemplo: aloh [cite: 31, 32]
        System.out.println("--- EJERCICIO 4: Invertir una cadena ---");
        System.out.println("Original: " + cadenaE4);
        System.out.println("Invertida Iterativa: " + invertirCadenaIterativa(cadenaE4));
        System.out.println("Invertida Recursiva: " + invertirCadenaRecursiva(cadenaE4) + "\n");

        int numeroE5 = 12321; // Ejemplo: Verdadero [cite: 35, 36]
        System.out.println("--- EJERCICIO 5: Nimero Palindromo ---");
        System.out.println("Numero: " + numeroE5);
        System.out.println("Palindromo Iterativo: " + esPalindromoIterativa(numeroE5));
        
       
        System.out.println("Palindromo Recursivo: " + esPalindromoRecursiva(String.valueOf(numeroE5)) + "\n");
        
        System.out.println("--- FIN DE LA TAREA ---");
    }
}