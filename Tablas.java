
class Tablas
{
    public static void main(String[] args) 
    {
        int num;
        num = 1;
        for (int t=1; t<=10; t++){
            for (int i = 1; i<=10; i++){
               System.out.print(num+"x"+i+"="+(i*num)+"\t");
            }
            System.out.println("");
            num = num+1;
        }

    }
}