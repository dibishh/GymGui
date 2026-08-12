    //Creating a class for regular member which inherits GymMember
public class RegularMember extends GymMember{
    //Declaring private instance variables
    private final int attendanceLimit; //final is used to make the attendance limit constant
    private boolean isEligibleForUpgrade;
    private String removalReason, referralSource, plan;
    private double price;
    
    //Constructor which accepts different parameters
    public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String referralSource){
        super(id, name,location, phone, email, gender, DOB, membershipStartDate); //super class constructor is called which accepts parameter from this class constructor's parameter
        //Initializing parametric value to the instance variables along with user defined values
        this.isEligibleForUpgrade = false;
        this.attendanceLimit = 30;
        this.plan = "Basic";
        this.price = 6500;
        this.removalReason = "";
        this.referralSource = referralSource;
        
    }
    
    //Getter method for all attributes of this class
    public int getAttendanceLimit(){
        return this.attendanceLimit;
    }
    
    public boolean getIsEligibleForUpgrade(){
        return this.isEligibleForUpgrade;
    }
    
    public String getRemovalReason(){
        return this.removalReason;
    }
    
    public String getReferralSource(){
        return this.referralSource;
    }
    
    public String getPlan(){
        return this.plan;
    }
    
    public double getPrice(){
        return this.price;
    }
    
    //Giving body to the abstract method of the parent class.
    @Override
    public void markAttendance(){
      //Increases attendance by 1 and loyalty points by 5 each time the method is called
      attendance++;
      loyaltyPoints += 5;
      if(getAttendance()>=this.attendanceLimit){
           this.isEligibleForUpgrade = true; //if the condition is fulfilled, the member is set to be eligible for upgrade
       }
    }
    
    //Method to return price of each plan 
     public double getPlanPrice(String plan){
       switch (plan){
           case "Basic":
               return 6500;
           case "Standard":
               return 12500;
           case "Deluxe":
               return 18500;
           default:
               return -1; //returns -1 in case of any invalid inputs
       }    
    }
    
    //Method to upgrade the plan, returns a string message
    public String upgradePlan(String plan){
       if(isEligibleForUpgrade){ //main condition to check whether the member is eligible for upgrade or not
           if(getPlan() == plan){ // condition to check if the member is already subscribed to the plan
               return "You are already subscribed to this plan";
           }
           else if(getPlanPrice(plan)!=-1){ //condition to check whether user entered the valid plan to upgrade
               //upgrades new value of plan and price to instance variable
               this.plan = plan;
               this.price = getPlanPrice(plan);
               return "Upgraded SuccessFully";
           }
           else //returns a message if invalid plan is passed
           {
               return "Invalid Plan";
           }
       }
       else{ //returns a message if not eligible for upgrade
           return "Not Eligible For Upgrade";
       }
    }
    
    //Method to revert member, 
    public void revertRegularMember(String removalReason){
        //calls super class method to reset the member
        resetMember();
        //sets the attribute to its default value
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }
        
    //Overrides super class display method
    @Override
    public void display(){
        //calls super class display method
        super.display();
        System.out.println("Plan: " + this.plan);
        System.out.println("Price: " + this.price);
        //Checks whether removal reason is empty or not
        if(this.removalReason != "")
        {
            System.out.println("Removal Reason: " + this.removalReason); //displays removalreason if not empty
        }
    }    
}