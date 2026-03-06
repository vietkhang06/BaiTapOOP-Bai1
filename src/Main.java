import java.util.Scanner;
import java.util.Arrays;

class PhanSo implements Comparable<PhanSo> {
    protected int tu, mau;

    public PhanSo() {
        this.tu = 0;
        this.mau = 1;
    }

    public PhanSo(int tu) {
        this.tu = tu;
        this.mau = 1;
    }

    public PhanSo(int tu, int mau) {
        this.tu = tu;
        this.mau = mau;
    }

    public void nhap() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap tu so: ");
        this.tu = scanner.nextInt();
        do {
            System.out.print("Nhap mau so (khac 0): ");
            this.mau = scanner.nextInt();
        } while (this.mau == 0);
    }

    private int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public void rutGon() {
        int g = gcd(this.tu, this.mau);
        this.tu /= g;
        this.mau /= g;
        if (this.mau < 0) {
            this.tu = -this.tu;
            this.mau = -this.mau;
        }
    }

    public void xuat() {
        System.out.print(tu + "/" + mau);
    }

    @Override
    public int compareTo(PhanSo o) {
        int left = this.tu * o.mau;
        int right = o.tu * this.mau;
        if (left > right) return 1;
        if (left < right) return -1;
        return 0;
    }

    public PhanSo congPhanSo(PhanSo o) {
        PhanSo result = new PhanSo();
        result.tu = this.tu * o.mau + this.mau * o.tu;
        result.mau = this.mau * o.mau;
        result.rutGon();
        return result;
    }

    public PhanSo truPhanSo(PhanSo o) {
        PhanSo result = new PhanSo();
        result.tu = this.tu * o.mau - this.mau * o.tu;
        result.mau = this.mau * o.mau;
        result.rutGon();
        return result;
    }

    public PhanSo nhanPhanSo(PhanSo o) {
        PhanSo result = new PhanSo(this.tu * o.tu, this.mau * o.mau);
        result.rutGon();
        return result;
    }

    public PhanSo chiaPhanSo(PhanSo o) {
        PhanSo result = new PhanSo(this.tu * o.mau, this.mau * o.tu);
        result.rutGon();
        return result;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so N: ");
        int n = scanner.nextInt();
        PhanSo[] ds = new PhanSo[n];
        PhanSo tongPhanSo = new PhanSo();

        for (int i = 0; i < n; i++) {
            System.out.println("Nhap phan so thu " + (i + 1) + ":");
            ds[i] = new PhanSo();
            ds[i].nhap();
            tongPhanSo = tongPhanSo.congPhanSo(ds[i]);
        }

        System.out.println("\nDay phan so vua nhap:");
        for (int i = 0; i < n; i++) {
            ds[i].xuat();
            System.out.print(" ");
        }

        System.out.print("\nTong day phan so: ");
        tongPhanSo.xuat();

        Arrays.sort(ds);
        System.out.println("\n\nDay phan so tang dan:");
        for (PhanSo ps : ds) {
            ps.xuat();
            System.out.print(" ");
        }
    }
}