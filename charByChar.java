import java.io.*;
public class charByChar {
    public static void main(String[] args) throws IOException {
        DataInputStream input=new DataInputStream(System.in);
        FileOutputStream fos1=new FileOutputStream("File1.dat");
        System.out.println("Enter the text(enter . to end)");
        int ch;
        while((ch=(char)input.read())!='.')
        {
            fos1.write(ch);
        }
        FileInputStream fis1= new FileInputStream("File.dat");
        FileOutputStream fos2= new FileOutputStream("File2.dat");
        while((ch=fis1.read())!=-1)
        {
            fos2.write(ch);
        }
        fos2.close();
        fis1.close();
        FileInputStream fis2=new FileInputStream("File2.dat");
        while((ch=fis2.read())!= -1)
        {
            System.out.println((char)ch);
        }
        fis2.close();
        fos1.close();
    }
    
}
