import java.util.Scanner;
public class EmployeeSalary
{
    public static void employeeSalary(float arr[])
    {
        for(int i=0;i<arr.length-1;i++)
        {
            for(j=0;j<arr.length-1;j++)
            {
                if(arr[j]>arr[j+1])
                {
                    float temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void main(String s[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("=== you have to enter atleast 5 employee salaries!===");
        System.out.println("Enter the number of employee:");
        int size=sc.nextInt();
        float arr[]=new float[size];
        System.out.println("Enter the salaries of employee:");
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextFloat();
        }
        System.out.println("employee salaries before sort:");
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]+"\t");
        }
        System.out.println("\n");
        
        employeeSalary(arr);
        System.out.println("employee salaries after sort:");
        for(int i=0;i<arr.length;i++)
        {
            System.out.println(arr[i]+"\t");
        }
        System.out.println("\n");
    }
    System.out.println("Top 5 Salaries:");
    for(int i=arr.length-1;i>=arr.length-5;i--)
    {
        System.out.print(arr[i]+"  ");
    }
    System.out.println();
    sc.close();
}