package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p03 extends k1 {
    public static final Parcelable$Creator<p03> CREATOR = new ur5();
    public final PendingIntent a;

    public p03(PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    public PendingIntent a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.m(parcel, 1, a(), i, false);
        gb4.b(parcel, iA);
    }
}
