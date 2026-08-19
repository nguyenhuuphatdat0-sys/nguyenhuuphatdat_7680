package nguyenhuuphatdat_7680.BTVN;

import java.util.Scanner;

public class BT3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.print("Nhap diem tong ket: ");
        double n= scanner.nextDouble();
        
        if (n>=5.0){
            System.out.println("Dat");
        }
        else{
            System.out.println("Khong dat");
        }
    }
    
}
