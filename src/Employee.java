import java.util.Scanner;

public class Employee {
    private int id;
    private String name;
    private String department;

    public  Employee(){}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
    Scanner sc= new Scanner(System.in);
    public void showDetails(){
        System.out.println("Employee Info:");
        System.out.println("Name: "+name+"| id: "+id+"| Department: "+department);
    }
    public int calculateBonus(int base){
        return base * 2;
    }
    public int calculateBonus(int base, int rating){
        int multiplier;
        if(rating>=5){
            multiplier=10;
        } else if (rating>=3) {
            multiplier=12;
        }
        else {
            multiplier=10;
        }
        return base*multiplier;
    }

    public static boolean validateID(String id) {
        if( id == null || id.length()!=5) return false;
        for (char c : id.toCharArray() ) {
            if(!Character.isDigit(c))return false;
        }
        return true;
    }
    public Employee readEmployeeDetails(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();
        boolean validID = false;
        String idStr;
        int id =0;

        do {
            System.out.print("Enter Employee ID: ");
            idStr = scanner.nextLine();
            validID = validateID(idStr);
            if (!validID)
                System.out.println("Invalid ID! Must be numeric and length 5.");
            else
                id = Integer.parseInt(idStr);
        } while (!validID);
        System.out.print("Enter Department Name: ");
        String department = scanner.nextLine();
        return new Employee(id,name,department);
    }


}
