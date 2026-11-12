package addressbook.dto;
/**
 * 회사연락처 DTO
 * - Contact를 상속하고, 회사연락처에만 필요한 항목을 추가한다.
 */
public class CompnayContect extends Contact {
    private String company;
    private String department;
    private String position;

    public  CompnayContect(){

    }
    public CompnayContect(int no,String name, String phone, String company, String department, String position) {
        super(no,"회사", name,phone);
        this.company=company;
        this.department=department;
        this.position=position;
    }
    // 부모의 toString()을 재정의 → 부모 내용 + 자식 고유 내용
    @Override
    public String toString() {
        return super.toString()+" 회사: " + company + ", 부서: " + department + ", 직급: " + position;

    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
