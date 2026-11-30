package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vt5 extends k1 {
    public static final Parcelable$Creator<vt5> CREATOR = new zt5();
    public final List a;
    public final String b;

    public vt5(List list, String str) {
        this.a = list;
        this.b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        List list = this.a;
        int iA = gb4.a(parcel);
        gb4.p(parcel, 1, list, false);
        gb4.n(parcel, 2, this.b, false);
        gb4.b(parcel, iA);
    }
}
