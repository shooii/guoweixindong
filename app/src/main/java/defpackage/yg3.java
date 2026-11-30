package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.function.Function;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yg3 extends xh3 {
    public static final yg3 c = new yg3(null);
    public static final byte[] d = wd2.b("[B");
    public static final long e = wq1.a("[B");
    public final Function b;

    public yg3(Function function) {
        this.b = function;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        Function function = this.b;
        byte[] byteArray = function != null ? (byte[]) function.apply(obj) : (byte[]) obj;
        String strG = ig2Var.a.g();
        GZIPOutputStream gZIPOutputStream = null;
        if ("millis".equals(strG)) {
            strG = null;
        }
        if ("gzip".equals(strG) || "gzip,base64".equals(strG)) {
            try {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    gZIPOutputStream = byteArray.length < 512 ? new GZIPOutputStream(byteArrayOutputStream, byteArray.length) : new GZIPOutputStream(byteArrayOutputStream);
                    gZIPOutputStream.write(byteArray);
                    gZIPOutputStream.finish();
                    byteArray = byteArrayOutputStream.toByteArray();
                    h52.a(gZIPOutputStream);
                } catch (IOException e2) {
                    throw new ae2("write gzipBytes error", e2);
                }
            } catch (Throwable th) {
                h52.a(gZIPOutputStream);
                throw th;
            }
        }
        if ("base64".equals(strG) || "gzip,base64".equals(strG) || (ig2Var.U(j) & ig2$b.WriteByteArrayAsBase64.mask) != 0) {
            ig2Var.L0(byteArray);
            return;
        }
        ig2Var.C0();
        for (int i = 0; i < byteArray.length; i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            ig2Var.m1(byteArray[i]);
        }
        ig2Var.e();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.m0(obj, type)) {
            if (obj == byte[].class) {
                ig2Var.b2(d, e);
            } else {
                ig2Var.a2(obj.getClass().getName());
            }
        }
        Function function = this.b;
        ig2Var.N0((function == null || obj == null) ? (byte[]) obj : (byte[]) function.apply(obj));
    }
}
