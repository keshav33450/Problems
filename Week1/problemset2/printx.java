import java.util.Scanner;
class PrintX {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the X value:");
        int x=sc.nextInt();
        System.out.println("Enter the y value:");
        int y=sc.nextInt();

        System.out.println("-----------------------");

        for(int i=0;i<y;i++)
        {
            System.out.println(x);
        }
        sc.close();
    }
}