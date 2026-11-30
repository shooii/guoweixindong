package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class uf7 extends k1 {
    public static final Parcelable$Creator<uf7> CREATOR = new pg7();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;

    public uf7(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = str13;
        this.n = str14;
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
        gb4.n(parcel, 6, this.f, false);
        gb4.n(parcel, 7, this.g, false);
        gb4.n(parcel, 8, this.h, false);
        gb4.n(parcel, 9, this.i, false);
        gb4.n(parcel, 10, this.j, false);
        gb4.n(parcel, 11, this.k, false);
        gb4.n(parcel, 12, this.l, false);
        gb4.n(parcel, 13, this.m, false);
        gb4.n(parcel, 14, this.n, false);
        gb4.b(parcel, iA);
    }
}
