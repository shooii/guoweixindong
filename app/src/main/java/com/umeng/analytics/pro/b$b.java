package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class b$b extends Binder implements b {
    static final int a = 1;
    static final int b = 2;
    static final int c = 3;
    static final int d = 4;
    static final int e = 5;
    static final int f = 6;
    static final int g = 7;
    private static final String h = "com.coolpad.deviceidsupport.IDeviceIdManager";

    public b$b() {
        attachInterface(this, h);
    }

    public static b a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(h);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof b)) ? new b$b$a(iBinder) : (b) iInterfaceQueryLocalInterface;
    }

    public static b c() {
        return b$b$a.a;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1598968902) {
            parcel2.writeString(h);
            return true;
        }
        switch (i) {
            case 1:
                parcel.enforceInterface(h);
                String strA = a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strA);
                return true;
            case 2:
                parcel.enforceInterface(h);
                String strB = b(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strB);
                return true;
            case 3:
                parcel.enforceInterface(h);
                String strC = c(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strC);
                return true;
            case 4:
                parcel.enforceInterface(h);
                String strD = d(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strD);
                return true;
            case 5:
                parcel.enforceInterface(h);
                String strE = e(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strE);
                return true;
            case 6:
                parcel.enforceInterface(h);
                boolean zA = a();
                parcel2.writeNoException();
                parcel2.writeInt(zA ? 1 : 0);
                return true;
            case 7:
                parcel.enforceInterface(h);
                String strB2 = b();
                parcel2.writeNoException();
                parcel2.writeString(strB2);
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static boolean a(b bVar) {
        if (b$b$a.a != null || bVar == null) {
            return false;
        }
        b$b$a.a = bVar;
        return true;
    }
}
