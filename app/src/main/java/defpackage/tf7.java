package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tf7 extends k1 {
    public static final Parcelable$Creator<tf7> CREATOR = new og7();
    public final xf7 a;
    public final String b;
    public final String c;
    public final yf7[] d;
    public final vf7[] e;
    public final String[] f;
    public final qf7[] g;

    public tf7(xf7 xf7Var, String str, String str2, yf7[] yf7VarArr, vf7[] vf7VarArr, String[] strArr, qf7[] qf7VarArr) {
        this.a = xf7Var;
        this.b = str;
        this.c = str2;
        this.d = yf7VarArr;
        this.e = vf7VarArr;
        this.f = strArr;
        this.g = qf7VarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.m(parcel, 1, this.a, i, false);
        gb4.n(parcel, 2, this.b, false);
        gb4.n(parcel, 3, this.c, false);
        gb4.q(parcel, 4, this.d, i, false);
        gb4.q(parcel, 5, this.e, i, false);
        gb4.o(parcel, 6, this.f, false);
        gb4.q(parcel, 7, this.g, i, false);
        gb4.b(parcel, iA);
    }
}
