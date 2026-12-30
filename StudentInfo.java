class Student{
    String name;
    long idNumber;
    float cgpa;

    Student(String name){
        this.name = name;
    }

    public void setIdNumber(long id){
        idNumber = id;
    }
    public long getIdNumber(){
        return idNumber;
    }

    public void setCgpa(float cgpa){
        this.cgpa = cgpa;
    }
    public float getCgpa(){
        return cgpa;
    }

}

public class StudentInfo {
    public static void main(String[] args) {
        Student s1 = new Student("Pooja");
        s1.setIdNumber(157);
        s1.setCgpa(7.9F);
        long id = s1.getIdNumber();
        float cgpa = s1.getCgpa();
        System.out.println("Name: " + s1.name + " Id: " + id + " CGPA: " + cgpa);
    }
}
