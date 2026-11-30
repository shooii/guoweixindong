package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dw5 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        String strF = null;
        String strF2 = null;
        int iR = 0;
        String strF3 = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 2) {
                iR = fb4.r(parcel, iP);
            } else if (iL == 3) {
                strF = fb4.f(parcel, iP);
            } else if (iL == 4) {
                strF3 = fb4.f(parcel, iP);
            } else if (iL != 5) {
                fb4.u(parcel, iP);
            } else {
                strF2 = fb4.f(parcel, iP);
            }
        }
        fb4.k(parcel, iV);
        return new a17(iR, strF, strF3, strF2);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new a17[i];
    }
}
