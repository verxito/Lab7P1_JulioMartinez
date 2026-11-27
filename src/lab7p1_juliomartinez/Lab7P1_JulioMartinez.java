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
                    break; 
                }
                
                case 3:{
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
        System.out.println("2. ");
        System.out.println("3. ");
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
        
        while (min < 0){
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
    
    public static int [] [] genMatriz(int min, int max, int tam){
        int [] [] m = new int [tam] [tam];
        for (int i = 0; i < m.length; i++){
            for (int j = 0; j < m[i].length; j++){
                m[i][j] = min + r.nextInt(max);
            }
        }
        return m;
    }
    
    public static int sumaZ(int [][] matrix){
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
    
    
    
}
