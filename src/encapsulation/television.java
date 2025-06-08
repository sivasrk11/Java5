package encapsulation;

public class television {
	 private double width,height,screensize;
	 private int maxVolume,volume;
	boolean power;
	
	television(double width,double height,double screensize,int maxVolume,int volume,boolean power){
		this.width=width;
		this.height=height;
		this.screensize=screensize;
		this.maxVolume=maxVolume;
		this.volume=volume;
		this.power=power;
	}
	public double channelTuning(double channel) {
		if (channel<1) {
			System.out.println("34.56");
			return 34.56;			
		}
		else if (channel==2) {
			System.out.println("54.89");
			return 54.89;		
		}
		else if (channel==3) {
			System.out.println("73.89");
			return 73.89;			
		}
		else if (channel==4) {
			System.out.println("94.98");
			return 94.98;		
		}
		else if (channel>4 || channel<1) {
			System.out.println("0");
			return 0.0;			
		}
		return 0.0;
	}
	public int decreseVolume() {
		if (volume>0) {
			int v=volume-1;
			System.out.println("volume:"+v);
			return v;		
		}
		else {
			System.out.println(volume);
			return volume;		
		}			
	}
	public boolean powerSwitch() {
		if (power==true) {
			System.out.println("false");
			return false;
			
		}
		else {
			System.out.println("true");
			return true;	
		}		
	}
	public int increaseVolume() {
		if (volume<maxVolume) {
			int v=volume+1;
			System.out.println("increase volume:"+v);
			return v;
		}
		else {
			System.out.println(volume);
			return volume;
		}			
	}
	public static void main(String [] args) {
		television t=new television(12,12,12.6,1,2,true);
		t.powerSwitch();
		t.channelTuning(3);
		t.decreseVolume();
		t.increaseVolume();
	}
	

}
