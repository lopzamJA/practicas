import java.util.Scanner;

class SumaXNum
{
    public static void main(String[] args) 
    {
        Scanner entrada;
        entrada = new Scanner(System.in);
        int x, n, r;
        n = 0;
        r = 0;

        System.out.println("Dime cuantos primeros numeros sumo");
        x = entrada.nextInt();

        for (int i=1; i<=x; i++){
            n = n+1;
            r=n+r;
        }
        System.out.println("El resultado es: "+r);

        entrada.close();
    }
}