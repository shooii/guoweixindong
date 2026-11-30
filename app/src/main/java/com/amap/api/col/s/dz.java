package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dz extends eb {
    public static int a = 13;
    public static int b = 6;
    private Context e;

    public dz(Context context, eb ebVar) {
        super(ebVar);
        this.e = context;
    }

    private static byte[] a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            cd.a(byteArrayOutputStream, "1.2." + a + "." + b);
            cd.a(byteArrayOutputStream, "Android");
            cd.a(byteArrayOutputStream, bv.r(context));
            cd.a(byteArrayOutputStream, bv.k(context));
            cd.a(byteArrayOutputStream, bv.h(context));
            cd.a(byteArrayOutputStream, Build.MANUFACTURER);
            cd.a(byteArrayOutputStream, Build.MODEL);
            cd.a(byteArrayOutputStream, Build.DEVICE);
            cd.a(byteArrayOutputStream, bv.t(context));
            cd.a(byteArrayOutputStream, br.c(context));
            cd.a(byteArrayOutputStream, br.d(context));
            cd.a(byteArrayOutputStream, br.f(context));
            byteArrayOutputStream.write(new byte[]{0});
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                cs.c(th, "sm", "gh");
            } finally {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
        return byteArray;
    }

    @Override // com.amap.api.col.s.eb
    public final byte[] a(byte[] bArr) {
        byte[] bArrA = a(this.e);
        byte[] bArr2 = new byte[bArrA.length + bArr.length];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArr, 0, bArr2, bArrA.length, bArr.length);
        return bArr2;
    }
}
