import java.util.Scanner;

class Sinh_Vien extends Con_Nguoi {
    String MSSV, Lop;
    int stc_CTDT;
    Double Diem_CTDT;
    int stc_CSDL;
    Double Diem_CSDL;
    int stc_LTHDT;
    Double Diem_LTHDT;

    public Sinh_Vien(String MSSV, String Ho_Ten, String CCCD, String GT, String Lop, int stc_CTDT, Double Diem_CTDT,
            int stc_CSDL, Double Diem_CSDL, int stc_LTHDT, Double Diem_LTHDT) {

        super(Ho_Ten, CCCD, GT);

        this.MSSV = MSSV;
        this.Lop = Lop;
        this.stc_CSDL = stc_CSDL;
        this.stc_CTDT = stc_CTDT;
        this.stc_LTHDT = stc_LTHDT;
        this.Diem_CSDL = Diem_CSDL;
        this.Diem_CTDT = Diem_CTDT;
        this.Diem_LTHDT = Diem_LTHDT;

    }

    Scanner nhap = new Scanner(System.in);

    public void NhapTTSV() {
        // NhapTTCN();

        System.out.print("\nNhap MSSV: ");
        MSSV = nhap.next();
        System.out.print("\nNhap Lop: ");
        Lop = nhap.next();
        System.out.print("\nNhap Diem CTDT: ");
        Diem_CTDT = nhap.nextDouble();
        System.out.print("\nNhap STC_CTDT: ");
        stc_CTDT = nhap.nextInt();
        System.out.print("\nNhap Diem CSDL: ");
        Diem_CSDL = nhap.nextDouble();
        System.out.print("\nNhap STC CSDL: ");
        stc_CSDL = nhap.nextInt();
        System.out.print("\nNhap Diem LTHDT: ");
        Diem_LTHDT = nhap.nextDouble();
        System.out.print("\nNhap STC LTHDT: ");
        stc_LTHDT = nhap.nextInt();

    }

    public double diemtb(double Diem_CTDT, double Diem_CSDL, double Diem_LTHDT) {
        return (Diem_CTDT + Diem_CSDL + Diem_LTHDT) / 3;
    }

    public void XuatTTSV() {
        System.out.print("\n MSSV: " + MSSV);

        XuatTTCN();
        System.out.print("\n Lop: " + Lop);
        System.out.print("\n Diem CTDT: " + Diem_CTDT);
        System.out.print("\n STC CTDT: " + stc_CTDT);
        System.out.print("\n Diem CSDL: " + Diem_CSDL);
        System.out.print("\n STC CSDL: " + stc_CSDL);
        System.out.print("\n Diem LTHDT: " + Diem_LTHDT);
        System.out.print("\n STC LTHDT: " + stc_LTHDT);

    }

    // nhap.close();
}
