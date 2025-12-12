import java.util.*;
class Student {
    private String id, name;
    private int marks;
    public Student(String id,String name,int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    public String getid(){return id;}
    public int getmarks(){return marks;}
    public String getrole(){ return "Undergrad";}
    @Override
    public String toString(){
        return id +"-" + name +"(" + marks + ")" +getmarks();
    }
}
    class GraduateStudent extends Student{
        private String area;
        public GraduateStudent(String id, String name, int marks, String area){
            super(id,name , marks);
            this.area=area;
        }
        public String getRole(){
            return "Grad ("+ area + ")";
        }
    }
    class HonourStudent extends Student{
        private int bonus_marks;
        public HonourStudent(String id, String name, int marks,int bonus_marks ){
            super(id, name, marks);
            this.bonus_marks=bonus_marks;
        }
        public String getnew_marks(){
            return "newmarks= "+ (bonus_marks);
        }
    }
        class Repository<T>{
            private Map<String, T> data =new HashMap<>();
            public void save(String id, T obj){ data.put(id,obj);}
            public T find(String id) {return data.get(id);}
            public void delete(String id) {data.remove(id);}
        }
public class Main2{
    public static Student getTopper(List<Student> students){
    Student top = null;

    for(Student s : students){
        if(top == null || s.getmarks() > top.getmarks()){
            top = s;
        }
    }

    return top;
}

    public static void main(String [] args){
        List<Student> list = new ArrayList<>();
        list.add(new Student("S1", "Ishan", 100));
        list.add(new Student("S2", "Rohit", 99));
        list.add(new Student("S3", "Johnson", 98));

        list.add(new GraduateStudent("G1", "Priyanshu", 50, "CSE"));

        Repository<Student> repo= new Repository<>();
        for(Student s: list) repo.save(s.getid(),s);

        System.out.println("ALL:");
        list.forEach(System.out::println);
        System.out.println("\nTOPPER:");
        Student top = getTopper(list);
        System.out.println(top!=null? top : "no students");
        System.out.println("\nLOOKUP S2: ");
        Student s= repo.find("S2");
        System.out.println(s!=null?s : "not found");

        Iterator<Student> it=list.iterator();

        while(it.hasNext()){
            Student st= it.next();

            if(st.getmarks()<80){
                it.remove();
                repo.delete(st.getid());
            }
        }
        System.out.println("\nAFTER REMOVAL: ");
        list.forEach(System.out:: println);
    }
}
