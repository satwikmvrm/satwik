import java.util.Scanner;
class reverse{
public static void main(String args[]){
Scanner sin=new Scanner(System.in);
System.out.println("enter a number");
int n=sin.nextInt();
int rev=0;
while(n!=0)
{
rev=rev*10+n%10;
n=n/10;
}
System.out.println("reverse is:"+rev);
}} 