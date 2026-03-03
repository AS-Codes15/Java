public class stringBuilder {
    public static void main(String[] args) {
         StringBuilder sb=new StringBuilder("Archa");
         System.out.println(sb);
         System.out.println(sb.charAt(0));

         //to change character
         sb.setCharAt(4,'u');
         System.out.println(sb);

         //to insert character
         sb.insert(4,'u');
         System.out.println(sb);

         //to delete
         sb.delete(4,5);
         System.out.println(sb);

         StringBuilder sbNew=new StringBuilder("H");
         sbNew.append("e");
         sbNew.append("l");
         sbNew.append("l");
         sbNew.append("o");
         System.out.println(sbNew);
         System.out.println(sbNew.length());

    }
   
    

}
