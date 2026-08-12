public abstract class GymMember{ //Declaring abstract class to create abstract methods
    //Declaring protected instance variables
    protected int id, attendance;
    protected String name,location,phone, email,gender,DOB, membershipStartDate;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    //Constructor which accepts different parameters
    public GymMember(int id,String name, String location,String phone, String email,String gender, String DOB, String membershipStartDate){
            //Initializing value to the instance variable from the instance variable as well as user-defined
            this.id = id;
            this.name = name;
            this.location = location;
            this.phone = phone;
            this.email = email;
            this.gender = gender;
            this.DOB = DOB;
            this.membershipStartDate = membershipStartDate;
            this.attendance = 0;
            this.loyaltyPoints = 0;
            this.activeStatus = false;     
    }
    //Getter Methods for each attribute of the class    
    public int getId(){
        return this.id;
    }
    public int getAttendance(){
        return this.attendance;
    }
    public String getName(){
        return this.name;
    }
    public String getDOB(){
        return this.DOB;
    }
    public String getLocation(){
        return this.location;
    }
    public String getMembershipStartDate(){
        return this.membershipStartDate;
    }
    public String getPhone(){
        return this.phone;
    }
    public String getEmail(){
        return this.email;
    }
    public String getGender(){
        return this.gender;
    }
    public double getLoyaltyPoints(){
        return this.loyaltyPoints;
    }
    public boolean getActiveStatus(){
        return this.activeStatus;
    }
    
    //Abstract Method to mark attendance, will be given body in the child classes
    public abstract void markAttendance();
    
    //Method to set active status true when needed to activate membership
    public void activateMembership(){
        this.activeStatus = true;
    }
    
    //Method to set active status false when needed to deactivate membership
    public void deactivateMembership(){
        if(this.activeStatus){
            this.activeStatus = false;
        }
    }
    
    //Resets member active status along with attendance and loyalty points
    public void resetMember(){
        this.activeStatus = false;
        this.attendance = 0;
        this.loyaltyPoints = 0;
    }
    
    //Displays data of the member 
    public void display(){
        System.out.println("Id: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Location: " + this.location);
        System.out.println("Phone: " + this.phone);
        System.out.println("Email: " + this.email);
        System.out.println("Gender: " + this.gender);
        System.out.println("DOB: " + this.DOB);
        System.out.println("Membership Start Date: " + this.membershipStartDate);
        System.out.println("Attendance: " + this.attendance);
        System.out.println("Loyalty Points: " + this.loyaltyPoints);
        System.out.println("Active Status: " + this.activeStatus);
    } 
    
}