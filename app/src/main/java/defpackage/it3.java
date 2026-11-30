package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class it3 implements wx2$a {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public it3(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static it3 d(op3 op3Var) {
        int iZ = op3Var.z();
        String strP = vz2.p(op3Var.O(op3Var.z(), StandardCharsets.US_ASCII));
        String strN = op3Var.N(op3Var.z());
        int iZ2 = op3Var.z();
        int iZ3 = op3Var.z();
        int iZ4 = op3Var.z();
        int iZ5 = op3Var.z();
        int iZ6 = op3Var.z();
        byte[] bArr = new byte[iZ6];
        op3Var.u(bArr, 0, iZ6);
        return new it3(iZ, strP, strN, iZ2, iZ3, iZ4, iZ5, bArr);
    }

    @Override // defpackage.wx2$a
    public void b(hu2$b hu2_b) {
        hu2_b.L(this.h, this.a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && it3.class == obj.getClass()) {
            it3 it3Var = (it3) obj;
            if (this.a == it3Var.a && this.b.equals(it3Var.b) && this.c.equals(it3Var.c) && this.d == it3Var.d && this.e == it3Var.e && this.f == it3Var.f && this.g == it3Var.g && Arrays.equals(this.h, it3Var.h)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((527 + this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + Arrays.hashCode(this.h);
    }

    public String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
