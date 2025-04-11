
import java.time.LocalTime;

class Controlstatements{
public static void main(String[]args){
	//double time=12;
	LocalTime timing=LocalTime.now();
	int time=timing.getHour();
	if(time<=6){
		System.out.println("Early morning : "+time);
	}
	else if(time>6 && time<=11.9){
		System.out.println(" Morning : "+time);
	}
	else if(time>=12 && time<=16){
		if(time>12){
		time=time-12;
		System.out.println("Afternoon : "+time);
		}
		else{
		System.out.println("Afternoon : "+time);
		}
		
	}
	else if(time>16 && time<=19){
		time=time-12;
		System.out.println("Evening : "+time);
	}
	else{
		time=time-12;
		System.out.println("Night : "+time);	
	}	
}
}