package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class st5 extends jr5 implements IInterface {
    public st5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void B(du5 du5Var, nt5 nt5Var) {
        Parcel parcelY = y();
        rs5.c(parcelY, du5Var);
        rs5.d(parcelY, nt5Var);
        z(12, parcelY);
    }
}
