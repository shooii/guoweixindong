package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qs5 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        ArrayList arrayListJ = null;
        String strF = null;
        boolean zM = false;
        String strF2 = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 1) {
                arrayListJ = fb4.j(parcel, iP, uh1.CREATOR);
            } else if (iL == 2) {
                zM = fb4.m(parcel, iP);
            } else if (iL == 3) {
                strF2 = fb4.f(parcel, iP);
            } else if (iL != 4) {
                fb4.u(parcel, iP);
            } else {
                strF = fb4.f(parcel, iP);
            }
        }
        fb4.k(parcel, iV);
        return new ya(arrayListJ, zM, strF2, strF);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ya[i];
    }
}
