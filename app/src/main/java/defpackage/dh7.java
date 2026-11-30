package defpackage;

import android.os.Parcel;
import android.os.Parcelable$Creator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dh7 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        String strF5 = null;
        String strF6 = null;
        String strF7 = null;
        String strF8 = null;
        String strF9 = null;
        String strF10 = null;
        String strF11 = null;
        String strF12 = null;
        String strF13 = null;
        String strF14 = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 2:
                    strF = fb4.f(parcel, iP);
                    break;
                case 3:
                    strF2 = fb4.f(parcel, iP);
                    break;
                case 4:
                    strF3 = fb4.f(parcel, iP);
                    break;
                case 5:
                    strF4 = fb4.f(parcel, iP);
                    break;
                case 6:
                    strF5 = fb4.f(parcel, iP);
                    break;
                case 7:
                    strF6 = fb4.f(parcel, iP);
                    break;
                case 8:
                    strF7 = fb4.f(parcel, iP);
                    break;
                case 9:
                    strF8 = fb4.f(parcel, iP);
                    break;
                case 10:
                    strF9 = fb4.f(parcel, iP);
                    break;
                case 11:
                    strF10 = fb4.f(parcel, iP);
                    break;
                case 12:
                    strF11 = fb4.f(parcel, iP);
                    break;
                case 13:
                    strF12 = fb4.f(parcel, iP);
                    break;
                case 14:
                    strF13 = fb4.f(parcel, iP);
                    break;
                case 15:
                    strF14 = fb4.f(parcel, iP);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new sy6(strF, strF2, strF3, strF4, strF5, strF6, strF7, strF8, strF9, strF10, strF11, strF12, strF13, strF14);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new sy6[i];
    }
}
