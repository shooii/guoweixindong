package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pq6 extends k1 {
    public static final Parcelable$Creator<pq6> CREATOR = new vd7();
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;

    public pq6(int i, int i2, int i3, int i4, int i5, int i6, boolean z, String str) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = z;
        this.h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 2, this.a);
        gb4.j(parcel, 3, this.b);
        gb4.j(parcel, 4, this.c);
        gb4.j(parcel, 5, this.d);
        gb4.j(parcel, 6, this.e);
        gb4.j(parcel, 7, this.f);
        gb4.c(parcel, 8, this.g);
        gb4.n(parcel, 9, this.h, false);
        gb4.b(parcel, iA);
    }
}
