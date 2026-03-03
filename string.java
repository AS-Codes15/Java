public class string {
    public static void main(String[] args) {
        String name1= "Archu";
         String name2= "Archa";

         //to compare strings
         if(name1.compareTo(name2)==0)
         {
            System.out.println("Strings are equal");
         }
         else
         {
            System.out.println("Strings are not equal");
         }
         String sentence="My name is archu";
         String name=sentence.substring(11);
         System.out.println(name);
    }
}
    