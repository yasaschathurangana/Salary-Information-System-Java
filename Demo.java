import java.util.*;
class Demo{
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
		
		System.out.println("-------------------------------------------------------");
		System.out.println("|               SALARY INFORMATION SYSTEM             |");
		System.out.println("-------------------------------------------------------\n\n");
		
		System.out.println("\t [1] Calculate Income Tax");
		System.out.println("\t [2] Calculate Annual Bonus");
		System.out.println("\t [3] Calculate Loan amount\n\n");
		
		System.out.print("Enter an option to continue > ");
		int option=input.nextInt();
		
		String name;
		double salary;
		double iTax;
		double bonus;
		
		switch(option){
			case 1:	System.out.println("-------------------------------------------------------");
					System.out.println("|               Calculate Income Tax                  |");
					System.out.println("-------------------------------------------------------\n");
					
					System.out.print("Input Empoyee name - ");
					name=input.next();
					System.out.print("Input Employee Salary - ");
					salary=input.nextDouble();
					
						if(salary<=100000){
							iTax=0;
							
						}else if (salary<=141667){
							iTax=(salary-100000)*6/100;
							
						}else if (salary <=183333){
							iTax=(salary-141667)*12/100+2500;
							
						}else if (salary<=225000){
							iTax=(salary-183333)*18/100+7500;
							
						}else if (salary<=266667){
							iTax=(salary-225000)*24/100+15000;
							
						}else if (salary<=308333){
							iTax=(salary-2666667)*30/100+25000;
							
						}else{
							iTax=(salary-100000)+140000+37500;
						}
						System.out.println("\nYou have to pay Income tax per month : "+iTax);
					break;
					
			case 2:	System.out.println("-------------------------------------------------------");
					System.out.println("|               Calculate Annual Bonus                |");
					System.out.println("-------------------------------------------------------\n");
					
					System.out.print("Input Employee name   - ");
					name=input.next();
					System.out.print("Input Employee Salary - ");
					salary=input.nextDouble();
					System.out.println();
					
					if(salary<100000){
						System.out.println("Annual bonus : "+5000);
						
					}else if(salary<200000){
						bonus=salary*0.1;
						System.out.println("Annual bonus : "+bonus);
						
					}else if(salary<300000){
						bonus=salary*0.15;
						System.out.println("Annual bonus : "+bonus);
						
					}else if(salary<=400000){
						bonus=salary*0.2;
						System.out.println("Annual bonus : "+bonus);
						
					}else{
						bonus=salary*0.35;
						System.out.println("Annual bonus : "+bonus);
					}
					break;
					
			case 3:	System.out.println("-------------------------------------------------------");
					System.out.println("|               Calculate Loan amount                 |");
					System.out.println("-------------------------------------------------------\n");
					
					System.out.print("Input Employee name   - ");
					name=input.next();
					System.out.print("Input Employee Salary - ");
					salary=input.nextDouble();
					
					int monthlyInst=(int)(salary*60/100);
					double r = 15.0 / 100.0;
					double monthlyInt = r / 12;
					
					if (salary >= 50000) {
						System.out.print("Enter number of year : ");
						int year = input.nextInt();
						
						if (year <= 5) {
							int n=year*12;
							double x=Math.pow((1+r/12),n);
							int loanAmount=(int)(monthlyInst*((1-(1/x))/monthlyInt));
							loanAmount =loanAmount/1000*1000;
							
							System.out.println("\nYou can get Loan Amount : " +loanAmount);
						}else{
						
						}
					}else{
						System.out.println("\t You can not get a loan because your salary lessthan Rs.50 000...");
					}
					break;
					
			default:
					System.out.println("Icorrect Option.........");
		}
	}
}
