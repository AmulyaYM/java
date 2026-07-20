class MaxFashionRunner{
 public static void main(String[] account){
	boolean accountIsCreated = MaxFashion.createMaxAccount("Amulya","Bedag",null,8947561234l,"amulya@gmail.com","amulya");
	System.out.println("the user account is created"+ accountIsCreated);
	
	if (accountIsCreated == true)
		MaxFashion.getAccountDetails();
	else System.out.println("account not found");
 
 }



}