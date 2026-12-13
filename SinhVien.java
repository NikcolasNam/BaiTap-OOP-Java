package BT;

public class SinhVien {
	String mssv;
	String hovaten;
	String matruong;
	String malop;
	boolean iscamthi;// True=Cam thi,false= ko cam thi

	public SinhVien(String mssv, String hovaten, String matruong, String malop) {
		this.mssv = mssv;
		this.hovaten = hovaten;
		this.matruong = matruong;
		this.malop = malop;
		this.iscamthi = false;
		// Mac dinh moi vao truong la false= ko cam thi
	}

}
