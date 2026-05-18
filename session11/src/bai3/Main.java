package bai3;

public class Main {
    public static void main(String[] args) {

        Employee[] employees = new Employee[] {
                new FullTimeEmployee(1, "An", 1000),
                new PartTimeEmployee(2, "Bình", 80, 5),
                new FullTimeEmployee(3, "Chi", 1500),
                new PartTimeEmployee(4, "Dũng", 50, 6)
        };

        for (Employee e : employees) {

            e.showInfo();

            double salary = e.calculateSalary();
            System.out.println("Lương: " + salary);

            if (e instanceof BonusEligible) {
                BonusEligible bonusEmp = (BonusEligible) e;
                System.out.println("Thưởng: " + bonusEmp.calculateBonus());
            } else {
                System.out.println("Không có thưởng");
            }

            System.out.println("----------------------");
        }
    }
}
