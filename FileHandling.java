import java.io.*;
import java.util.*;
public class FileHandling {
    public static void main(String[] args) throws IOException{

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a file:");
        String name = sc.next();

        FileWriter fw = new FileWriter(name);
        fw.write("Hello java Programmming");
        fw.close();

        System.out.println("Completed...!!");


        FileReader fr = new FileReader(name);
        int ch;
        System.out.println("File Conetent:");
        while((ch = fr.read()) != -1){
            System.out.print((char)ch);

        }
        fr.close();

    }


    
}
