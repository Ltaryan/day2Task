import java.util.Scanner;

public class StringAnalyzer {
    public static void main(String[] args) {
        String s1="aryan";
        String s2="aryan";
        String s3="aman";
        StringBuilder st=new StringBuilder();
        st.append("sherya");
        System.out.println(st.reverse());

        System.out.println(s1.substring(2));
        System.out.println(s1.compareTo(s2));
        System.out.println(s1.equals(s2));
        System.out.println(s1.charAt(2));
        System.out.println(s1.indexOf('y'));

    }

}
