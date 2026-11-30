package com.umeng.analytics.pro;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$b$a implements b {
    public static b a;
    private IBinder b;

    public b$b$a(IBinder iBinder) {
        this.b = iBinder;
    }

    @Override // com.umeng.analytics.pro.b
    public boolean a() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            if (!this.b.transact(6, parcelObtain, parcelObtain2, 0) && b$b.c() != null) {
                return b$b.c().a();
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.b;
    }

    @Override // com.umeng.analytics.pro.b
    public String b(String str) throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            parcelObtain.writeString(str);
            if (this.b.transact(2, parcelObtain, parcelObtain2, 0) || b$b.c() == null) {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } else {
                string = b$b.c().b(str);
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.umeng.analytics.pro.b
    public String c(String str) throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            parcelObtain.writeString(str);
            if (this.b.transact(3, parcelObtain, parcelObtain2, 0) || b$b.c() == null) {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } else {
                string = b$b.c().c(str);
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.umeng.analytics.pro.b
    public String d(String str) throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            parcelObtain.writeString(str);
            if (this.b.transact(4, parcelObtain, parcelObtain2, 0) || b$b.c() == null) {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } else {
                string = b$b.c().d(str);
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.umeng.analytics.pro.b
    public String e(String str) throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            parcelObtain.writeString(str);
            if (this.b.transact(5, parcelObtain, parcelObtain2, 0) || b$b.c() == null) {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } else {
                string = b$b.c().e(str);
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.umeng.analytics.pro.b
    public String b() throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            if (!this.b.transact(7, parcelObtain, parcelObtain2, 0) && b$b.c() != null) {
                string = b$b.c().b();
            } else {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String c() {
        return "com.coolpad.deviceidsupport.IDeviceIdManager";
    }

    @Override // com.umeng.analytics.pro.b
    public String a(String str) throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.coolpad.deviceidsupport.IDeviceIdManager");
            parcelObtain.writeString(str);
            if (!this.b.transact(1, parcelObtain, parcelObtain2, 0) && b$b.c() != null) {
                string = b$b.c().a(str);
            } else {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
