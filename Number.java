package Lab5;

import java.util.Scanner;

public class Number {
	// Neu chan=evan;le=odd
	public int n;// Sl ptu nhap vao
	public int value;// Gtri duoc nhap vao
	 public Number(int value) {// Tao 1 constructor de khai bao ham
		 this.value=value;
		 this.n=n;
	 }
	 public int getNumber(){// Tao 1 class getter goi ra gtri chen vao
		 return value;
	 }
	 public boolean checkOfNumber() {//Viet phuong thuc checkNumber() ktra so chan /le
		 if(value % 2 == 0) {return true;}//Neu ptu chia het 2 return true,con lai false
		 else {return false;}
	 }
	 public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Nhap so luong ptu"+ " ban muon them vao=");
			int n = sc.nextInt();
			System.out.println("++++++++++++++++++++++++++++");
			if( n <= 0) {
				throw new IllegalArgumentException("N phai luon duong");
			}
			for(int i=0 ; i<n ; i++) {
				System.out.println("Nhap gia tri tai vi tri thu:"+i);
				int v = sc.nextInt();
				Number num = new Number(v);
				System.out.println("++++++++++++++++++++++++++");
				if(num.checkOfNumber()) {
					System.out.println(num.getNumber()+":"+"La so chan");
					System.out.println("+++++++++++++++++++++++");
				}else { System.out.println(num.getNumber()+":"+"La so le");
				System.out.println("++++++++++++++++++++++++=");
				}}
		} catch(IllegalArgumentException e) {
			System.out.println("Error="+e.getMessage());//Nhay ra khi n<0
		}catch(Exception e) {
			System.out.println("Error="+"Ban nhap sai Data Type Structures");//Nhay ra khi v=String
		}finally {
			sc.close();
			System.out.println("Chuong trinh da dong an toan");//Luon run du ctrinh dung hay sai
		}
		}
}