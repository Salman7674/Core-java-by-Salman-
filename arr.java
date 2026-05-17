import java.util.ArrayList;
import java .util.Scanner;
class Test
{
    public static void main(String[] args){
        ArrayList<Integer>arr=new ArrayList<Integer>();
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=0; i<n; i++){
            int val=sc.nextInt();
            arr.add(val);
        }

        for(int i=0; i<n; i++){
            System.out.println(arr.get(i));
        }
        sc.close();
    }
}