import java.util.Scanner;

class TablaMultiplicar
{
    public static void main(String[] args) 
    {
        Scanner entrada;
        entrada = new Scanner(System.in);
        int n,x;
        x = 0;

        System.out.println("Dime un numero");
        n = entrada.nextInt();

        while (x<11){
            System.out.println(n+"*"+x+"="+(n*x));
            x++;
        }
        entrada.close();
    }
}
