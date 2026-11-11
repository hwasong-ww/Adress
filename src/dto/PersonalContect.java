package dto;
/*
-개인 연락처 dto
-COntect를 상속하고 ,개인 연락처에만 필요항목을 추가
 */
public class PersonalContect  extends Contact{
    private String email;
    private String Relation; // 관계(가족,친구 등)


    public PersonalContect() {


    }

    public PersonalContect(int no, String name, String phone, String email, String relation) {
        super(no,"개인",name,phone);//부모 생성자 호출
        this.email= email;
        this.Relation = relation;

    }
    //만약에,,,,
    public PersonalContect(String name, String phone, String email, String relation) {

    }


    //부모의 toString()을 재정의-> 부모내용+자식 고유 내용
    @Override
    public String toString() {
        return super.toString() +",이메일: "+email+",관계: "+ Relation;

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRelation() {
        return Relation;
    }

    public void setRelation(String relation) {
        Relation = relation;
    }
}
