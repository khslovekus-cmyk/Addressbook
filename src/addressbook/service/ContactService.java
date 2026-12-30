package addressbook.service;

import addressbook.dto.Contact;

import java.util.ArrayList;

/**
 * 주소록 서비스 클래스 (비즈니스 로직 계층)
 * 화면 입출력은 하지 않는다.
 */

public class ContactService {
    private ArrayList<Contact> list = new ArrayList<>();
    private int nextNo = 1;

    //새 연락처 등록
    public int addContact(Contact c) {
        c.setNo(nextNo++);
        list.add(c);
        return c.getNo();

    }

    //모든 연락처 리턴하는 것
    public ArrayList<Contact> getAllContact() {
        return list;
    }

    //전달받은 문자열을 포함한 이름 검색
    public ArrayList<Contact> searchByName(String keyword) {
        //ArrayList를 새로 생성
        ArrayList<Contact> search = new ArrayList<>();
        //리스트의 모든 객체를 반복
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().contains(keyword)) {
                search.add(list.get(i));
            }
        }
            return search;

        }
        //한 객체의 이름에 keyword가 포함되면 해당객체를 새 리스트에 추가
        //반복을 모두 종료한 후 검색된 연락처객체가 포함된 ArrayList 리턴


        //전달받은 번호의 연락처 삭제

    //전달받은 번호의 연락처 삭제
    public boolean deleteByNo(int no) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNo() == no) {
                list.remove(i);
                return true;
            }
        }
        return false;
    }




    }
