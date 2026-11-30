package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class uz5 extends k1 {
    public static final Parcelable$Creator<uz5> CREATOR = new n26();
    public final double a;
    public final double b;

    public uz5(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        double d = this.a;
        int iA = gb4.a(parcel);
        gb4.f(parcel, 1, d);
        gb4.f(parcel, 2, this.b);
        gb4.b(parcel, iA);
    }
}
