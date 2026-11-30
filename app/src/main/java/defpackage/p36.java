package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class p36 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        int iR = 0;
        float[] fArrC = null;
        boolean zM = false;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 1) {
                fArrC = fb4.c(parcel, iP);
            } else if (iL == 2) {
                iR = fb4.r(parcel, iP);
            } else if (iL != 3) {
                fb4.u(parcel, iP);
            } else {
                zM = fb4.m(parcel, iP);
            }
        }
        fb4.k(parcel, iV);
        return new l36(fArrC, iR, zM);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new l36[i];
    }
}
