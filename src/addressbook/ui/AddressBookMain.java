package addressbook.ui;

import addressbook.dto.CompanyContact;
import addressbook.dto.PersonalContact;
import addressbook.dto.Contact;

public class AddressBookMain extends Contact {

    public static void main(String[] args) {
        //테스트
        PersonalContact pc1 = new PersonalContact();
        PersonalContact pc = new PersonalContact(1, "김영희", "010-1111-1111", "aaa@aaa.com", "친구");
        CompanyContact cc = new CompanyContact(2, "이철수", "02-123-2345",
                "ABC", "개발팀", "과장");
        System.out.println(pc);
        System.out.println(cc);
    }




    }
