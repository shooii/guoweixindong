package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class q36 extends k1 {
    public static final Parcelable$Creator<q36> CREATOR = new t36();
    public final float[] a;

    public q36(float[] fArr) {
        this.a = fArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        float[] fArr = this.a;
        int iA = gb4.a(parcel);
        gb4.h(parcel, 1, fArr, false);
        gb4.b(parcel, iA);
    }
}
