package addressbook.dto;
/*
 * 연락처 베이스(부모) 클래스
 * - 개인연락처, 회사연락처가 공통으로 가지는 항목을 정의한다.
 * - 구분(type)은 번호로 표현한다. (1: 개인, 2: 회사)
 */

public abstract class Contact {
    private int no;
    private String type;
    private String name;
    private String phone;

    public Contact(){

    };
    public Contact(int no, String type, String name, String phone) {
        this.no = no;
        this.type = type;
        this.name = name;
        this.phone = phone;

    }
    @Override
    public String toString() {
        return "[" + no + "] (" + type + ") 이름: " + name + ", 전화: " + phone;
    }

    public int getNo() {
        return no;
    }

    public void setNo(int no) {
        this.no = no;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
