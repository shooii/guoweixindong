package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class k06 extends k1 {
    public static final Parcelable$Creator<k06> CREATOR = new n06();
    public final int a;
    public final String b;
    public final String c;
    public final byte[] d;
    public final Point[] e;
    public final int f;
    public final qz5 g;
    public final b06 h;
    public final c06 i;
    public final h06 j;
    public final g06 k;
    public final uz5 l;
    public final gz5 m;
    public final kz5 n;
    public final nz5 o;

    public k06(int i, String str, String str2, byte[] bArr, Point[] pointArr, int i2, qz5 qz5Var, b06 b06Var, c06 c06Var, h06 h06Var, g06 g06Var, uz5 uz5Var, gz5 gz5Var, kz5 kz5Var, nz5 nz5Var) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = bArr;
        this.e = pointArr;
        this.f = i2;
        this.g = qz5Var;
        this.h = b06Var;
        this.i = c06Var;
        this.j = h06Var;
        this.k = g06Var;
        this.l = uz5Var;
        this.m = gz5Var;
        this.n = kz5Var;
        this.o = nz5Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, i2);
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
