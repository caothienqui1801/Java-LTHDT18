public class Employee {
    public String lastname;
    public String firstname;
    public Date birthDate;
    public Date hireDate;

    public Employee(String lastname, String firstname, Date birthDate, Date hirDate) {
        this.lastname = lastname;
        this.firstname = firstname;
        this.birthDate = birthDate;
        this.hireDate = hirDate;
    }

    public String getLastName() {
        return lastname;
    }

    public void setLastName(String lastname) {
        this.lastname = lastname;
    }

    public String getFirstName() {
        return firstname;
    }

    public void setFirstName(String firstname) {
        this.firstname = firstname;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public Date getHireDate() {
        return hireDate;
    }

    public void setHireDate(Date hireDate) {
        this.hireDate = hireDate;
    }

    public void xuat() {
        System.out.println("Ho: " + lastname + "\nTen: " + firstname);
        System.out.print("Ngay sinh: ");
        birthDate.xuat();
        System.out.print("\nNgay bat dau: ");
        hireDate.xuat();
    }
}
