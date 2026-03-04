package Looping;
import java.util.*;
public class ForLoop{
 public static void main(String args[]) {
Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
for(int i=num;i>=1;i--) {
System.out.println(i);
}
System.out.println("------------------------");
for(int i=0;i<=num;i=i+2) {
System.out.println(i);
}
System.out.println("------------------------");
for(int i=1;i<10;i++) {
if(num%i==0) {
System.out.println(i);
}
}
System.out.println("------------------------");
for(int i=1;i<=num;i=i+2) {
System.out.println(i);
}
System.out.println("------------------------");
int c=0;
for(int i=1;i<10;i++) {
if(num%i==0) {
System.out.println(i);
c=c+1;
}
}
System.out.println("------------------------");
System.out.println(c);
 }
}
