package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class eu$b extends Binder implements eu {
    static final int a = 1;
    private static final String b = "com.zui.deviceidservice.IDeviceidInterface";

    public eu$b() {
        attachInterface(this, b);
    }

    public static eu a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(b);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof eu)) ? new eu$b$a(iBinder) : (eu) iInterfaceQueryLocalInterface;
    }

    public static eu b() {
        return eu$b$a.a;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(b);
            return true;
        }
        parcel.enforceInterface(b);
        String strA = a();
        parcel2.writeNoException();
        parcel2.writeString(strA);
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static boolean a(eu euVar) {
        if (eu$b$a.a != null || euVar == null) {
            return false;
        }
        eu$b$a.a = euVar;
        return true;
    }
}
