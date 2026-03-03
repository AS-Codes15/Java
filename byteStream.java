/*
import java.io.*;
public class byteStream {
    public static void main(String[] args) {
        try {
            FileOutputStream f= new FileOutputStream("output.txt");
            String data= "hello word";
            byte[] bytes=data.getBytes();
            f.write(bytes);
            f.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
*/

import java.io.*;
public class byteStream{
    public static void main(String[] args) {
        try {
            FileInputStream f=new FileInputStream("output.txt");
            int data;
            while((data=f.read()) != -1)
            {
               System.out.println((char)data);
            }
            f.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}