package cn.jiguang.commons.q;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import cn.jiguang.commons.L.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a implements IInterface {
    private IBinder a;
    private String c = ad.d("NZZdxIY39aBpJdeuRJ0VLp5xPlLZJqfiSSPak26ACVv4Y6EB33Z8c96zLnz4UMIR2tR6ldXn18NaPke3N1cdFQ==");

    public a(IBinder iBinder) {
        this.a = iBinder;
    }

    public String a(Context context) {
        String string = "";
        if (context == null) {
            return "";
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(this.c);
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            string = parcelObtain2.readString();
        } catch (Throwable th) {
            try {
                cn.jiguang.commons.w.a.f("SumsungAdvertisingInterface", "get Ids-o error: " + th.getMessage());
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
        return string;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }
}
