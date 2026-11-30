package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sf7 extends k1 {
    public static final Parcelable$Creator<sf7> CREATOR = new ng7();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final rf7 f;
    public final rf7 g;

    public sf7(String str, String str2, String str3, String str4, String str5, rf7 rf7Var, rf7 rf7Var2) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = rf7Var;
        this.g = rf7Var2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.a;
        int iA = gb4.a(parcel);
        gb4.n(parcel, 1, str, false);
        gb4.n(parcel, 2, this.b, false);
        gb4.n(parcel, 3, this.c, false);
        gb4.n(parcel, 4, this.d, false);
        gb4.n(parcel, 5, this.e, false);
        gb4.m(parcel, 6, this.f, i, false);
        gb4.m(parcel, 7, this.g, i, false);
        gb4.b(parcel, iA);
    }
}
