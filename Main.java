import java.util.Scanner;

class Employee
{
    private int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void getData()
    {
        System.out.println("-----------------------");
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
        System.out.println("-----------------------\n");
        
    }


}


class Main {
    public static void main(String[] args) 
    {

        int MAX_LIMIT = 100;

        Employee[] e = new Employee[MAX_LIMIT];

        int index = -1;

        
        while (true) 
        {
            System.out.println("1 for Add Employee\n2 for Display Employee\n3 for Exit\n");
            Scanner sc = new Scanner(System.in);
            int choice = sc.nextInt();
            if (choice == 1)
            {
                System.out.println("Enter Id: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter Name: ");
                String name = sc.nextLine();

                System.out.println("Enter Salary: ");

                double salary = sc.nextDouble();
                e[++index] = new Employee(id, name, salary);

            }
            else if (choice == 2)
            {

                for (int i = 0; i <= index; i++) 
                {
                    e[i].getData();
                }

            }
            else if (choice == 3)
            {
                System.out.println("Thanks For Using\n");
                break;
            }
            else
            {
                System.out.println("Invalid Choice\n");
            }
        }


    }
}
