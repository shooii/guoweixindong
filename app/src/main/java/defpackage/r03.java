package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r03 extends k1 {
    public static final Parcelable$Creator<r03> CREATOR = new gt5();
    public final int a;
    public final boolean b;

    public r03(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public int a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = gb4.a(parcel);
        gb4.j(parcel, 1, a());
        gb4.c(parcel, 2, this.b);
        gb4.b(parcel, iA);
    }

    public r03(int i) {
        this(i, false);
    }
}
