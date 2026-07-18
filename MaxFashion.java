class MaxFashion{
	static String firstName;
	static String lastName;
	static String dob;
	static long mobileNumber;
	static String email;
	static String password;
	
	public static boolean createMaxAccount(String fname,String lName,String dateOfBirth,long mNumber,String eid,String pwd){
		boolean isCreated = false;
		
		boolean isFirstNameValid = false;
		boolean isLastNameValid= false;
		boolean isDateOfBirthValid = false;
		boolean isMobileNumberValid=false;
		boolean isEmailIdValid = false;
		boolean isPasswordValid= false;
		
		
		
		if(fname!=null){
			firstName=fname;
			isFirstNameValid=true;
		}else System.out.println("invalid firstname");
		
		if(lName!=null){
		lastName=lName;
		isLastNameValid=true;
		}else System.out.println("invalid lastname");
		
		if(dateOfBirth!=null){
		dob=dateOfBirth;
		isDateOfBirthValid=true;
		}else System.out.println("invalid dob");
		
		if(mNumber!=0l){
		mobileNumber = mNumber;
		isMobileNumberValid=true;
		}else System.out.println("invalid mobile number");
		
		if(eid!=null){
		email=eid;
		isEmailIdValid=true;
		}else System.out.println("Invalid email id");
		
		if(pwd!=null){
		password=pwd;
		isPasswordValid=true;
		}else System.out.println("invalid password");
		
		
		if(isFirstNameValid==true&&isLastNameValid==true && isDateOfBirthValid==true && isMobileNumberValid==true && isEmailIdValid ==true && isPasswordValid==true){
		isCreated= true;
		}
		
		
		return isCreated;
}
	public static void getAccountDetails(){
		System.out.println("The first name of the user is "+firstName);
		System.out.println("The last name of the user is "+lastName);
		System.out.println("The dob of the user is "+dob);
		System.out.println("The mobile number of the user is "+mobileNumber);
		System.out.println("The email of the user is "+email);
		System.out.println("The password of the user is "+password);
	
	}



}