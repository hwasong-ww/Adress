import dto.CompnayContect;
import dto.PersonalContect;

import java.util.Scanner;

public class AddressBookMain {
    Scanner scan= new Scanner(System.in); //공유할 수 있음

    public static void main(String[] args) {
        AddressBookMain m = new AddressBookMain();
        m.run();

    }
    //메뉴 출력과 선택반복
    public  void run(){

        while (true){
            System.out.println("====[ 주소록 ]===");
            System.out.println("1. 등록");
            System.out.println("2. 전체 보기");
            System.out.println("3. 검색");
            System.out.println("4. 삭제");
            System.out.println("0. 종료");
            System.out.println("선택 >");

            int n=scan.nextInt();
            switch (n){
                case 1:
                    registerContact();break;
                case 2:
                    System.out.println("2선택");break;
                case 3:
                    System.out.println("3선택");break;
                case 4:
                    System.out.println("4선택");break;
                case 0:
                    System.out.println("종료");
                    //return;-메소드 종료  System.exit(0);둘중 하나만 쓸수 있음
                    System.exit(0);//- 프로그램 종료
                default:
                    System.out.println("다시 선택"); break;
            }//switch end
        }//while

    }//run
    //새연락처 등록
    private void registerContact(){

        scan .nextLine();//버퍼 비워줘야함
        System.out.println("이름을 입력하시오");
        String name=scan.nextLine();
        System.out.println("phone: ");
        String phone=scan.nextLine();
        System.out.println("email: ");
        String email=scan.nextLine();
        System.out.println("relation: ");
        String relation=scan.nextLine();
        //만약 내가 이름 전화번호 이메일만 넣고 싶다면 생성자를 어떻게 할 것인지
        //PersonalContect p1=new PersonalContect(1, name, phone, email, relation);
        PersonalContect p1 =new PersonalContect(name,phone,email,relation);

        System.out.println(p1);

        //이름 전화번호 이메일 관계 입력받아 PersonalContect 객체 생성
        //번호는 1, 타입은 "개인"으로 대입
        //확인 출력

    }//registerContact
}//main
