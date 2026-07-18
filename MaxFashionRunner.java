class MaxFashionRunner{
 public static void main(String[] account){
	 String firstName = "Amulya";
	 String lastName =  "bedag";
	
	boolean accountIsCreated = MaxFashion.createMaxAccount(firstName,lastName,null,8947561234l,"amulya@gmail.com","amulya");
	System.out.println("the user account is created"+ accountIsCreated);
	
	if (accountIsCreated == true)
		MaxFashion.getAccountDetails();
	else System.out.println("account not found");
 
 }



}