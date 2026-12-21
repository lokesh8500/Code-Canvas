package decisionMaking;

public class BonusSalary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double salary = 40000.00;
		int bonus = 2;
		double bonus_salary = salary/100 * 50;
		double total = bonus_salary + salary;
		System.out.println("Bonus = "+bonus_salary);
		System.out.println("total Salary = "+total);
	}

}