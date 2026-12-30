package addressbook.dto;

public class CompanyContact extends Contact {
    private String company;
    private String department;
    private String position;

    public CompanyContact() {


    }

    public CompanyContact(int no, String name, String phone, String company, String department, String position) {
        super(no, "회사", name, phone);
        this.company = company;
        this.department = department;
        this.position = position;
    }

    @Override
    public String toString() {
        return super.toString() +
                "company='" + company + '\'' +
                ", department='" + department + '\'' +
                ", position='" + position + '\'';
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
