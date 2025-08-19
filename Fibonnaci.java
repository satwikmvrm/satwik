import java.util.Scanner;
class Fibonnaci{
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        int a=-1,b=1,i,c,n;
        n=in.nextInt();
        for(int i=1;i<=n;i++){
            c=a+b;
            System.out.print(c+"");
            a=b;
            b=c;
        }
    }
}