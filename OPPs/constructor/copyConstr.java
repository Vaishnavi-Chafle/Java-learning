class Student{

    String name;
    int age;

    Student(String name, int age){
        this.name = name;
        this.age = age;
    }

    Student(Student s){
        this.name = s.name;
        this.age = s.age;
    }

    public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
    }
}

public class copyConstr {

    public static void main(String[] args){

        Student s1 = new Student("Vaishnavi", 21);
        Student s2 = new Student(s1);
        s2.printInfo();

    }
    
}
