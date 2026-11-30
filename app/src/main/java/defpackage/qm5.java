package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qm5 extends nm5 {
    public static qm5 c = new qm5();

    public qm5() {
        super(5120);
    }

    public static String b(String str) {
        return str == null ? "" : str;
    }

    public static qm5 d() {
        return c;
    }

    public final byte[] c(byte[] bArr, byte[] bArr2, List list) {
        if (list == null) {
            return null;
        }
        try {
            int size = list.size();
            if (size <= 0 || bArr == null) {
                return null;
            }
            a();
            int iC = bn5.c(this.a, bArr);
            int[] iArr = new int[size];
            for (int i = 0; i < size; i++) {
                um5 um5Var = (um5) list.get(i);
                iArr[i] = gn5.b(this.a, (byte) um5Var.a(), gn5.c(this.a, um5Var.b()));
            }
            this.a.w(bn5.b(this.a, iC, bArr2 != null ? bn5.f(this.a, bArr2) : 0, bn5.d(this.a, iArr)));
            return this.a.z();
        } catch (Throwable th) {
            ko5.a(th);
            return null;
        }
    }

    public final byte[] e() {
        super.a();
        try {
            this.a.w(jo5.b(this.a, io5.a(), this.a.b(io5.m()), this.a.b(io5.g()), (byte) io5.A(), this.a.b(io5.s()), this.a.b(io5.q()), this.a.b(b(io5.o())), this.a.b(b(io5.u())), ho5.a(io5.C()), this.a.b(io5.y()), this.a.b(io5.w()), this.a.b(io5.i()), this.a.b(io5.k())));
            return this.a.z();
        } catch (Exception e) {
            ko5.a(e);
            return null;
        }
    }
}
