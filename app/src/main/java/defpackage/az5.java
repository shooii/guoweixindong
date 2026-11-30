package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class az5 extends k1 {
    public static final Parcelable$Creator<az5> CREATOR = new fz5();
    public int a;
    public int b;
    public int c;
    public long d;
    public int e;

    public az5(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 2, this.a);
        gb4.j(parcel, 3, this.b);
        gb4.j(parcel, 4, this.c);
        gb4.l(parcel, 5, this.d);
        gb4.j(parcel, 6, this.e);
        gb4.b(parcel, iA);
    }
}
