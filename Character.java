import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Character {
    public static void main(String[] args) throws IOException{
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter File name:");
      String name = sc.nextLine();

      BufferedReader br = new BufferedReader(new FileReader(name));

      int character = 0;
      int words = 0;
      int lines = 0;

      String line ;

      while((line = br.readLine()) != null){
        lines++;

        character += line.length();

        String trimed = line.trim();

        if(!trimed.isEmpty()){
            words += trimed.split("/\s+").length;
        }

      }
      br.close();

      System.out.println("Character:"+character);
      System.out.println("Words:"+words);
      System.out.println("Lines:"+lines);
    }
}
