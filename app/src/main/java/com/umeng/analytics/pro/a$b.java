package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class a$b extends Binder implements a {
    static final int a = 1;
    static final int b = 2;
    static final int c = 3;
    private static final String d = "com.android.creator.IdsSupplier";

    public a$b() {
        attachInterface(this, d);
    }

    public static a a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(d);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new a$b$a(iBinder) : (a) iInterfaceQueryLocalInterface;
    }

    public static a c() {
        return a$b$a.a;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            parcel.enforceInterface(d);
            boolean zA = a();
            parcel2.writeNoException();
            parcel2.writeInt(zA ? 1 : 0);
            return true;
        }
        if (i == 2) {
            parcel.enforceInterface(d);
            String strA = a(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strA);
            return true;
        }
        if (i != 3) {
            if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            parcel2.writeString(d);
            return true;
        }
        parcel.enforceInterface(d);
        String strB = b();
        parcel2.writeNoException();
        parcel2.writeString(strB);
        return true;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    public static boolean a(a aVar) {
        if (a$b$a.a != null || aVar == null) {
            return false;
        }
        a$b$a.a = aVar;
        return true;
    }
}
