package oops;
class MyThread extends Thread
{
 public void run( )
 {
 int i=1;
 while(i<5)
 {
 System.out.println(i+"Hello");
 i++;
 }
 }
}


class Test
{
 public static void main(String[] args) {
    
 
 
 MyThread t=new MyThread();
 t.start();
 int i=1;
 while(i<10)
 {
 System.out.println( i + "world" );

 i=i+1;

 }}}

