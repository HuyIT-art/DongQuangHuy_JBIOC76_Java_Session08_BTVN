package Session8;
import java.util.ArrayList;
public class Kha1 {
    public class Student{
        private int id;
        public String name;
        public int age;

        public Student(int id,String name, int age){
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public void printInfo() {
            System.out.println("ID:" + id+", Name:"+name+", Age:"+age);
        }
    }
    public static void main(String[] args){
        Kha1 k = new Kha1();
        ArrayList<Student> list = new ArrayList<>();
        Student s = k.new Student(9, "Huy",20);
        list.add(s);
        s.printInfo();
    }
}

