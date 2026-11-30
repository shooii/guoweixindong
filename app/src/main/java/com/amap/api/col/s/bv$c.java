package com.amap.api.col.s;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import com.bluetrum.devicemanager.cmd.Command;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bv$c implements ServiceConnection {
    private static String a;
    private Context b;
    private int c;

    public bv$c(Context context, int i) {
        this.b = context;
        this.c = i;
    }

    private String a() {
        try {
            if (!TextUtils.isEmpty(a)) {
                return a;
            }
            byte[] bArrDigest = MessageDigest.getInstance(cd.c("IU0hBMQ")).digest(this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 64).signatures[0].toByteArray());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                stringBuffer.append(Integer.toHexString((b & Command.INFO_MAX_PACKET_SIZE) | 256).substring(1, 3));
            }
            String string = stringBuffer.toString();
            if (!TextUtils.isEmpty(string)) {
                a = string;
            }
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            int i = this.c;
            if (i == 2) {
                parcelObtain.writeInterfaceToken(cd.c("UY29tLnVvZGlzLm9wZW5kZXZpY2UuYWlkbC5PcGVuRGV2aWNlSWRlbnRpZmllclNlcnZpY2U"));
            } else {
                if (i != 4) {
                    if (i == 5) {
                        parcelObtain.writeInterfaceToken(cd.c("KY29tLmhleXRhcC5vcGVuaWQuSU9wZW5JRA"));
                        parcelObtain.writeString(this.b.getPackageName());
                        parcelObtain.writeString(a());
                        parcelObtain.writeString(cd.c("IT1VJRA"));
                    }
                }
                parcelObtain.writeInterfaceToken(cd.c("UY29tLnNhbXN1bmcuYW5kcm9pZC5kZXZpY2VpZHNlcnZpY2UuSURldmljZUlkU2VydmljZQ"));
            }
            iBinder.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            bv.a(parcelObtain2.readString());
        } catch (Throwable th) {
            try {
                cp.a(th, "oac", String.valueOf(this.c));
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
    }
}
