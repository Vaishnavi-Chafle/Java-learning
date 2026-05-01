class Student{
    String name;
    int age;
    
    public void display(){
        System.out.println("The name of the student is :" + name);
        System.out.println("The age of the sudent is :" + age);
    }
}
class withoutConstructor{
    public static void main(String[] args){

        Student s1 = new Student();
        s1.name = "Vaishnavi";
        s1.age = 21;
        s1.display();

    }

}