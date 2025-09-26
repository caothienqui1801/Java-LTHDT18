import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Con_Nguoi cn = new Con_Nguoi();

        cn.NhapTTCN(sc);
        cn.XuatTTCN();
        Sinh_Vien Sv = new Sinh_Vien(null, null, null, null, null, 0, null, 0, null, 0, null);
        Sv.NhapTTSV();
        Sv.XuatTTSV();

        sc.close();
    }
}

class Con_Nguoi {
    private String HoTen, CCCD, GT;

    public Con_Nguoi() {
    }

    public Con_Nguoi(String HoTen, String CCCD, String GT) {
        this.HoTen = HoTen;
        this.CCCD = CCCD;
        this.GT = GT;
    }

    public void NhapTTCN(Scanner nhap) {
        System.out.print("Nhap CCCD: ");
        CCCD = nhap.nextLine();

        System.out.print("Nhap Ho Ten: ");
        HoTen = nhap.nextLine();

        System.out.print("Nhap Gioi Tinh: ");
        GT = nhap.nextLine();
    }

    public void XuatTTCN() {
        System.out.println("\n=== Thong Tin Ca Nhan ===");
        System.out.println("CCCD: " + CCCD);
        System.out.println("Ho Ten: " + HoTen);
        System.out.println("Gioi Tinh: " + GT);
    }
}
