package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class t36 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        float[] fArrC = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            if (fb4.l(iP) != 1) {
                fb4.u(parcel, iP);
            } else {
                fArrC = fb4.c(parcel, iP);
            }
        }
        fb4.k(parcel, iV);
        return new q36(fArrC);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new q36[i];
    }
}
