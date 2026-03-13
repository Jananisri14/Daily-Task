package java_oops;
abstract class Payment{
	protected String transactionId;
	protected double amount;
	protected String customerName;
	protected String paymentStatus="Pending";

public Payment(String transactionId,double amount,String customerName) {
	this.transactionId=transactionId;
	this.amount=amount;
	this.customerName=customerName;
}
	abstract boolean validatePayment();
	abstract boolean processPayment();

public void executeTransaction() {
	if(validatePayment()) {
		if(processPayment()) {
			setPaymentStatus("Success");
		}
		else {
			setPaymentStatus("Failed");
		}
	}
	else {
		setPaymentStatus("ValidationFailed");
	}
	generateRecipt();
}
public void generateRecipt() {
	System.out.println("---------Transaction Receipt---------");
	System.out.println("Transaction Id :"+transactionId);
	System.out.println("Amount :"+amount);
	System.out.println("Customer Name :"+customerName);
	System.out.println("Payment Status :"+paymentStatus);
}
public void setPaymentStatus(String Status) {
	paymentStatus=Status;
}
}
class CreditCard extends Payment{
	private String cardNumber;
	private String cvv;
	private String expirydate;
	public CreditCard(String transactionId,double amount,String customerName,String cardNumber,String cvv,String expiryDate) {
		super(transactionId,amount,customerName);
		this.cardNumber=cardNumber;
		this.cvv=cvv;
		this.expirydate=expirydate;
	}
	boolean validatePayment() {
		return (cardNumber.length()==16 && cvv.length()==3);
			
		}
	boolean processPayment() {
		System.out.println("Payment process Successful!..");
		return true;
	}
}
class UPIPayment extends Payment{
	private String upiid;
	private String upipin;
	public UPIPayment(String transactionId,double amount,String customerName,String upiid,String upipin) {
		super(transactionId,amount,customerName);
		this.upiid=upiid;
		this.upipin=upipin;
	}
	boolean validatePayment() {
		return (upiid.contains("@") && upipin.length()==4 );
			
		}
	boolean processPayment() {
		System.out.println("Payment processing ...");
		return true;
	}
}
class NetBankingPayment extends Payment{
	private String bankName;
	private String accountNumber;
	private String ifscCode;
	public NetBankingPayment(String transactionId,double amount,String customerName,String bankName,String accountNumber,String ifscCode) {
		super(transactionId,amount,customerName);
		this.bankName=bankName;
		this.accountNumber=accountNumber;
		this.ifscCode=ifscCode;
	}
	boolean validatePayment() {
		return (accountNumber.length()>=8 && ifscCode.length()==11) ;
	}
	boolean processPayment() {
		System.out.println("NetBanking Payment processing ...");
		return true;
	}
}
 
public abstract class DigitalOnlinePayment {

	public static void main(String[] args) {
		CreditCard c1=new CreditCard("1234",2000,"raj","3425123478962345","qwe","12/12/2027");
		 UPIPayment c2=new UPIPayment("1254",3000,"manoj","user@123","1244");
		 NetBankingPayment c3=new NetBankingPayment("1245",1000,"rani","sbi","1232455456","98076543213");
		 c1.executeTransaction();
		 c2.executeTransaction();
		 c3.executeTransaction();

	}

}
