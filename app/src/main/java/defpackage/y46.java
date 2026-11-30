package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class y46 extends k1 {
    public static final Parcelable$Creator<y46> CREATOR = new b56();
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public y46(int i, int i2, int i3, int i4, long j) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    public final int a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, this.a);
        gb4.j(parcel, 2, this.b);
        gb4.j(parcel, 3, this.c);
        gb4.j(parcel, 4, this.d);
        gb4.l(parcel, 5, this.e);
        gb4.b(parcel, iA);
    }
}
