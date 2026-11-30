package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class i36 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        boolean zM = false;
        boolean zM2 = false;
        boolean zM3 = false;
        float fO = 0.0f;
        byte[] bArrB = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 1) {
                zM = fb4.m(parcel, iP);
            } else if (iL == 2) {
                bArrB = fb4.b(parcel, iP);
            } else if (iL == 3) {
                zM2 = fb4.m(parcel, iP);
            } else if (iL == 4) {
                fO = fb4.o(parcel, iP);
            } else if (iL != 5) {
                fb4.u(parcel, iP);
            } else {
                zM3 = fb4.m(parcel, iP);
            }
        }
        fb4.k(parcel, iV);
        return new f36(zM, bArrB, zM2, fO, zM3);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new f36[i];
    }
}
