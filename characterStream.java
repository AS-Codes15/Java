/* 
import java.io.*;
public class characterStream {
    public static void main(String[] args) {
       try {
        FileWriter w= new FileWriter("file.txt");
        String data="Hllo Word";
        w.write(data);
        w.close();
       } 
       catch (Exception e) {
          e.printStackTrace();
       }  
    }
}
*/

import java.io.*;
public class characterStream {
    public static void main(String[] args){
        try {
            FileReader r=new FileReader("file.txt");
            BufferedReader br = new BufferedReader(r);
            String data;
            while((data=br.readLine()) != null){
                System.out.println(data);
            }
            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}