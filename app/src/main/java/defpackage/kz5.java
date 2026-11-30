package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kz5 extends k1 {
    public static final Parcelable$Creator<kz5> CREATOR = new e26();
    public final xz5 a;
    public final String b;
    public final String c;
    public final b06[] d;
    public final qz5[] e;
    public final String[] f;
    public final wy5[] g;

    public kz5(xz5 xz5Var, String str, String str2, b06[] b06VarArr, qz5[] qz5VarArr, String[] strArr, wy5[] wy5VarArr) {
        this.a = xz5Var;
        this.b = str;
        this.c = str2;
        this.d = b06VarArr;
        this.e = qz5VarArr;
        this.f = strArr;
        this.g = wy5VarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        xz5 xz5Var = this.a;
        int iA = gb4.a(parcel);
        gb4.m(parcel, 1, xz5Var, i, false);
        gb4.n(parcel, 2, this.b, false);
        gb4.n(parcel, 3, this.c, false);
        gb4.q(parcel, 4, this.d, i, false);
        gb4.q(parcel, 5, this.e, i, false);
        gb4.o(parcel, 6, this.f, false);
        gb4.q(parcel, 7, this.g, i, false);
        gb4.b(parcel, iA);
    }
}
