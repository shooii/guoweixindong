package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wl5 implements b52 {
    public static b52 b;
    public IBinder a;

    public wl5(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.a;
    }

    @Override // defpackage.b52
    public final void j(bn0 bn0Var, z42 z42Var) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("cn.asus.push.IAIDLInvoke");
            if (bn0Var != null) {
                parcelObtain.writeInt(1);
                bn0Var.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeStrongBinder(z42Var != null ? z42Var.asBinder() : null);
            if (this.a.transact(2, parcelObtain, null, 1) || a52.y() == null) {
                return;
            }
            a52.y().j(bn0Var, z42Var);
        } finally {
            parcelObtain.recycle();
        }
    }
}
