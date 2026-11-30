package com.umeng.analytics.pro;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d$b$a implements d {
    public static d a;
    private IBinder b;

    public d$b$a(IBinder iBinder) {
        this.b = iBinder;
    }

    @Override // com.umeng.analytics.pro.d
    public void a(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
            parcelObtain.writeInt(i);
            parcelObtain.writeLong(j);
            parcelObtain.writeInt(z ? 1 : 0);
            parcelObtain.writeFloat(f);
            parcelObtain.writeDouble(d);
            parcelObtain.writeString(str);
            if (this.b.transact(1, parcelObtain, parcelObtain2, 0) || d$b.a() == null) {
                parcelObtain2.readException();
            } else {
                d$b.a().a(i, j, z, f, d, str);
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

    @Override // com.umeng.analytics.pro.d
    public void b(c cVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
            parcelObtain.writeStrongBinder(cVar != null ? cVar.asBinder() : null);
            if (this.b.transact(3, parcelObtain, parcelObtain2, 0) || d$b.a() == null) {
                parcelObtain2.readException();
            } else {
                d$b.a().b(cVar);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String a() {
        return "com.hihonor.cloudservice.oaid.IOAIDService";
    }

    @Override // com.umeng.analytics.pro.d
    public void a(c cVar) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.hihonor.cloudservice.oaid.IOAIDService");
            parcelObtain.writeStrongBinder(cVar != null ? cVar.asBinder() : null);
            if (!this.b.transact(2, parcelObtain, parcelObtain2, 0) && d$b.a() != null) {
                d$b.a().a(cVar);
            } else {
                parcelObtain2.readException();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
