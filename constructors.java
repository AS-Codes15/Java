// constructors are method which has no return type
//  constructors name and class name are same 
//  contructors are called when object is created
//  when we don't make contructors java bydeafalt create a constructor
//  these are of 3 types



class Student{
    String name;
    int age;

     public void printInfo(){
        System.out.println(this.name);
        System.out.println(this.age);
     }

   /*  Student(){                                           //non parameterised constructor
        System.out.println("constructor called");
     }   */
     
    /*  Student(String name,int age){                        // parameterised constructors
        this.name=name;
        this.age=age;
     }
      */
    
    Student(Student s2){                              // copy constructor
        this.name=s2.name;
        this.age=s2.age;
    }

    Student(){

    }
}



public class constructors {
    public static void main(String[] args) {
        
      // Student s1= new Student("archana",20);

      Student s1= new Student();
      s1.name="archana";
      s1.age=20; 
      Student s2=new Student(s1);
      s2.printInfo();
 
    }
    
}