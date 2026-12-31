import java.util.Scanner;
class SalaryInformationSystem{
	public static void main(String args[]){

		Scanner input = new Scanner(System.in);
		
		System.out.println("+"+"-".repeat(66)+"+");
        	System.out.printf("|%-66s|%n",    "SALARY INFORMATION SYSTEM"     );
        	System.out.println("+"+"-".repeat(66)+"+");

		System.out.println();
		System.out.println("\t[1] Calculate Income Tax");
		System.out.println("\t[2] Calculate Annual Bonus");
		System.out.println("\t[3] Calculate Loan Amount");
		
		System.out.println();

		System.out.print("Enter an option to continue > ");
		int option = input.nextInt();

		System.out.println("\n\n\n\n");

		switch(option){
			case 1:
				System.out.println("+"+"-".repeat(66)+"+");
        			System.out.printf("|%-66s|%n",     "Calculate Income Tax"        );
				System.out.println("+"+"-".repeat(66)+"+");

				System.out.println("\n");
		
				System.out.print("Input Employee name :");
				String name1 = input.next();


				System.out.print("Input Employee Salary  :");
				double Salary = input.nextDouble();

		
				System.out.println();
				double Tax=0.0;
				if(Salary<=100000){
				Tax =0.0;
				}else if(Salary<=141667){
				Tax =(Salary-100000)*0.06;
				}else if(Salary<=183333){
				Tax =2500+(Salary-141667)*0.12;
		
				}else if(Salary<=225000){
				Tax =7500+(Salary-183333)*0.18;
				}else if(Salary<=266667){
				Tax =15000+(Salary-225000)*0.24;
				}else if(Salary<=308333){
				Tax =25000+(Salary-266667)*0.30;
				}else{
				Tax =37500+(Salary-308333)*0.36;
				}
				System.out.println("You have to pay Income Tax per month   : "+Tax);
		
				System.out.println("\n");
			break;

			case 2:
				System.out.println("+"+"-".repeat(66)+"+");
        			System.out.printf("|%-66s|%n",    "Calculate Annual Bonus"     );
        			System.out.println("+"+"-".repeat(66)+"+");
				
				System.out.println("\n");
		
				System.out.print("Input Employee name :");
				String name2 = input.next();


				System.out.print("Input Employee Salary  :");
				double Salary1 = input.nextDouble();
		
				System.out.println();
		
				double Bonus = 0.0;

				if (Salary1 <= 100000) {
				Bonus = 5000.0;
				} else if (Salary1 <= 199999) {
				Bonus = Salary1 * 0.10;
				} else if (Salary1 <= 299999) {
				Bonus = Salary1 * 0.15;
				} else if (Salary1 <= 399999) {
				Bonus = Salary1 * 0.20;
				} else {
				Bonus = Salary1* 0.35;
				}


				System.out.println("Annual Bonus: "+Bonus);
		
				System.out.println("\n");

    			break;
			case 3:
				
				System.out.println("+"+"-".repeat(66)+"+");
        			System.out.printf("|%-66s|%n",    "Calculate Loan Amount"     );
       				System.out.println("+"+"-".repeat(66)+"+");

				 System.out.println("\n");
		
				System.out.print("Input Employee name :");
				String name3 = input.next();


				System.out.print("Input Employee Salary  :");
				double Salary2 = input.nextDouble();
				if(Salary2<=50000) {
				System.out.println("\n");
				System.out.print(" You can not get a loan because your Salary Less than Rs.50000 ...");
				}else{
				System.out.print("Enter Number of Year :");
				int years = input.nextInt();
		
		
				int months = years * 12;
				double annualInterestRate = 0.15;
				double monthlyInstallment =Salary2*0.60;
				double rmonthly =annualInterestRate/12.0;
		
				double Loan = monthlyInstallment * (1 - (1 / Math.pow(1 + rmonthly, months))) / rmonthly;
		
		
		
				System.out.println("You Can Get Loan Amount: "+Loan);
				}
		
				System.out.println("\n");

			break;
			default:
				System.out.println("Invalid Option");
			break;
			}

				
				System.out.println("\n");
		
						
						
		

	}
}

		
		
				
		


 

