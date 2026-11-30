package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class p16 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        boolean zM = false;
        l36 l36Var = null;
        q36 q36Var = null;
        boolean zM2 = false;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 1) {
                l36Var = (l36) fb4.e(parcel, iP, l36.CREATOR);
            } else if (iL == 2) {
                q36Var = (q36) fb4.e(parcel, iP, q36.CREATOR);
            } else if (iL == 3) {
                zM = fb4.m(parcel, iP);
            } else if (iL != 4) {
                fb4.u(parcel, iP);
            } else {
                zM2 = fb4.m(parcel, iP);
            }
        }
        fb4.k(parcel, iV);
        return new o16(l36Var, q36Var, zM, zM2);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new o16[i];
    }
}
