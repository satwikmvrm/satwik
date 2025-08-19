import java.util.Scanner;
class sumofdigits{
public static void main(String args[]){
Scanner sin=new Scanner(System.in);
System.out.println("enter a number");
int n=sin.nextInt();
int sum=0;
while(n>0)
{
int dn=n%10;
sum+=dn;
n=n/10;
}
System.out.println("sumofdigits is:"+sum);
}} 