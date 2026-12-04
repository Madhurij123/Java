import java.util.*;
public class Student {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Student:");
        int n = sc.nextInt();

        System.out.println("Subject:");
        int m = sc.nextInt();
        int marks[][] = new int[n][m];

        for(int i = 0; i <n ; i++){
            System.out.println("Student:"+(i+1));
            for(int j = 0; j< m;j++){
                System.out.println("Enter marks of subject:"+(j+1)+":");

                marks[i][j] = sc.nextInt();
            }
        }


        for(int i = 0; i<n;i++){
            int total = 0;
            for(int j = 0; j<m;j++){
                total += marks[i][j];
            }
            System.out.println("Avarage:"+(total/(double)m));
        }
        for(int j =0; j< m; j++){
            int max = marks[0][j];

            for(int i = 1; i< n;i++){
                if(marks[i][j]>max){
                    max = marks[i][j];
                }
            }
            System.out.println("Highest marks:"+(j+1)+"="+max);
        }

    }
}
