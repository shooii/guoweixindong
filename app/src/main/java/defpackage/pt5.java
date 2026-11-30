package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pt5 extends jr5 implements IInterface {
    public pt5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void B(lt5 lt5Var, ya yaVar) {
        Parcel parcelY = y();
        rs5.d(parcelY, lt5Var);
        rs5.c(parcelY, yaVar);
        z(1, parcelY);
    }

    public final void C(lt5 lt5Var, ya yaVar, yt5 yt5Var) {
        Parcel parcelY = y();
        rs5.d(parcelY, lt5Var);
        rs5.c(parcelY, yaVar);
        rs5.d(parcelY, yt5Var);
        z(2, parcelY);
    }
}
