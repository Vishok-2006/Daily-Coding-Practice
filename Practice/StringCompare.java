import java.util.*;
public class StringCompare {
    public static void main(String[] args){
          Scanner sc=new Scanner(System.in);
          String s1 =sc.nextLine();
          String s2=sc.nextLine();
          char[] c1=s1.toCharArray();
          char[] c2=s2.toCharArray();
          int n=s1.length();
          int m=s2.length();
          String res=new String();
          for(int i=0;i<m;i++){
            boolean t=true;
            for(int j=0;j<n;j++){
              if(c1[j]==c2[i]){
                  t=false;
                  
              }
              if(t) {
                 res+=c1[j];
                 t=true;
              }
            }
          }
          System.out.println(res);
          sc.close();
    }
}