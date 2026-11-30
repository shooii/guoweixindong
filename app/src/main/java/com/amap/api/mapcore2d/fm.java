package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fm extends fo {
    public static int a = 13;
    public static int b = 6;
    private Context e;

    public fm(Context context, fo foVar) {
        super(foVar);
        this.e = context;
    }

    private byte[] a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            db.a(byteArrayOutputStream, "1.2." + a + "." + b);
            db.a(byteArrayOutputStream, "Android");
            db.a(byteArrayOutputStream, cu.v(context));
            db.a(byteArrayOutputStream, cu.m(context));
            db.a(byteArrayOutputStream, cu.h(context));
            db.a(byteArrayOutputStream, Build.MANUFACTURER);
            db.a(byteArrayOutputStream, Build.MODEL);
            db.a(byteArrayOutputStream, Build.DEVICE);
            db.a(byteArrayOutputStream, cu.x(context));
            db.a(byteArrayOutputStream, cq.c(context));
            db.a(byteArrayOutputStream, cq.d(context));
            db.a(byteArrayOutputStream, cq.f(context));
            byteArrayOutputStream.write(new byte[]{0});
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                Cdo.c(th, "sm", "gh");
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

    @Override // com.amap.api.mapcore2d.fo
    public byte[] a(byte[] bArr) {
        byte[] bArrA = a(this.e);
        byte[] bArr2 = new byte[bArrA.length + bArr.length];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArr, 0, bArr2, bArrA.length, bArr.length);
        return bArr2;
    }
}
