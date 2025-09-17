import java.util.Random;
import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totallinha, totalcoluna;

        System.out.println("Total de linhas ");
        totallinha = sc.nextInt();

        System.out.println("Total de coluna ");
        totalcoluna = sc.nextInt();

        int[][] m = new int[totallinha][totalcoluna];
        int[][] mt = new int[totalcoluna][totallinha];

        //gerar e imprimir a matriz m
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] =random.nextInt(15);
                mt[j][i] = m[i][j];
                System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println();
        for (int i=0 ; i<m.length; i++){
            for (int j = 0; j<mt[i].length; j++) {
                System.out.print(mt[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
