import java.util.Scanner;
class Print {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number: ");
        int n = sc.nextInt();
        System.out.print("Enter a Character: ");
        char ch = sc.next().charAt(0);
        sc.nextLine(); 
        System.out.print("Enter a String: ");
        String s = sc.nextLine();
        System.out.println(n);
        System.out.println(ch);
        System.out.println(s);
    }
}