package MyArrays;

import java.util.Scanner;

public class mi {
	public static void main(String[] args) {
		//Nhap ten-tuoi-qg-diem
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhap ho va ten=\n" );
		String name=sc.nextLine();
		System.out.println("Nhap tuoi=\n");
		int year=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Quoc gia=\n");
		String country=sc.nextLine();
		
		System.out.println("Diem=\n");
		double Diem=sc.nextDouble();
		//Nhap 2 so nguyen
		System.out.println("Nhap so a=");
		int a=sc.nextInt(); sc.nextLine();
		System.out.println("Nhap so b=");
		int b=sc.nextInt(); sc.nextLine();
		//tinh tong
		int tong =a+b; System.out.println("Tong="+tong);
		//tinh hieu
		int hieu=a-b; System.out.println("Hieu="+hieu);
		//ting thuong
		int thuong=a/b; System.out.println("Thuong="+thuong);
		// tinh tich
		int tich =a*b; System.out.println("Tich="+tich);
		System.out.println("Ten ="+name);
		System.out.println("Tuoi="+year);
		System.out.println("Quoc gia="+country);
		System.out.println("Diem="+Diem);
		//================================================
		//BK-CV-DT dg tron
		//===========================================
		//Nhap bk tron
		System.out.println("Nhap ban kinh tron=");
		int r=sc.nextInt(); sc.nextLine();
		System.out.println("Ban kinh tron="+r);
		//CV tron=2*r*Math.PI
		System.out.println("Chu vi tron="+Math.PI*2*r);
		//DT tron=Math.PI*r*r
		System.out.println("Dien tich tron="+Math.PI*r*r);
	}
	}