package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ty2 extends k1 {
    public static final Parcelable$Creator<ty2> CREATOR = new mu5();
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String g;
    public final int h;
    public final int i;

    public ty2(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, i2);
        gb4.j(parcel, 2, this.b);
        gb4.j(parcel, 3, this.c);
        gb4.l(parcel, 4, this.d);
        gb4.l(parcel, 5, this.e);
        gb4.n(parcel, 6, this.f, false);
        gb4.n(parcel, 7, this.g, false);
        gb4.j(parcel, 8, this.h);
        gb4.j(parcel, 9, this.i);
        gb4.b(parcel, iA);
    }
}
