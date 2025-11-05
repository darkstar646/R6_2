//R6_2
/*準備
public class DisplayRectsSlow extends MyFrame2 {
	public void run() {
		setColor(0,128,0);
		int x=30;
		while(x<=170) {
			fillRect(x,80,10,100);
			x+=20;
			sleep(1);
		}
	}
	
	
	public static void main(String[] args) {
		System.out.println("プログラムを実行します");
		MyFrame2 frame1=new DisplayRectsSlow();
	}
}
*/

public class DisplayRectsSlow extends MyFrame2 {
	public void run() {
		int w=10;
		int h;
		
		for(int i=0; i<20; i++) {
			if(i%3==0) {
				setColor(255,0,0);
			}else if(i%3==1) {
				setColor(0,255,0);
			}else if(i%3==2) {
				setColor(0,0,255);
			}
			
			if(i%10==0) {
				h=100;
			}else if(i%5==0) {
				h=50;
			}else if(i%2==0) {
				h=20;
			}else {
				h=10;
			}
			
			fillRect(18*i+10,80,w,h);
			setColor(0,0,0);
			drawString(""+i,18*i+10,70,w);
			sleep(1);
		}
	}
	
	
	public static void main(String[] args) {
		System.out.println("プログラムを実行します");
		MyFrame2 frame1=new DisplayRectsSlow();
		frame1.setSize(500,300);
	}
}