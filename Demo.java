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
				}
	}
}
