import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Aleatorio

        Random aleatorio = new Random();
        int d1, d2, d3, sumad1=0, sumad2=0, sumad3=0;

        for (int i=1; i<=20; i++){

            d1 = aleatorio.nextInt((6  - 1)+1)+1;
            System.out.println("Numero dado 1");
            sumad1+=d1;
            System.out.println(+d1);

            d2 = aleatorio.nextInt((6  - 1)+1)+1;
            System.out.println("Numero dado 2");
            sumad2+=d2;
            System.out.println(+d2);

            d3 = aleatorio.nextInt((6  - 1)+1)+1;
            System.out.println("Numero dado 3");
            sumad3+=d3;
            System.out.println(+d3);

        }

        System.out.println("suma de d1 es: " +sumad1);
        System.out.println("suma de d2 es: " +sumad2);
        System.out.println("suma de d3 es: " +sumad3);

        if (sumad1 >= sumad2 && sumad1 >= sumad3) {
            System.out.println("El MEJOR es el dado 1 con " + sumad1);

            if (sumad2 >= sumad3) {
                System.out.println("El del MEDIO es el dado 2 con " + sumad2);
                System.out.println("El PEOR es el dado 3 con " + sumad3);
            } else {
                System.out.println("El del MEDIO es el dado 3 con " + sumad3);
                System.out.println("El PEOR es el dado 2 con " + sumad2);
            }
        } else if (sumad2 >= sumad1 && sumad2 >= sumad3) {
            System.out.println("El MEJOR es el dado 2 con " + sumad2);

            if (sumad1 >= sumad3) {
                System.out.println("El del MEDIO es el dado 1 con " + sumad1);
                System.out.println("El PEOR es el dado 3 con " + sumad3);
            } else {
                System.out.println("El del MEDIO es el dado 3 con " + sumad3);
                System.out.println("El PEOR es el dado 1 con " + sumad1);
            }
        } else {
            System.out.println("El MEJOR es el dado 3 con " + sumad3);

            if (sumad1 >= sumad2) {
                System.out.println("El del MEDIO es el dado 1 con " + sumad1);
                System.out.println("El PEOR es el dado 2 con " + sumad2);
            } else {
                System.out.println("El del MEDIO es el dado 2 con " + sumad2);
                System.out.println("El PEOR es el dado 1 con " + sumad1);
            }
        }
    }
}