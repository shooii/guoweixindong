package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.bluetrum.utils.BluetoothUtils;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ds {
    private Context a;
    private String b;
    private String c;
    private String d;
    private String e;

    public ds(Context context, String str, String str2, String str3) throws bq {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new bq("无效的参数 - IllegalArgumentException");
        }
        this.a = context.getApplicationContext();
        this.c = str;
        this.d = str2;
        this.b = str3;
    }

    private byte[] b(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        byte[] bArrA = cd.a(this.e);
        return bArrA == null ? new byte[]{0, 0} : cd.a(bArrA.length);
    }

    public final byte[] a() {
        int iCurrentTimeMillis = 0;
        byte[] byteArray = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    cd.a(byteArrayOutputStream2, this.c);
                    cd.a(byteArrayOutputStream2, this.d);
                    cd.a(byteArrayOutputStream2, this.b);
                    cd.a(byteArrayOutputStream2, String.valueOf(bv.n(this.a)));
                    try {
                        iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                    }
                    byteArrayOutputStream2.write(a(iCurrentTimeMillis));
                    byteArrayOutputStream2.write(b(this.e));
                    byteArrayOutputStream2.write(cd.a(this.e));
                    byteArray = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        cs.c(th, "se", "tds");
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

    private static byte[] a(int i) {
        return new byte[]{(byte) ((i >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), (byte) ((i >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), (byte) ((i >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA), (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA)};
    }

    public final void a(String str) throws bq {
        if (!TextUtils.isEmpty(str) && str.length() <= 65536) {
            this.e = str;
            return;
        }
        throw new bq("无效的参数 - IllegalArgumentException");
    }
}
