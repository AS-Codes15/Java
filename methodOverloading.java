// compile time polymorphism 

class Animal {
    String name;
    String color;
     
    public void printName(String name){
        System.out.println(name);
    }

    public void printColor(String color){
        System.out.println(color);
    }

    public void printInfo(String name,String color){
        System.out.println(name+" "+color);
    }
}


public class methodOverloading {
    public static void main(String[] args) {
        Animal ob=new Animal();
        ob.name="Dog";
        ob.color="black";
        ob.printName(ob.name);  
        ob.printColor(ob.color);  
        ob.printInfo(ob.name,ob.color);
    }
}
