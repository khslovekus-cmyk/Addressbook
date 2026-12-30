package addressbook.dto;

public abstract class Contact {
        private int no;
        private String type;
        private String name;
        private String phone;

        public Contact(){

        }
//abstract는 클래스나 메소드 앞에 작성가능.
    public Contact(int no, String type, String name, String phone) {
        this.no = no;
        this.type = type;
        this.name = name;
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "contact{" +
                "no=" + no +
                ", type='" + type + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

