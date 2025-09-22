import java.util.Scanner;

public class MenuDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String tiep;
        
        do {
            System.out.println("==========Menu==========");
            System.out.println("Chon 1 de them ten");
            System.out.println("Chon 2 de xoa ten");
            System.out.println("Chon 3 de sua ten");
            System.out.println("=========SELECT=========");
            int a = sc.nextInt();
            sc.nextLine();

            switch (a) {
                case 1:
                    System.out.println("Da them ten thanh cong");
                    System.out.println("================================");

                    break;                
                case 2:
                    System.out.println("Da xoa ten thanh cong");
                    System.out.println("================================");
                    break;
                case 3:
                    System.out.println("Da sua thanh cong");
                    System.out.println("================================");
                    break;                            
                default:
                    System.out.println("Lua chon khong hop le! Vui long nhap lai");
            }

            System.out.print("Ban co muon tiep tuc khong (yes/no): ");
            tiep = sc.nextLine();
            
        } while (tiep.equalsIgnoreCase("yes"));
            System.out.println("Chuong trinh da tam dung");

            sc.close();
    }
    
}
