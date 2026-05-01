class Student{
    String name;
    int age;
    String surname;
    String degree;

    Student(String name, int age, String surname, String Degree){
        this.name = name;
        this.age = age;
        this.surname = surname;
        this.degree = Degree;
    }

    public void printData(){
        System.out.println("The name of the student is :" + name + " "+ surname + ".");
        System.out.println("The age of the candidate is : " + age + ".");
        System.out.println("she has completed the degree in :" + " " + degree + ".");

    }

}
public class classaAndObject {
    public static void main(String[] args){
        Student s1 = new Student("Vaishnavi",21,"Chafle","B.Tech");
        s1.printData();

    }
    
}
