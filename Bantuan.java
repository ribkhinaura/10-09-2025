import java.util.Scanner;

public class Bantuan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input gaji(Rp): ");
        int gaji = input.nextInt();
        System.out.print("Input jarak(km): ");
        int jarak = input.nextInt();
        
        System.out.println("Gaji: " + gaji);
        System.out.println("Jarak: " + jarak);


        if (gaji < 2000000 && jarak > 10) {
            System.out.println("Mendapat Bantuan");
        }else {
            System.out.println("Tidak Mendapat Bantuan");
        }
        input.close();
    }
}
