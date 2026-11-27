package lab7p1_juliomartinez;
import java.util.Scanner;
import java.util.Random;
public class Lab7P1_JulioMartinez {
    static Scanner leer = new Scanner(System.in);
    static Random r = new Random();
    public static void main(String[] args) {
        int op = menu();
        while (op != 4){
            switch (op){
                case 1:{
                    ejercicio1();
                    break;
                }
                case 2:{
                    ejercicio2();
                    break; 
                }
                
                case 3:{
                    ejercicio3();
                    break;
                }
                
                default:
                    System.out.println("Ese numero no esta");
            }
            op = menu();
        }
    }
    
    public static int menu(){
        System.out.println("--MENU--");
        System.out.println("1. Overhiped 6");
        System.out.println("2. Monstruos de U");
        System.out.println("3. Rotando de chamba");
        System.out.println("4. Salir");
        System.out.print("Ingrese lo que desea hacer: ");
        int op = leer.nextInt();
        return op;
    }
    
    public static void ejercicio1(){
        System.out.println("Ingrese el tamano de la matriz: ");
        int tam = leer.nextInt();
        while (tam < 4 || tam > 9){
            System.out.println("Ingrese el tamano de la matriz: ");
            tam = leer.nextInt();
        }
        System.out.println("Ingrese el valor minimo: ");
        int min = leer.nextInt();
        
        while (min < 1){
            System.out.println("Ingrese el valor minimo: ");
            min = leer.nextInt();
        }
        System.out.println("Ingrese el valor maximo: ");
        int max = leer.nextInt();
        
        while(max < min){
            System.out.println("Ingrese el valor maximo: ");
            max = leer.nextInt();
        }
        
        System.out.printf("Resultado final: %d%n%n", OperacionZ(min,max,tam));     
    }
    
    public static void ejercicio2(){
        int min = 1;
        int max = 9;
        System.out.println("Escoja un tamano para la matriz (5 a 11):");
        int tam = leer.nextInt();
        while (tam < 5 || tam > 11){
            System.out.println("Escoja un tamano para la matriz (5 a 11):");
            tam = leer.nextInt();
        }
        System.out.println("Seleccione un numero buscado(1 a 9):");
        int num = leer.nextInt();
        while (num < 1 || num > 9){
            System.out.println("Seleccione un numero buscado(1 a 9):");
            num = leer.nextInt();
        }
        
        int [] [] m = new int [tam][tam];
        m = genMatriz(1,9,tam);
        System.out.println("Matriz construida:");
        PrintMatriz(m);
        System.out.println("Las frecuencias por fila son:");
        PrintArray(CalcFrecuencias(m,tam,num,false));
        System.out.println("Las frecuencias por columna son:");
        PrintArray(CalcFrecuencias(m,tam,num,true));
    }
    
    public static void ejercicio3(){
        System.out.println("Ingrese el tamano de la matriz: ");
        int tam = leer.nextInt();
        while (tam < 4 || tam > 9){
            System.out.println("Ingrese el tamano de la matriz: ");
            tam = leer.nextInt();
        }
        System.out.println("Ingrese el valor minimo: ");
        int min = leer.nextInt();
        
        while (min < 1){
            System.out.println("Ingrese el valor minimo: ");
            min = leer.nextInt();
        }
        System.out.println("Ingrese el valor maximo: ");
        int max = leer.nextInt();
        
        while(max < min){
            System.out.println("Ingrese el valor maximo: ");
            max = leer.nextInt();
        }
        int [] [] m = new int [tam][tam];
        m = genMatriz(min,max,tam);
        System.out.println("Matriz Generada:");
        PrintMatriz(m);
        if (contarPares(m)==0){
            System.out.println("La matriz no contiene numeros pares");
        }
        else{
            System.out.printf("Numeros pares encontrados (%d):%n", contarPares(m));
            PrintArray(extraerPares(m));
        }
        
    }
    
    public static int [] [] genMatriz(int min, int max, int tam){
        int [] [] m = new int [tam] [tam];
        for (int i = 0; i < m.length; i++){
            for (int j = 0; j < m[i].length; j++){
                m[i][j] = min + r.nextInt(max-min+1);
            }
        }
        return m;
    }
    
    public static int sumaZ(int[][] matrix){
        int total = 0;
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[i].length; j++){
                if (i == 0){
                    total += matrix[i][j];
                }
                if (i == matrix.length - 1){
                    total += matrix[i][j];
                }
                if(i+j == matrix.length - 1 && i != 0 && i != matrix.length-1){
                    total += matrix[i][j];
                }
            }
        }
        return total;
    }
    
    public static int sumaDiag(int[][] matrix){
        int total = 0;
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[i].length; j++){
                if (i == j){
                    total += matrix[i][j];
                }
            }
        }
        return total;
    }
    
    public static int OperacionZ(int min, int max, int tam){
        int [] [] mat = new int [tam][tam];
        mat = genMatriz(min, max, tam);
        PrintMatriz(mat);
        System.out.printf("Suma en Z: %d%n", sumaZ(mat));
        System.out.printf("Suma de la diagonal inversa: %d%n", sumaDiag(mat));
        int total = sumaZ(mat)*sumaDiag(mat);
        return total;
    }
    
    public static void PrintMatriz(int[][] matrix){
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j < matrix[i].length; j++){
                System.out.printf("[%2d]", matrix[i][j]);
            }
            System.out.println();
        }
    }
    
    public static int [] CalcFrecuencias(int[][] m, int tama, int num, boolean busco){
        int [] arreglo = new int [tama];
        if (!busco){//Fila
            for (int i = 0; i < tama; i++){
                int cont = 0;
                for (int j = 0; j < tama; j++){
                    if (m[i][j] == num){
                        cont ++;
                    }
                }
                arreglo [i] = cont;
            }
        }
        else{//Columna
            for (int i = 0; i < tama; i++){
                int cont = 0;
                for (int j = 0; j < tama; j++){
                    if (m[j][i] == num){
                        cont ++;
                    }
                }
                arreglo [i] = cont;
            }
        }
        return arreglo;
    }
    
    public static void PrintArray(int[] arr){
        for (int i = 0; i < arr.length; i++){
            System.out.printf("[%2d]",arr[i]);
        }
        System.out.println();
    }
    
    public static int contarPares(int[][] matrix){
        int pares = 0;
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j <matrix.length; j++){
                if (matrix[i][j]%2 == 0){
                    pares ++;
                }
            }
        }
        return pares;
    }
    
    
    public static int [] extraerPares(int[][] matrix){
        int [] a = new int [contarPares(matrix)];
        int pos = 0;
        for (int i = 0; i < matrix.length; i++){
            for (int j = 0; j <matrix.length; j++){
                if (matrix[i][j]%2 == 0){
                    a[pos] = matrix[i][j];
                    pos ++;
                }
            }
        }
        return a;
    }
}
