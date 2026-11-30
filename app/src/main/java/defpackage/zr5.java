package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zr5 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        String strF = null;
        String strF2 = null;
        String strF3 = null;
        String strF4 = null;
        Uri uri = null;
        String strF5 = null;
        String strF6 = null;
        ArrayList arrayListJ = null;
        String strF7 = null;
        String strF8 = null;
        long jS = 0;
        int iR = 0;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            switch (fb4.l(iP)) {
                case 1:
                    iR = fb4.r(parcel, iP);
                    break;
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
                    uri = (Uri) fb4.e(parcel, iP, Uri.CREATOR);
                    break;
                case 7:
                    strF5 = fb4.f(parcel, iP);
                    break;
                case 8:
                    jS = fb4.s(parcel, iP);
                    break;
                case 9:
                    strF6 = fb4.f(parcel, iP);
                    break;
                case 10:
                    arrayListJ = fb4.j(parcel, iP, Scope.CREATOR);
                    break;
                case 11:
                    strF7 = fb4.f(parcel, iP);
                    break;
                case 12:
                    strF8 = fb4.f(parcel, iP);
                    break;
                default:
                    fb4.u(parcel, iP);
                    break;
            }
        }
        fb4.k(parcel, iV);
        return new GoogleSignInAccount(iR, strF, strF2, strF3, strF4, uri, strF5, jS, strF6, arrayListJ, strF7, strF8);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new GoogleSignInAccount[i];
    }
}
