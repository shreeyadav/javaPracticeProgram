package org.example.oops;
import java.io.InputStream;
import java.util.*;
import java.util.stream.Stream;

public class DemoClass {

    public static void main(String[] args) {
        String st = "jxsjjcjshjshhshshh";
        String str="";
        int count =1;
        for(int i = 0;i<st.length();i++){

                if (i< st.length()-1 && st.charAt(i) == st.charAt(i + 1)) {
                    count++;
                }
                else{
                    str+=st.charAt(i)+""+count;
                    count = 1;
                }

        }
        System.out.println(str);
    }


}
