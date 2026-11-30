package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fw6 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        Bundle bundleA = null;
        ji0 ji0Var = null;
        int iR = 0;
        uh1[] uh1VarArr = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 1) {
                bundleA = fb4.a(parcel, iP);
            } else if (iL == 2) {
                uh1VarArr = (uh1[]) fb4.i(parcel, iP, uh1.CREATOR);
            } else if (iL == 3) {
                iR = fb4.r(parcel, iP);
            } else if (iL != 4) {
                fb4.u(parcel, iP);
            } else {
                ji0Var = (ji0) fb4.e(parcel, iP, ji0.CREATOR);
            }
        }
        fb4.k(parcel, iV);
        return new ut6(bundleA, uh1VarArr, iR, ji0Var);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new ut6[i];
    }
}
