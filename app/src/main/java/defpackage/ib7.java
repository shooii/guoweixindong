package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ib7 extends k1 {
    public static final Parcelable$Creator<ib7> CREATOR = new nc7();
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public a17 f;
    public c57 g;
    public m67 h;
    public aa7 i;
    public b87 j;
    public i27 k;
    public vt6 l;
    public hw6 m;
    public sy6 n;
    public byte[] o;
    public boolean p;
    public double q;

    public ib7(int i, String str, String str2, int i2, Point[] pointArr, a17 a17Var, c57 c57Var, m67 m67Var, aa7 aa7Var, b87 b87Var, i27 i27Var, vt6 vt6Var, hw6 hw6Var, sy6 sy6Var, byte[] bArr, boolean z, double d) {
        this.a = i;
        this.b = str;
        this.o = bArr;
        this.c = str2;
        this.d = i2;
        this.e = pointArr;
        this.p = z;
        this.q = d;
        this.f = a17Var;
        this.g = c57Var;
        this.h = m67Var;
        this.i = aa7Var;
        this.j = b87Var;
        this.k = i27Var;
        this.l = vt6Var;
        this.m = hw6Var;
        this.n = sy6Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 2, this.a);
        gb4.n(parcel, 3, this.b, false);
        gb4.n(parcel, 4, this.c, false);
        gb4.j(parcel, 5, this.d);
        gb4.q(parcel, 6, this.e, i, false);
        gb4.m(parcel, 7, this.f, i, false);
        gb4.m(parcel, 8, this.g, i, false);
        gb4.m(parcel, 9, this.h, i, false);
        gb4.m(parcel, 10, this.i, i, false);
        gb4.m(parcel, 11, this.j, i, false);
        gb4.m(parcel, 12, this.k, i, false);
        gb4.m(parcel, 13, this.l, i, false);
        gb4.m(parcel, 14, this.m, i, false);
        gb4.m(parcel, 15, this.n, i, false);
        gb4.e(parcel, 16, this.o, false);
        gb4.c(parcel, 17, this.p);
        gb4.f(parcel, 18, this.q);
        gb4.b(parcel, iA);
    }
}
