class HeadSet{
	static boolean isConnected;
	static int maxVolume = 7;
	static int currentVolume;
	static int minVolume;
	public static void onOrOff(){
	 if (isConnected == false){
		isConnected= true;
		System.out.println("Headset is connected");
		}
	else {
	isConnected = false ;
	System.out.println("Headset is Disconnected");
	}
	}
	public static void increaseVolume(){
	 if(isConnected == true){
		if(currentVolume<maxVolume){
			currentVolume = currentVolume+1;
			System.out.println("The current volume is " + currentVolume);
		}
		else{
			System.out.println("max volume reached");
		}
		
	 }else{
		 System.out.println("turn on the headset");
	 }	
	}
	public static void decreaseVolume(){
		if(isConnected == true){
			if(currentVolume>minVolume){
				currentVolume = currentVolume-1;
				System.out.println("the decreased volume is " + currentVolume);
			}
			else {
				System.out.println("min Volume reached");
			}
		}
		
	}
	
	public static void main(String boat[]){
	System.out.println("main started");
	System.out.println(isConnected);
		onOrOff();
		increaseVolume();
		increaseVolume();
		decreaseVolume();
		decreaseVolume();
		decreaseVolume();
	System.out.println(isConnected);
		onOrOff();
	System.out.println(isConnected);
	onOrOff();
	System.out.println(isConnected);
	System.out.println("main ended");
	
	}
}