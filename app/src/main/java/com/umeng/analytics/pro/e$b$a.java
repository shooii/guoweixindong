package com.umeng.analytics.pro;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$b$a implements e {
    public static e a;
    private IBinder b;

    public e$b$a(IBinder iBinder) {
        this.b = iBinder;
    }

    @Override // com.umeng.analytics.pro.e
    public String a(String str) throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
            parcelObtain.writeString(str);
            if (this.b.transact(2, parcelObtain, parcelObtain2, 0) || e$b.b() == null) {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } else {
                string = e$b.b().a(str);
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.b;
    }

    @Override // com.umeng.analytics.pro.e
    public String b(String str) throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
            parcelObtain.writeString(str);
            if (this.b.transact(3, parcelObtain, parcelObtain2, 0) || e$b.b() == null) {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } else {
                string = e$b.b().b(str);
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.umeng.analytics.pro.e
    public String a() throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.samsung.android.deviceidservice.IDeviceIdService");
            if (!this.b.transact(1, parcelObtain, parcelObtain2, 0) && e$b.b() != null) {
                string = e$b.b().a();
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

    public String b() {
        return "com.samsung.android.deviceidservice.IDeviceIdService";
    }
}
