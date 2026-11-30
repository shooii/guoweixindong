package cn.jiguang.commons.p;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.text.TextUtils;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.k;
import cn.jiguang.commons.L.t;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a implements IInterface {
    private IBinder a;
    private String c;
    private String d = ad.d("bFWKQsRzI9d+ktdqxw44MA==");
    private String e = ad.d("vWw3rdN6/HN94yy83HO8Lw==");
    private String f = ad.d("Ha7IUc4OlbRIQFpw3FJeZw==");
    private String g = ad.d("qFFOesfckPwVmbfqzGl5oBCLe9WD17E04n+Ic7C9fCw=");

    public a(IBinder iBinder) {
        this.a = iBinder;
    }

    private String a(String str, String str2, String str3) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(this.g);
            parcelObtain.writeString(str);
            parcelObtain.writeString(str2);
            parcelObtain.writeString(str3);
            this.a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return string;
        } catch (Throwable th) {
            try {
                cn.jiguang.commons.w.a.f("OppoAdvertisingInterface", "getIdByType error: " + th.getMessage());
                return "";
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    private String c(Context context) {
        if (TextUtils.isEmpty(this.c)) {
            PackageInfo packageInfoA = t.a();
            if (packageInfoA == null) {
                cn.jiguang.commons.w.a.f("OppoAdvertisingInterface", "package get sign failed");
                return this.c;
            }
            Signature[] signatureArr = packageInfoA.signatures;
            if (signatureArr != null && signatureArr.length > 0) {
                try {
                    this.c = k.h(signatureArr[0].toByteArray());
                } catch (Throwable th) {
                    cn.jiguang.commons.w.a.f("OppoAdvertisingInterface", "package sign error: " + th.getMessage());
                }
            }
        }
        return this.c;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    public String a(Context context) {
        return context == null ? "" : a(context.getPackageName(), c(context), this.d);
    }
}
