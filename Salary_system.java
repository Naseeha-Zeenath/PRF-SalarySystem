import java.util.*;
class Salary_system{
	public static void main(String args[]){
		Scanner input = new Scanner(System.in);
		
		System.out.println("------------------------------------------");
		System.out.println("| \t SALARY INFORMATION SYSTEM \t |");
		System.out.println("------------------------------------------");
		
		System.out.println("\n\t[1] Calculate Income Tax");
		System.out.println("\t[2] Calculate Annual Bouns");
		System.out.println("\t[3] Calculate Loan amount");
		
		System.out.print("\nEnter an option to continue > ");
		int option = input.nextInt();
		input.nextLine();
		
		if(option ==1){
				System.out.println("----------------------------------");
				System.out.println("| \t Calculate Loan Amount \t |");
				System.out.println("----------------------------------");
				
				System.out.print("\nInput Employee name\t- ");
				String name = input.nextLine();
				System.out.print("Input Employee salary\t- ");
				int salary = input.nextInt();
				
				int incomeTax;
				incomeTax = 0;
				
				if(salary <= 100_000){
					incomeTax= 0;
				}else
				if(salary>100_000 & salary<=141_667){
					incomeTax = (salary-100_000)*6/100;
				}else
				if(salary>141_667 & salary<=183_333){
					salary -= 14_1666;
					incomeTax = 41_667 *6/100;
					incomeTax += (salary)*12/100;
				}else			
				if(salary>183_333 & salary<=225_000){
					salary -= 183_332;
					incomeTax = 41_667 *(6+12)/100;
					incomeTax += (salary)*18/100;
				}else
				if(salary>225_000 & salary<=266_667){
					salary -= 224_999;
					incomeTax = 41_667 *(6+12+18)/100;
					incomeTax += (salary)*24/100;
				}else
				if(salary>266_667 & salary<=308_333){
					salary -= 266_666;
					incomeTax = 41_667 *(6+12+18+24)/100;
					incomeTax += (salary)*30/100;
				}else{
					salary -= 308_332;
					incomeTax = 41_667 *(6+12+18+24+30)/100;
					incomeTax += (salary)*36/100;
				}
				
				System.out.println("\nYou have to pay Income Tax per month:\t " + incomeTax);
				
				
				
		}else if(option ==2 ){
			
			System.out.println("------------------------------------------");
			System.out.println("| \t Calculate Annual  Bouns \t |");
			System.out.println("------------------------------------------");
				
			System.out.print("\nInput Employee name\t- ");
			String name = input.nextLine();
			System.out.print("Input Employee salary\t- ");
			int salary = input.nextInt();
			
			double bouns;
			
			if(salary<100_000){
				bouns = 5000;
			}else if(salary<199_999){
				bouns = salary * 0.1;
			}else if(salary<299_999){
				bouns = salary * 0.15;
			}else if(salary<399_999){
				bouns = salary * 0.2;
			}else{
				bouns = salary* 0.35;
			}
			
			System.out.print("\nAnnual Bouns\t"+bouns);
			
			
			
		}else if(option ==3){
						
			System.out.println("------------------------------------------");
			System.out.println("| \t Calculate Loan amount \t\t |");
			System.out.println("------------------------------------------");
				
			System.out.print("\nInput Employee name\t- ");
			String name = input.nextLine();
			System.out.print("Input Employee salary\t- ");
			int salary = input.nextInt();
			
			if(salary>50_000){
				System.out.print("Input number of year  :  ");
				int year = input.nextInt();
				if(year>5){
					System.out.println("\tThe loan can be apply maximum 5 years..");
				}else{
					int numOfMonths = year * 12;
					double annualInterestRate = 0.15;
					double monthly_installment = 0.6 *salary;
					
					double x = annualInterestRate / 12;
					double y = 1 + x;
					double z = Math.pow(y,numOfMonths);
						
					double a = 1 / z;
						
					double c = 1 - a;
						
					int loanAmount =(int)(monthly_installment * c / x) ;
					loanAmount =(loanAmount / 1000) * 1000;

					
					//   double loanAmount = monthly_installment * (1-(1/(1+(annualInterestRate/12) ) ) ) / (annualInterestRate/12);
					
					System.out.println("\tYou can get  loan Amount :" +loanAmount);
				}
			}else{
				System.out.println("\tYou can not get a loan because your salary lessthan Rs.50 000...");
			}
			
		}else{
			System.out.print("Invalid option");
		}
	}
}
