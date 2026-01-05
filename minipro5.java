import java.util.Scanner;
public class minipro5{
	static Scanner sc=new Scanner(System.in);
	static int count=0;
	static int cblance=0;
	static int x=1234;
	public static void main(String[] args) {
		System.out.println("\t \t--------------------------");
		System.out.println("\t  \t      SITEC BANK        ");
		System.out.println("\t \t--------------------------");
		pinNumber();
		input();
	}
	public static void lines(){
		System.out.println("------------------------------------");
		System.out.println("------------------------------------");
	}
	public static void pinNumber(){
		while(true){
			System.out.print("Enter The Pin Number: ");
			int pin=sc.nextInt();
			if(pin==x){
				break;
			}
			else{
				System.out.println("Incorrect PIN number. Try again");
				continue;
			}
		}
	}
	public static void deposit(){
		while(true){
			System.out.print("Enter the amount: ");
			int a=sc.nextInt();
			if(a%100==0){
				System.out.println();
				System.out.println("Cash Deposit successfully");
				cblance+=a;
				count+=1;
				break;
			}
			else{
				System.out.println("Invalid amount. Try again");
			}
		}
		display();
	}
	public static void input(){
		System.out.println("Press 1=Deposit | 2=Withdraw | 3=Check Balance | 4=Change PIN | 5=Exit:");
		int i=sc.nextInt();
		if(count==0){
			
		}
		else{
			if(count%5==0){
				System.out.println("Maximum transaction count exceeded. Plese login again");
				pinNumber();
			}
		}
		if (i==1) {
			deposit();
		}
		if (i==2){
			withDraw();
		}
		if(i==3){
			display();
		}
		if(i==4){
			changePin();
		}
		
	}
	public static void display(){
		lines();
		System.out.println("Current Balance: "+cblance);
		System.out.println("Transaction Count: "+count);
		lines();
		input();
		
	}
	public static void withDraw(){
		System.out.print("Enter the amount: ");
		int a=sc.nextInt();
		if(a+5<=cblance){
			System.out.println();
			System.out.println("Please login again");
			pinNumber();
			System.out.println();
			System.out.println("Please collect you cash");
			System.out.println();
			cblance=(cblance-a)-5;
			count+=1;
			display();
		}
		else {
			System.out.println("Insufficient balance");
			input();
		}
	}
	public static void changePin(){
		System.out.println("Please login with the old PIN first");
		pinNumber();
		while(true){
			System.out.println("Enter the new PIN:");
			int npin=sc.nextInt();
			System.out.println("Enter the new PIN again:");
			int apin=sc.nextInt();
			if (npin==apin) {
				x=apin;
				input();
				break;
			}
			else{
				System.out.println("PIN does not match. Try again");
				continue;
			}
		}
	}


}