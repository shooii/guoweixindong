package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vt6 extends k1 {
    public static final Parcelable$Creator<vt6> CREATOR = new df7();
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public pq6 f;
    public pq6 g;

    public vt6(String str, String str2, String str3, String str4, String str5, pq6 pq6Var, pq6 pq6Var2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = pq6Var;
        this.g = pq6Var2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.n(parcel, 2, this.a, false);
        gb4.n(parcel, 3, this.b, false);
        gb4.n(parcel, 4, this.c, false);
        gb4.n(parcel, 5, this.d, false);
        gb4.n(parcel, 6, this.e, false);
        gb4.m(parcel, 7, this.f, i, false);
        gb4.m(parcel, 8, this.g, i, false);
        gb4.b(parcel, iA);
    }
}
