import java.util.Scanner;
class Salarytax{
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter your salary: ");
int sal=sc.nextInt();
float tax;

if (sal <=30000) {
tax=0;
}
else if(sal >30000 && sal<=50000) {
tax=0.05f;
}
else if(sal >50000 && sal<=60000) {
tax=0.08f;
}
else {
tax=0.10f;
} 

float TaxAmount=sal*tax;
float Takehome_sal=sal-TaxAmount;
System.out.println("Tax Amount: "+TaxAmount);
System.out.println("Take Home Salary: "+Takehome_sal);
}
}