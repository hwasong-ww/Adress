package addressbook.ui;

import addressbook.dto.CompnayContect;
import addressbook.dto.Contact;
import addressbook.dto.PersonalContect;
import addressbook.service.ContactService;
import addressbook.service.Test;

import java.util.ArrayList;
import java.util.Scanner;

public class AddressBookMain {
    Scanner scan= new Scanner(System.in); //공유할 수 있음
    ContactService service=new ContactService(); //서비스 이용


    //프로그램 시작점
    public static void main(String[] args) {
        AddressBookMain m = new AddressBookMain();
        m.run();

    }//main
    //메뉴 출력과 선택반복
    public  void run(){

        while (true){
            System.out.println("====[ 주소록 ]===");
            System.out.println("1. 등록");
            System.out.println("2. 전체 보기");
            System.out.println("3. 검색");
            System.out.println("4. 삭제");
            System.out.println("5.테스트 데이터 등록");
            System.out.println("0. 종료");
            System.out.println("선택 >");
            int n=scan.nextInt();
            scan.nextLine();
            System.out.println("==============");


            switch (n){
                case 1:
                    registerContact();break;
                case 2:
                    PrintAll();break;
                case 3:
                    Select();break;
                case 4:
                    Delete();break;
                case 5:
                    Test.addTestContacts(service); break;

                case 0:
                    System.out.println("종료");
                    //return;-메소드 종료  System.exit(0);둘중 하나만 쓸수 있음
                    System.exit(0);//- 프로그램 종료
                default:
                    System.out.println("다시 선택"); break;
            }//switch end
        }//while

    }//run

    //새연락처 등록 case 1
    private void registerContact(){
        // 개인이냐 회사 이냐 연락처 선택
        System.out.println("---[ 연락처 등록 ]---");
        System.out.println("1. 개인연락처");
        System.out.println("2. 회사연락처 ");
        int n=scan.nextInt();
        scan .nextLine();//버퍼 비워줘야함
        //기본연락처 입력
        System.out.println("이름을 입력하시오");
        String name=scan.nextLine();
        System.out.println("phone: ");
        String phone=scan.nextLine();
        Contact contact=null; // 부모 타입 변수로 자식 객체를 참조

        if (n==1){
            System.out.println("[개인연락처 정보 입력]");
            System.out.print("이메일 : ");
            String email = scan.nextLine();
            System.out.print("관계 : ");
           String relation = scan.nextLine();
            contact = new PersonalContect(0,name,email,phone,relation);

        }
        else if (n==2){
            System.out.println("[회사연락처 정보 입력]");
            System.out.print("회사명 : ");
            String company = scan.nextLine();
            System.out.print("부서 : ");
            String department = scan.nextLine();
            System.out.print("직급 : ");
            String position = scan.nextLine();
            contact = new CompnayContect(0,name,phone,company,department,position);


        }
        service.addContect(contact);
        System.out.println("등록되었습니다.");
        System.out.println(contact);
    }//registerContact

    //case2 전체 출력
    public void PrintAll(){
        //System.out.println(service.getAllContacts());//이거는 한줄에 와랄라 나와서 반복문을 써야함->me
        /* 강의 방법
        ArrayList<Contact> list=service.getAllContacts();
        System.out.println(list); //디버깅용
         */
        ArrayList<Contact> list=service.getAllContacts();

        if (service.getAllContacts().size()==0){
            System.out.println("연락처를 등록하세요");
        }

        System.out.println("---전체 연락처 "+"("+service.getAllContacts().size()+")"+"---" );
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

    }//PrintAll end

    public void Delete(){
        System.out.println("삭제할 연락처 번호:  ");
        int n=scan.nextInt();
        boolean check=false;

        ArrayList<Contact> list=service.getAllContacts();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getNo()==n) {
                System.out.println(list.get(i));
                list.remove(i);
                System.out.println("삭제되었습니다.");
                check=true;
                break;
            }
        }

        if (!check){
            System.out.println("해당번호의 연락처가 없습니다. ");
        }//Delete.for end
    }//Delete end

    //charAt사용해보자
    public void Select(){
        System.out.println("검색할 이름 (일부 가능): ");
        String name=scan.nextLine();

        for (Contact contact : service.getAllContacts()) {
            if(contact.getName().contains(name)){
                System.out.println(contact);
            }
        }


//        for (int i = 0; i < name.length(); i++) {
//            char s =name.charAt(i); //검색할 이름을 쪼개기
//            ArrayList<Contact> list=service.getAllContacts();
//            boolean check=false; //찾은것만 출력하게 하고싶으니까
//
//            for (int j = 0; j <list.size() ; j++) {
//                if (list.get(j).getName().contains(name)) {
//                    System.out.println(list.get(j));
//                    check=true;
//                    break;
//                }
//            }//Select.for(2) end
//            if (!check) { //check= false 일때
//                System.out.println("검색한 내용이 없습니다.");
//            }
//
//        }//Select.for(1) end

    }//Select end



}//main
