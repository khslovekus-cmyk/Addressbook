package addressbook.dto;

public class PersonalContact extends Contact {

    private String email;
    private String relation;

    public PersonalContact() {
        super();

    }

    public PersonalContact(int no, String name, String phone, String email, String relation) {
        super(no, "개인", name, phone); //부모 생성자 호출
        this.email = email;
        this.relation = relation;

    }

    @Override
    public String toString() {
        return super.toString() +
                "email='" + email + '\'' +
                ", relation='" + relation + '\'';
        //return super.toString() + ",이메일: " + email + ", 관계: "
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRelation() {
        return relation;
    }

    public void setRelation(String relation) {
        this.relation = relation;
    }
}
