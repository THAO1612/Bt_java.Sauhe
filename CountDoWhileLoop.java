import java.util.Scanner;

public class CountDoWhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Vui long nhap vi tri Start: ");
        int a = sc.nextInt();
        System.out.print("Vui long nhap vi tri End: ");
        int b = sc.nextInt();

        System.out.println("=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*=*");
        int i = a;
        System.out.println("Day lien tiep nguoi dung nhap vao là: ");

        do {
            System.out.print(i + " ");
            i++;
        } while (i <=  b);

        sc.close();
    }
}
