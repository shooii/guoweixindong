package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hw6 extends k1 {
    public static final Parcelable$Creator<hw6> CREATOR = new bg7();
    public s37 a;
    public String b;
    public String c;
    public c57[] d;
    public a17[] e;
    public String[] f;
    public gn6[] g;

    public hw6(s37 s37Var, String str, String str2, c57[] c57VarArr, a17[] a17VarArr, String[] strArr, gn6[] gn6VarArr) {
        this.a = s37Var;
        this.b = str;
        this.c = str2;
        this.d = c57VarArr;
        this.e = a17VarArr;
        this.f = strArr;
        this.g = gn6VarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.m(parcel, 2, this.a, i, false);
        gb4.n(parcel, 3, this.b, false);
        gb4.n(parcel, 4, this.c, false);
        gb4.q(parcel, 5, this.d, i, false);
        gb4.q(parcel, 6, this.e, i, false);
        gb4.o(parcel, 7, this.f, false);
        gb4.q(parcel, 8, this.g, i, false);
        gb4.b(parcel, iA);
    }
}
