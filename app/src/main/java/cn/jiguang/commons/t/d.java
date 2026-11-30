package cn.jiguang.commons.t;

import android.os.IBinder;
import android.os.Parcel;
import cn.jiguang.commons.L.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d implements e {
    private IBinder a;

    public d(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override // cn.jiguang.commons.t.e
    public String a() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(ad.d("Halo+/ex0XYuOCl75w4mzBmlg/ol+vqLiEURlblgA+0="));
            this.a.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable th) {
            try {
                cn.jiguang.commons.w.a.f("ZTEOAID", "getOAID obtain exception:" + th.getMessage());
                string = null;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
        return string;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.a;
    }

    @Override // cn.jiguang.commons.t.e
    public boolean c() {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        boolean z = false;
        try {
            parcelObtain.writeInterfaceToken(ad.d("Halo+/ex0XYuOCl75w4mzBmlg/ol+vqLiEURlblgA+0="));
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            if (parcelObtain2.readInt() != 0) {
                z = true;
            }
        } catch (Throwable th) {
            try {
                cn.jiguang.commons.w.a.f("ZTEOAID", "isSupported obtain exception:" + th.getMessage());
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
        return z;
    }
}
