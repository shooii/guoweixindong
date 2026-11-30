package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v16 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        f36 f36Var = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            if (fb4.l(iP) != 1) {
                fb4.u(parcel, iP);
            } else {
                f36Var = (f36) fb4.e(parcel, iP, f36.CREATOR);
            }
        }
        fb4.k(parcel, iV);
        return new s16(f36Var);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new s16[i];
    }
}
