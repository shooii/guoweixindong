package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s16 extends k1 {
    public static final Parcelable$Creator<s16> CREATOR = new v16();
    public final f36 a;

    public s16(f36 f36Var) {
        this.a = f36Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        f36 f36Var = this.a;
        int iA = gb4.a(parcel);
        gb4.m(parcel, 1, f36Var, i, false);
        gb4.b(parcel, iA);
    }
}
