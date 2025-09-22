import java.util.Arrays;
import java.util.Scanner;

public class ArrayCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Vui long nhap size mang");
        int a = sc.nextInt();

        int[] arr = new int[a];
        for(int i = 1; i < arr.length; i++){
            System.out.println("Mang arr [" + (i-1) + "]");
            arr[i]= sc.nextInt();
        }
        System.out.print("Day lien tiep mang la: " + Arrays.toString(arr));

        System.out.println(" ");
        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum = sum + i;
        }
        System.out.println("Cac vaule trong mang co tong la: " + sum);
        sc.close();
    }
}
