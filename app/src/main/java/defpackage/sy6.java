package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sy6 extends k1 {
    public static final Parcelable$Creator<sy6> CREATOR = new dh7();
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;

    public sy6(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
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
        int iA = gb4.a(parcel);
        gb4.n(parcel, 2, this.a, false);
        gb4.n(parcel, 3, this.b, false);
        gb4.n(parcel, 4, this.c, false);
        gb4.n(parcel, 5, this.d, false);
        gb4.n(parcel, 6, this.e, false);
        gb4.n(parcel, 7, this.f, false);
        gb4.n(parcel, 8, this.g, false);
        gb4.n(parcel, 9, this.h, false);
        gb4.n(parcel, 10, this.i, false);
        gb4.n(parcel, 11, this.j, false);
        gb4.n(parcel, 12, this.k, false);
        gb4.n(parcel, 13, this.l, false);
        gb4.n(parcel, 14, this.m, false);
        gb4.n(parcel, 15, this.n, false);
        gb4.b(parcel, iA);
    }
}
