import java.util.*;
public class triangle{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a+b+c==180){
            System.out.println("triangle can be formed");
        }
        else{
             System.out.println("triangle cannot be formed");
        }
    }
}