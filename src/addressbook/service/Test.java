package addressbook.service;

import addressbook.dto.CompnayContect;
import addressbook.dto.Contact;
import addressbook.dto.PersonalContect;
import addressbook.service.ContactService;

public class Test {

    public static void addTestContacts(ContactService service) {
        service.addContect(new PersonalContect(
                0, "김민수", "010-1234-5678", "minsu@mail.com", "친구"));

        service.addContect(new CompnayContect(
                0, "이영희", "02-111-2222", "한빛소프트", "개발팀", "대리"));

        service.addContect(new PersonalContect(
                0, "박지성", "010-2345-6789", "jspark@mail.com", "가족"));

        service.addContect(new CompnayContect(
                0, "김철수", "02-333-4444", "데이터랩", "영업팀", "과장"));

        service.addContect(new PersonalContect(
                0, "최수진", "010-3456-7890", "sujin@mail.com", "동창"));

        service.addContect(new CompnayContect(
                0, "정우성", "051-555-6666", "부산정보", "기획팀", "부장"));

        service.addContect(new PersonalContect(
                0, "이민호", "010-4567-8901", "minho@mail.com", "친구"));

        service.addContect(new CompnayContect(
                0, "한지민", "031-777-8888", "미래전자", "인사팀", "사원"));

        service.addContect(new PersonalContect(
                0, "김영수", "010-5678-9012", "youngsu@mail.com", "동료"));

        service.addContect(new CompnayContect(
                0, "윤서연", "02-999-0000", "디지털솔루션", "디자인팀", "대리"));

        System.out.println("테스트 연락처 10개가 등록되었습니다.");
        System.out.println("--- 전체 연락처 ("
                + service.getAllContacts().size() + "건) ---");

        for (Contact contact : service.getAllContacts()) {
            System.out.println(contact);
        }
    }//addTestContacts end


}//Test end