public class Main {
    public static void main(String[] args) {
        Date d1 = new Date(18, 1, 2006);
        Date d2 = new Date(12, 4, 2004);

        Employee nvmayman = new Employee("Cao", "Qui", d1, d2);
        nvmayman.xuat();
    }
}
