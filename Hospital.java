class Hospital{
 static String hospitalName;
 static String location;
 static String doctorName;
 static String patientName;
 static int patientAge;
 static long contactNumber;
 static int wardNumber;
 static String disease;
 
 public static boolean startHospital(String hName,String place,String dName ,String pName, int age,String illness,long contact,int roomNumber){
	boolean isStarted = false;
	hospitalName=hName;
	location =place;
	doctorName= dName;
	patientName=pName;
	patientAge= age;
	disease=illness;
	contactNumber=contact;
	wardNumber=roomNumber;
	isStarted=true;
	return isStarted;
 }
 public static void getHospital(){
	 System.out.println("Hospital name is "+ hospitalName);
	 System.out.println("location is "+location);
	 System.out.println("Doctor Name is"+ doctorName);
	System.out.println("Patient name is"+ patientName);
	System.out.println("patientAge is "+patientAge);
	System.out.println("Disease is "+ disease);
	System.out.println("contactNumber is "+ contactNumber);
	System.out.println("room number is "+ wardNumber);
	
	 
 }
 }