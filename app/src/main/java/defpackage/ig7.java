package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ig7 extends k1 {
    public static final Parcelable$Creator<ig7> CREATOR = new jg7();
    public final int a;
    public final String b;
    public final String c;
    public final byte[] d;
    public final Point[] e;
    public final int f;
    public final vf7 g;
    public final yf7 h;
    public final zf7 i;
    public final hg7 j;
    public final ag7 k;
    public final wf7 l;
    public final sf7 m;
    public final tf7 n;
    public final uf7 o;

    public ig7(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, vf7 vf7Var, yf7 yf7Var, zf7 zf7Var, hg7 hg7Var, ag7 ag7Var, wf7 wf7Var, sf7 sf7Var, tf7 tf7Var, uf7 uf7Var) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = pointArr;
        this.f = i2;
        this.g = vf7Var;
        this.h = yf7Var;
        this.i = zf7Var;
        this.j = hg7Var;
        this.k = ag7Var;
        this.l = wf7Var;
        this.m = sf7Var;
        this.n = tf7Var;
        this.o = uf7Var;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.f;
    }

    public final String c() {
        return this.c;
    }

    public final Point[] d() {
        return this.e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, this.a);
        gb4.n(parcel, 2, this.b, false);
        gb4.n(parcel, 3, this.c, false);
        gb4.e(parcel, 4, this.d, false);
        gb4.q(parcel, 5, this.e, i, false);
        gb4.j(parcel, 6, this.f);
        gb4.m(parcel, 7, this.g, i, false);
        gb4.m(parcel, 8, this.h, i, false);
        gb4.m(parcel, 9, this.i, i, false);
        gb4.m(parcel, 10, this.j, i, false);
        gb4.m(parcel, 11, this.k, i, false);
        gb4.m(parcel, 12, this.l, i, false);
        gb4.m(parcel, 13, this.m, i, false);
        gb4.m(parcel, 14, this.n, i, false);
        gb4.m(parcel, 15, this.o, i, false);
        gb4.b(parcel, iA);
    }
}
