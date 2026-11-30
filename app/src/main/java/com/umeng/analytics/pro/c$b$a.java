package com.umeng.analytics.pro;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$b$a implements c {
    public static c a;
    private IBinder b;

    public c$b$a(IBinder iBinder) {
        this.b = iBinder;
    }

    @Override // com.umeng.analytics.pro.c
    public void a(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDCallBack");
            parcelObtain.writeInt(i);
            parcelObtain.writeLong(j);
            parcelObtain.writeInt(z ? 1 : 0);
            parcelObtain.writeFloat(f);
            parcelObtain.writeDouble(d);
            parcelObtain.writeString(str);
            if (this.b.transact(1, parcelObtain, parcelObtain2, 0) || c$b.a() == null) {
                parcelObtain2.readException();
            } else {
                c$b.a().a(i, j, z, f, d, str);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.b;
    }

    public String a() {
        return "com.hihonor.cloudservice.oaid.IOAIDCallBack";
    }

    @Override // com.umeng.analytics.pro.c
    public void a(int i, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDCallBack");
            parcelObtain.writeInt(i);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.b.transact(2, parcelObtain, parcelObtain2, 0) && c$b.a() != null) {
                c$b.a().a(i, bundle);
            } else {
                parcelObtain2.readException();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
