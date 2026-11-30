package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.function.Function;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pa3 extends gd3 {
    public static final pa3 d = new pa3(null);
    public static final long e = wq1.a("[Byte");
    public final String c;

    public pa3(String str) {
        super(Byte[].class);
        this.c = str;
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        Byte[] bArr = new Byte[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            Byte bValueOf = null;
            if (obj != null) {
                if (obj instanceof Number) {
                    bValueOf = Byte.valueOf(((Number) obj).byteValue());
                } else {
                    Function functionT = ce2.i().t(obj.getClass(), Byte.class);
                    if (functionT == null) {
                        le2.a("can not cast to Byte ", obj.getClass());
                        return null;
                    }
                    bValueOf = (Byte) functionT.apply(obj);
                }
            }
            bArr[i] = bValueOf;
            i++;
        }
        return bArr;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110) && xf2Var.G2() != e) {
            le2.a("not support autoType : ", xf2Var.m0());
            return null;
        }
        if (xf2Var.F0() && "hex".equals(this.c)) {
            return xf2Var.P1();
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        Byte[] bArr = new Byte[iQ2];
        for (int i = 0; i < iQ2; i++) {
            Integer numS1 = xf2Var.S1();
            bArr[i] = numS1 == null ? null : Byte.valueOf(numS1.byteValue());
        }
        return bArr;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Q1()) {
            return null;
        }
        int i = 0;
        if (xf2Var.P0()) {
            Byte[] bArr = new Byte[16];
            while (!xf2Var.O0()) {
                if (xf2Var.w0()) {
                    he2.a(xf2Var.s0("input end"));
                    return null;
                }
                int i2 = i + 1;
                if (i2 - bArr.length > 0) {
                    int length = bArr.length;
                    int i3 = length + (length >> 1);
                    if (i3 - i2 < 0) {
                        i3 = i2;
                    }
                    bArr = (Byte[]) Arrays.copyOf(bArr, i3);
                }
                Integer numS1 = xf2Var.S1();
                bArr[i] = numS1 == null ? null : Byte.valueOf(numS1.byteValue());
                i = i2;
            }
            xf2Var.Q0();
            return Arrays.copyOf(bArr, i);
        }
        if (xf2Var.U() == 'x') {
            return xf2Var.D1();
        }
        if (xf2Var.F0()) {
            if ("hex".equals(this.c)) {
                return xf2Var.P1();
            }
            String strE2 = xf2Var.E2();
            if (strE2.isEmpty()) {
                return null;
            }
            if ("base64".equals(this.c)) {
                return Base64.getDecoder().decode(strE2);
            }
            if ("gzip,base64".equals(this.c) || "gzip".equals(this.c)) {
                try {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(Base64.getDecoder().decode(strE2)));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    while (true) {
                        byte[] bArr2 = new byte[DataUtil.SIZE_1K];
                        int i4 = gZIPInputStream.read(bArr2);
                        if (i4 == -1) {
                            return byteArrayOutputStream.toByteArray();
                        }
                        if (i4 > 0) {
                            byteArrayOutputStream.write(bArr2, 0, i4);
                        }
                    }
                } catch (IOException e2) {
                    od2.a(xf2Var.s0("unzip bytes error."), e2);
                    return null;
                }
            }
        }
        he2.a(xf2Var.s0("TODO"));
        return null;
    }
}
