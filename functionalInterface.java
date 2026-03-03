//using anonymous class

/*interface Bird{
    public void canFly(String val);
    
}
class functionalInterface{
    public static void main(String[] args) {
        Bird obj= new Bird() {
            public void canFly(String val){
                System.out.println("eagle can fly "+ val);
            }
        };
        obj.canFly("vertical");
    }
}*/

// using lambda expression

/*interface Bird{
    public void canFly(String val);
    
}
class functionalInterface{
    public static void main(String[] args) {
        Bird obj=(String val) -> System.out.println("eagle can fly "+ val);
        obj.canFly("vertical");
    } 
}   */    


// using method reference

interface Bird{
    public void canFly(String val);
    
}
class functionalInterface{
    public static void main(String[] args){
        functionalInterface obj_1=new functionalInterface();
        Bird obj=functionalInterface::canNotFly;
        obj.canFly(("vertical"));
    }
    public static void canNotFly(String val){
        System.out.println("can not fly "+ val);
    }
}    