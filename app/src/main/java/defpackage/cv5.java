package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable$Creator;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class cv5 implements Parcelable$Creator {
    @Override // android.os.Parcelable$Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iV = fb4.v(parcel);
        Account account = null;
        int iR = 0;
        int iR2 = 0;
        GoogleSignInAccount googleSignInAccount = null;
        while (parcel.dataPosition() < iV) {
            int iP = fb4.p(parcel);
            int iL = fb4.l(iP);
            if (iL == 1) {
                iR = fb4.r(parcel, iP);
            } else if (iL == 2) {
                account = (Account) fb4.e(parcel, iP, Account.CREATOR);
            } else if (iL == 3) {
                iR2 = fb4.r(parcel, iP);
            } else if (iL != 4) {
                fb4.u(parcel, iP);
            } else {
                googleSignInAccount = (GoogleSignInAccount) fb4.e(parcel, iP, GoogleSignInAccount.CREATOR);
            }
        }
        fb4.k(parcel, iV);
        return new av5(iR, account, iR2, googleSignInAccount);
    }

    @Override // android.os.Parcelable$Creator
    public final /* synthetic */ Object[] newArray(int i) {
        return new av5[i];
    }
}
