package defpackage;

import android.content.Context;
import android.os.Build;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class yl5 extends am5 {
    public static int d = 13;
    public static int e = 6;
    public Context c;

    public yl5(Context context, am5 am5Var) {
        super(am5Var);
        this.c = context;
    }

    public static byte[] d(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            fr5.k(byteArrayOutputStream, "1.2." + d + "." + e);
            fr5.k(byteArrayOutputStream, AnalyticsConstants.SDK_TYPE);
            fr5.k(byteArrayOutputStream, wq5.N());
            fr5.k(byteArrayOutputStream, wq5.G());
            fr5.k(byteArrayOutputStream, wq5.D(context));
            fr5.k(byteArrayOutputStream, Build.MANUFACTURER);
            fr5.k(byteArrayOutputStream, Build.MODEL);
            fr5.k(byteArrayOutputStream, Build.DEVICE);
            fr5.k(byteArrayOutputStream, wq5.R());
            fr5.k(byteArrayOutputStream, tq5.g(context));
            fr5.k(byteArrayOutputStream, tq5.h(context));
            fr5.k(byteArrayOutputStream, tq5.j(context));
            byteArrayOutputStream.write(new byte[]{0});
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            try {
                ak5.l(th, "sm", "gh");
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

    @Override // defpackage.am5
    public final byte[] b(byte[] bArr) {
        byte[] bArrD = d(this.c);
        byte[] bArr2 = new byte[bArrD.length + bArr.length];
        System.arraycopy(bArrD, 0, bArr2, 0, bArrD.length);
        System.arraycopy(bArr, 0, bArr2, bArrD.length, bArr.length);
        return bArr2;
    }
}
