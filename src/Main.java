import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int ordem = random.nextInt(1, 6);
        int[][] x = new int[ordem][ordem];
        int aux, k ;

        //gerar e imprimir
        for (int i = 0; i < ordem; i++) {
            for (int j = 0; j < ordem; j++) {
                x[i][j] = random.nextInt(11);
                System.out.print(x[i][j] + "\t");
            }
            System.out.println();
        }
        //troca dos elementos das diagonais
        k = ordem -1;
        for (int i = 0; i < ordem; i++){
            aux = x[i][i];
            x[i][i] = x [i][k];
            x [i][k] = aux;
            k--;
        }

        //impressão da matriz após a troca
        System.out.println();
        for (int i = 0; i < ordem; i++) {
            for (int j = 0; j < ordem; j++) {
                System.out.print(x[i][j] + "\t");
            }
            System.out.println();
        }
    }
}