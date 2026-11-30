package cn.jiguang.commons.p010l;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.w.a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ai implements IInterface {
    private IBinder a;
    private String c;

    public ai(IBinder iBinder) {
        this.c = "";
        this.a = iBinder;
        this.c = ad.d("+Fc+/S0DV5xukan0E/9N4RvXQpEI8h8+6y3k9NAvwjKewmlEeKVcapnVp59DHSw2ZuSa3pDDty/LQ1R0HbmN4Tu7alH/m3nVMfORBLpozB8=");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    public String d() {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(this.c);
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable th) {
            try {
                a.f("AdvertisingInterface", "getId error: " + th.getMessage());
                string = "";
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
        return string;
    }
}
