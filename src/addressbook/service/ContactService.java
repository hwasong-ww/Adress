package addressbook.service;

import addressbook.dto.Contact;

import java.util.ArrayList;

/**
 * 주소록 서비스 클래스(비즈니스 로직계층)
 * 화면 입출력은 하지 않는디
 * 사용자랑 만나는것이 아닌 필요한것을 주고 저장하는 클래스 이다
 * 수정할 때는 ui 는 건들이지 않는다
 */

public class ContactService {
    private ArrayList<Contact> list = new ArrayList<>(); //순서대로 저장하고 찾기-> 저장공간이 된다
    private int nextNo=1;//번호에 대한 중복 없이<유일한 값>

    //새 연락처 등록
    public int addContect(Contact c){
        c.setNo(nextNo++);//번호를 증가시킴
        list.add(c);//전달 받은거 리스트에 추가
        return c.getNo(); //받아서 쓸일이 있으면 return해주면됨


    }//addContect end

    //모든 연락처 출력(리턴)
    public ArrayList<Contact> getAllContacts(){
        return list;
    }

}// ContactService end
/*
//전달 받은 문자열을 포함한 이름 검색
public ArrayList<Contact> serchByName(String keyword){
    //ArraryList를 새로 작성
    //리스트의 모든 객체를 반복
    //한 객체의 이름에 keyword가 포함되면 해당 객체를 새리스트에 추가
    //반복을 모두 종료한 후 검색된 연락처 객체기 포함된 ArraryList 리턴
    ArrayList<Contact> result=new ArrayList<>();
    for (Contact c: list){
        if(c.getName().contains(keyword)){
            result.add(c);
        }
    }
    return result;
}

 */

