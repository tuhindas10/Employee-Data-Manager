import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

class Employee {
    private String name;
    private int Salary;
    private String designation;

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int Salary) {
        this.Salary = Salary;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String toString() {
        String st = "{ " + name + " : " + Salary + " : " + designation + " }";
        return st;
    }
}


public class store_employee_data {

    static int readInt(Scanner sc, String prompt) {
        while(true) {
            System.out.print(prompt);
            try{
                return Integer.parseInt(sc.nextLine().trim());
            }catch(NumberFormatException e) {
                System.out.println("Enter valid number");
            }
        }
    }

    static String readString(Scanner sc, String prompt) {
        while(true) {
            System.out.print(prompt);
            try{
                return sc.nextLine();
            }catch(NoSuchElementException e) {
                System.out.println("Enter valid input !");
            }
        }
    }


    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        HashMap<Integer, Employee> mpp = new HashMap<>();
        System.out.println("1. Insert new employee");
        System.out.println("2. Delete employee");
        System.out.println("3. Show all data");
        System.out.println("4. retrieve data of an employee");
        System.out.println("5. Exit");

        while (true) {
            int choice;
            choice = readInt(sc, "Enter choice : ");

            if (choice == 1) {
                int ID = readInt(sc, "Enter ID : ");
                
                if (mpp.containsKey(ID)) {
                    System.out.println("ID already exists");
                } else {
                    Employee emp = new Employee();
                    String name = readString(sc, "Enter name : ");
                    int salary = readInt(sc, "Enter salary : ");
                    String designation = readString(sc, "Enter designation : ");

                    emp.setName(name);
                    emp.setSalary(salary);
                    emp.setDesignation(designation);

                    mpp.put(ID, emp);
                }

            } else if (choice == 2) {
                int ID = readInt(sc, "Enter ID : ");

                if (mpp.containsKey(ID)) {
                    mpp.remove(ID);
                    System.out.println("Employee data deleted !");
                } else {
                    System.out.println("Employee not found !");
                }
            } else if (choice == 3) {
                for(Map.Entry<Integer, Employee> e : mpp.entrySet()) {
                    System.out.println(e.getKey() + " : " + e.getValue());
                }
            } else if(choice == 4){
                int ID = readInt(sc, "Enter ID : ");
                if(mpp.containsKey(ID)) {
                    System.out.println(mpp.get(ID));
                }else {
                    System.out.println("ID not found");
                }
            } else if(choice == 5){
                break;
            }else {
                System.out.println("Invalid Input !");
            }
        }

        sc.close();

    }
}
