package com.umeng.analytics.pro;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$b$a implements a {
    public static a a;
    private IBinder b;

    public a$b$a(IBinder iBinder) {
        this.b = iBinder;
    }

    @Override // com.umeng.analytics.pro.a
    public boolean a() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
            if (!this.b.transact(1, parcelObtain, parcelObtain2, 0) && a$b.c() != null) {
                return a$b.c().a();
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

    @Override // com.umeng.analytics.pro.a
    public String b() throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
            if (this.b.transact(3, parcelObtain, parcelObtain2, 0) || a$b.c() == null) {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } else {
                string = a$b.c().b();
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String c() {
        return "com.android.creator.IdsSupplier";
    }

    @Override // com.umeng.analytics.pro.a
    public String a(String str) throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.creator.IdsSupplier");
            parcelObtain.writeString(str);
            if (!this.b.transact(2, parcelObtain, parcelObtain2, 0) && a$b.c() != null) {
                string = a$b.c().a(str);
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
