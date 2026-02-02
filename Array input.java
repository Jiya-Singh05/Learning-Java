import java.util.Scanner;
class firstcode {
  public static void main(String[] args)
  {
    Scanner ob = new Scanner (System.in);
    int []a= new int[5];
    System.out.println("Enter 5 numbers:");
    for(int i=0;i<5;i++)
    {
      a[i]=ob.nextInt();
    }
    System.out.println("The numbers are:");
    for(int i=0;i<5;i++)
    {
      System.out.println(a[i]);
    }
  }
}
