package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a52 extends Binder implements b52 {
    public static b52 a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("cn.asus.push.IAIDLInvoke");
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b52)) ? new wl5(iBinder) : (b52) iInterfaceQueryLocalInterface;
    }

    public static b52 y() {
        return wl5.b;
    }
}
