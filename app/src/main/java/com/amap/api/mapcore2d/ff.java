package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.bluetrum.utils.BluetoothUtils;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ff {
    private Context a;
    private String b;
    private String c;
    private String d;
    private String e;

    public ff(Context context, String str, String str2, String str3) throws cp {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new cp("无效的参数 - IllegalArgumentException");
        }
        this.a = context.getApplicationContext();
        this.c = str;
        this.d = str2;
        this.b = str3;
    }

    public byte[] a() {
        int iCurrentTimeMillis = 0;
        byte[] byteArray = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    db.a(byteArrayOutputStream2, this.c);
                    db.a(byteArrayOutputStream2, this.d);
                    db.a(byteArrayOutputStream2, this.b);
                    db.a(byteArrayOutputStream2, String.valueOf(cu.r(this.a)));
                    try {
                        iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                    }
                    byteArrayOutputStream2.write(a(iCurrentTimeMillis));
                    byteArrayOutputStream2.write(b(this.e));
                    byteArrayOutputStream2.write(db.a(this.e));
                    byteArray = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        Cdo.c(th, "se", "tds");
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return byteArray;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        return byteArray;
    }

    public byte[] b(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        byte[] bArrA = db.a(this.e);
        if (bArrA == null) {
            return new byte[]{0, 0};
        }
        int length = bArrA.length;
        return new byte[]{(byte) (length / 256), (byte) (length % 256)};
    }

    public byte[] a(int i) {
        return new byte[]{(byte) ((i >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), (byte) ((i >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), (byte) ((i >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)};
    }

    public void a(String str) throws cp {
        if (!TextUtils.isEmpty(str) && str.length() <= 65536) {
            this.e = str;
            return;
        }
        throw new cp("无效的参数 - IllegalArgumentException");
    }
}
