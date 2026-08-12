    //Creating a class for premium member which inherits GymMember
public class PremiumMember extends GymMember{ 
    //declaring private instance variables
    private final double premiumCharge; //using final to make premium charge constant
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount, discountAmount;
    //Constructor which accepts different parameter values
    public PremiumMember(int id,String name, String location,String phone, String email,String gender, String DOB, String membershipStartDate,String personalTrainer){
        //calling super class constructor by passing parameter values
        super(id,name,location,phone,email,gender,DOB,membershipStartDate);
        //Initializing instance variable with user defined values and parametric value
        this.premiumCharge = 50000;
        this.paidAmount = 0;
        this.isFullPayment = false;
        this.discountAmount  = 0;
        this.personalTrainer = personalTrainer;
        
    }
   
    //Getter methods for all attributes
    public double getPremiumCharge(){
        return this.premiumCharge;
    }
    
    public String getPersonalTrainer(){
        return this.personalTrainer;
    }
    
    public boolean getIsFullPayment(){
        return this.isFullPayment;  
    }
    
    public double getPaidAmount(){
        return this.paidAmount;
    }
    
    public double getDiscountAmount(){
        return this.discountAmount;
    }
    
    //Giving body to the abstract method of parent class
    @Override
    public void markAttendance(){
        //increases attendance by 1 and loyalty points by 10 each time method is called
        attendance++;
        loyaltyPoints += 10;
    }
    
    //Method to pay the due amount, returns a string message
    public String payDueAmount(double paidAmount){ //Accepts paidAmount as a parameter
        //Checks if the payment is already done
        if(this.isFullPayment){
            return "Full Payment Done Already";
        }
        //Checks if the total paid amount is more than the premium charge
        else if((this.paidAmount + paidAmount) > this.premiumCharge){
            return "Paid Amount is more than the premium charge";
        }
        //Checks if the paidAmount is less or equal to premium charge
        else if(paidAmount <= premiumCharge){
            this.paidAmount += paidAmount; //adds the parametric value of paidAmount to the instance variable
            if(this.paidAmount == premiumCharge){
                this.isFullPayment = true; //sets Full Payment to true if paidAmount is equal to premium charge
            }
        }
        return "Payment Completed. Your Due is : " + (this.premiumCharge - this.paidAmount); //returns payment success along with remaining amount
    }
    //Method to calculate discount amount
    public void calculateDiscount(){
        if(this.isFullPayment){ //Checks whether total payment is done or not
            this.discountAmount = 0.1 * this.premiumCharge; //Giving 10% of premium charge off
            System.out.println("Discount Amount: " + this.discountAmount); //displays discount amount
        }        
    }
    //Method to revert member
    public void revertPremiumMember(){
        //Calls method of the super class to reset the member
        resetMember();
        //Setting the attributes to its default method
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }
    
    //Overrides parent class display method
    @Override
    public void display(){
        super.display();//Calling parent class display method
        //Displays details of the premium member
        System.out.println("Personal Trainer: " + this.personalTrainer);
        System.out.println("Paid Amount: " + this.paidAmount);
        System.out.println("Full Payment: " + this.isFullPayment);
        if(this.isFullPayment){
            System.out.println("Discount Amount: " + this.discountAmount);
        }
        else{
            System.out.println("Remaining Amount: " + (this.premiumCharge - this.paidAmount));
        }
    }
}