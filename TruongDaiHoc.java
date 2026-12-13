package BT;

import java.rmi.Remote;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TruongDaiHoc {
	String matruong;// Key=String (mssv) ,Value=SinhVien
	Map<String, SinhVien> dssv = new HashMap<>();

	public TruongDaiHoc(String matruong) {
		this.matruong = matruong;
	}

	// Them vao danh sach sinh vien
	public void addSV(SinhVien sv) {
		dssv.put(sv.mssv, sv);
	}

	// 1.Pthuc tra ve 1 list sinh vien trong truong DH
	public List<SinhVien> getToanBoSinhVien() {
		if (dssv.isEmpty()) {
			System.out.println("Thong bao khong co sinh vien nay");
			return new ArrayList<SinhVien>();// Tra ve list rong thay vi null
		}
		return new ArrayList<>(dssv.values());
	}

	// 2.Ktra sv co ton tai o truong khong
	// Neu co thi o lop nao
	public void KtrSV(String mssv) {
		SinhVien sv = dssv.get(mssv);
		if (sv == null) {
			System.out.println("Ket qua=" + mssv + "khong ton tai");
		} else {
			System.out.println("Ket qua=" + sv.hovaten + "Co ton tai" + "\t" + "Thuoc lop" + sv.malop);
		}
	}

	// 3.In ra danh sach sinh vien lop
	public List<SinhVien> LayraSV(String malop) {
		List<SinhVien> svtronglop = new ArrayList<>();
		// Duyet qua map de loc ra sinh vien can tim
		for (SinhVien sv : dssv.values()) {
			if (sv.malop.equalsIgnoreCase(malop)) {
				svtronglop.add(sv);
			}
		}
		// Neu lop khong co sinh vien thi bao rong
		if (svtronglop.isEmpty()) {
			System.out.println("Thong Bao=" + malop + "Hien tai khong co");
		} else {
			System.out.println("Danh sach lop=" + malop + svtronglop.size());
		}
		return svtronglop;
	}

	// 4.Doi lop
	public void doilop(String mssv, String malopmoi) {
		SinhVien sv = dssv.get(mssv);
		if (sv == null) {
			System.out.println("Loi khong tim thay sinh vien");
			return;
		}
		String lopcu = sv.malop;
		// Cap nhat => sv.malop=malopmoi
		sv.malop = malopmoi;
		System.out.println(
				"Successfull= SV" + "\n" + sv.hovaten + "\n Da doi tu lop" + "\n" + lopcu + " sang " + malopmoi);
	}

	// 5.Chuyen truong
	public void ChuyenTruong(TruongDaiHoc truongmoi, String mssv) {
		SinhVien sv = dssv.get(mssv);
		if (sv == null) {
			System.out.println("Thong bao sinh vien khong ton tai");
			return;
		}
		// Xoa khoi truong
		dssv.remove(mssv);
		// Update
		sv.matruong = truongmoi.matruong;
		System.out.println("Successfull=SV" + "\n" + sv.hovaten + " Da " + "\nchuyen thanh cong " + "\n" + this.matruong
				+ " Sang " + truongmoi.matruong);

	}

	// 6.Cam Thi
	public void CamThi(String mssv) {
		SinhVien sv = dssv.get(mssv);
		if (sv == null) {
			System.out.println("Sinh vien khong ton tai");
		} else {
			sv.iscamthi = true;
			System.out.println("Thong Bao=" + sv.mssv + sv.hovaten + sv.malop + "Da bi cam thi");
		}
	}

	public static void main(String[] args) {
		// Khoi tao 2 mang dh de test
		TruongDaiHoc bku = new TruongDaiHoc("BKU");
		TruongDaiHoc neu = new TruongDaiHoc("NEU");
		System.out.println("================================");
		// Tao vai sinh vien mau
		SinhVien sv1 = new SinhVien("SV01", "Nguyen Van A", "CNTT01", "DH25DTA");
		SinhVien sv2 = new SinhVien("Sv02", "Nguyen Thi B", "CNCK02", "DH26CKB");
		System.out.println("================================");
		// Them vao truong bku
		bku.addSV(sv1);
		neu.addSV(sv2);
		System.out.println("================================");
		System.out.println("1/Ktra co thuoc truong do hay khong");
		bku.KtrSV("SV01");// Co ton tai
		bku.KtrSV("SV22");// khong ton tai
		System.out.println("================================");
		System.out.println("2/Ktra co trong lop do khong");
		bku.LayraSV("Ke toan ");
		// Lop nao khong co sinh vien => Rong
		System.out.println("================================");
		System.out.println("3/Doi lop");
		bku.doilop("Sv01", "CNTT01");
		System.out.println("================================");
		System.out.println("4.Cam thi");
		bku.CamThi("SV02");
		neu.CamThi("SV99");
		System.out.println("================================");
		System.out.println("5.Chuyen truong");
		bku.ChuyenTruong(neu, "SV01");// Chuyen tu bku sang neu
		neu.ChuyenTruong(bku, "SV02");// Chuyen tu neu sang bku
	}
}