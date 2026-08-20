import java.util.*;

public class Desafio {

    static Scanner sc = new Scanner(System.in);

    static char vencedor(char time1, int gols1, char time2, int gols2) {
        if (gols1 > gols2) {
            return time1;
        } else {
            return time2;
        }
    }

    public static void main(String[] args) {

        char[] oitavas = new char[8];
        char[] times = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K','L', 'M', 'N', 'O', 'P'};

        for (int i = 0; i < 8; i++) {

            char time1 = times[i * 2 + 1];
            char time2 = times[i * 2 + 1];

            int gols1 = sc.nextInt();

            int gols2 = sc.nextInt();

            oitavas[i] = vencedor(time1, gols1, time2, gols2);
        }

        char[] quartas = new char[4];

        for (int i = 0; i < 4; i++) {

            char time1 = oitavas[i * 2];
            char time2 = oitavas[i * 2 + 1];

            System.out.println("\nquartas:");

            int gols1 = sc.nextInt();

            int gols2 = sc.nextInt();

            quartas[i] = vencedor(time1, gols1, time2, gols2);
        }

        char[] semi = new char[2];

        for (int i = 0; i < 2; i++) {

            char time1 = quartas[i * 2];
            char time2 = quartas[i * 2 + 1];

            System.out.println("\nsemifinal:");

            int gols1 = sc.nextInt();

            int gols2 = sc.nextInt();

            semi[i] = vencedor(time1, gols1, time2, gols2);
        }

        System.out.println("\nFINAL");

        int gols1 = sc.nextInt();

        int gols2 = sc.nextInt();

        char campeao = vencedor(semi[0], gols1, semi[1], gols2);

        System.out.println("\nCAMPEÃO: " + campeao);

        sc.close();
    }
}
