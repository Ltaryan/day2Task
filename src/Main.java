import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee obj=new Employee();
        obj= obj.readEmployeeDetails();
        obj.showDetails();
        System.out.println("Bonus: "+obj.calculateBonus(1000));
        System.out.println("RatedBonus: "+obj.calculateBonus(1000,3));

    }
}