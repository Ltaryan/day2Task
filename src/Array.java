import org.w3c.dom.ls.LSOutput;

import java.sql.SQLOutput;
import java.util.Arrays;

public class Array {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5};
        int sum=0;
        for (int i = 0; i < a.length; i++) {
            System.out.print("Scores: "+a[i]);
            System.out.print(" ");
        }
        for (int i = 0; i <a.length; i++) {
            sum+=a[i];
        }
        System.out.println("sum: "+sum);
        Arrays.sort(a);
        int n=a.length;
        int avg=sum/n;
        System.out.println("Average: "+avg);
        System.out.println("First: "+a[0]+" Last: "+a[4]);

        for (int i = 1; i <=3; i++) {
            for (int j = 1; j <=3 ; j++) {
                int multi=i*j;
                System.out.print(multi+" ");
            }
            System.out.println();

        }

    }
    public static void sumFromArgs(String[] args) {
        if(args.length < 3){
            System.out.println("Please provide 3 integer arguments.");
            return;
        }
        int sum = 0;
        for(int i=0; i<3; i++){
            sum += Integer.parseInt(args[i]);
        }
        System.out.println("Sum from args: " + sum);
    }
}
