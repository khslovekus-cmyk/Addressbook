package addressbook.ui;

import addressbook.dto.CompanyContact;
import addressbook.dto.Contact;
import addressbook.dto.PersonalContact;
import addressbook.service.ContactService;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Scanner;

public class AddressBookMain2 {
    Scanner sc = new Scanner(System.in);
    ContactService service = new ContactService();

    public static void main(String[] args) {
        AddressBookMain2 m = new AddressBookMain2();
        m.run();   //호출

    }

    public void run() {
        while (true) {

            System.out.println("=====[주소록]=====");
            System.out.println("1. 등록");
            System.out.println("2. 전체 보기");
            System.out.println("3. 검색");
            System.out.println("4. 삭제");
            System.out.println("0. 종료");
            System.out.println("선택>");

            int n = sc.nextInt();

            switch (n) {
                case 1:
                    registerContact();
                    break;
                case 2:
                    //System.out.println("2번 선택");
                    printAll();
                    break;
                case 3:
                    searchContact();
                    break;
                case 4:
                    deleteContact();
                    break;
                case 0:
                    System.out.println("프로그램을 종료합니다."); //return;  //메소드 종료
                    System.exit(0); //프로그램 전체가 끝남. 괄호 안에 0은 정상적으로 끝난다는 의미.
                default:
                    System.out.println("다시 선택하세요.");
                    break;
            }//switch


        }//while
    }//run

    //새 연락처 등록
    private void registerContact() {
        //이름, 전화번호, 이메일, 관계 입력받아 PersonalContact 객체 생성
        //번호는 1, 타입은 "개인"으로 그냥 대입
        //확인 출력
        String name, phone, email, relation, company, department, position;
        String type;
        int n;

        //개인/ 회사 연락처 선택
        //1,2번의 선택에 따라 칠요정보 입력받아 객체 생성

        System.out.println();
        System.out.println("---연락처 등록 ---");
        System.out.println("1. 개인연락처");
        System.out.println("2. 회사연락처");
        System.out.println("선택 > ");

        n = sc.nextInt();
        type = n == 1 ? "개인" : "회사";

        sc.nextLine();
        System.out.println("이름 : ");
        name = sc.nextLine();
        System.out.println("전화번호 : ");
        phone = sc.nextLine();

        Contact contact = null;

        if (n == 1) {
            System.out.println("[개인연락처 정보 입력]");
            System.out.println("이메일 : ");
            email = sc.nextLine();
            System.out.println("관계 : ");
            relation = sc.nextLine();
            contact = new PersonalContact(0, name, phone, email, relation);
        } else {
            System.out.println("[회사연락처 정보 입력]");
            System.out.println("회사명 : ");
            company = sc.nextLine();
            System.out.println("부서 : ");
            department = sc.nextLine();
            System.out.println("직급 : ");
            position = sc.nextLine();
            contact = new CompanyContact(0, name, phone, company, department, position
            );



        }// if

        service.addContact(contact);
        System.out.println("등록되었습니다.");
        //System.out.println(contact);

        }//registerContact
    //모든 연락처 출력
    private void printAll () {
        //서비스 객체를 통해 모든연락처 리턴받음
        //화면에 출력

        ArrayList<Contact> list = service.getAllContact();
        //System.out.println(list);
        for( int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i).toString());
        }


    }//printAll
    //이름검색(포함검색)
    private void searchContact() {
        System.out.println();
        System.out.println("검색할 이름(일부 가능) : ");
        sc.nextLine();
        String keyword = sc.nextLine();

        ArrayList<Contact> result = service.searchByName(keyword);
        if (result.isEmpty()) {
            System.out.println("검색 결과가 없습니다.");
            return;
        }
        for (Contact c : result) {
            System.out.println(c);
        }
    }

    private void deleteContact() {
        System.out.println("삭제할 번호 : ");
        int no = sc.nextInt();
        if (service.deleteByNo(no)) {
            System.out.println("삭제되었습니다.");
        } else {
            System.out.println("해당 번호의 연락처가 없습니다.");
        }
    }

}//class