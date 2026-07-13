class HeadSetRunner{
public static void main(String boat[]){
	System.out.println("main started");
	System.out.println(HeadSet.isConnected);
		HeadSet.onOrOff();
		HeadSet.increaseVolume();
		HeadSet.increaseVolume();
		HeadSet.decreaseVolume();
		HeadSet.decreaseVolume();
		HeadSet.decreaseVolume();
	System.out.println(HeadSet.isConnected);
		HeadSet.onOrOff();
	System.out.println(HeadSet.isConnected);
	HeadSet.onOrOff();
	System.out.println(HeadSet.isConnected);
	System.out.println("main ended");
	
	}
}