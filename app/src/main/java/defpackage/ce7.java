package defpackage;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ce7 extends wv5 implements c52 {
    public ce7(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // defpackage.c52
    public final Account zzb() {
        Parcel parcelA = a(2, y());
        Account account = (Account) k46.a(parcelA, Account.CREATOR);
        parcelA.recycle();
        return account;
    }
}
