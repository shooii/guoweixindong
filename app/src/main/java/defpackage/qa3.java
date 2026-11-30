package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qa3 extends gd3 {
    public static final qa3 f = new qa3(null);
    public static final long g = wq1.a("[B");
    public final String c;
    public final Function d;
    public final long e;

    public qa3(Function function, String str) {
        super(byte[].class);
        this.c = str;
        this.e = "base64".equals(str) ? xf2$d.Base64StringAsByteArray.mask : 0L;
        this.d = function;
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        byte bByteValue;
        byte[] bArr = new byte[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            if (obj == null) {
                bByteValue = 0;
            } else if (obj instanceof Number) {
                bByteValue = ((Number) obj).byteValue();
            } else {
                Function functionT = ce2.i().t(obj.getClass(), Byte.TYPE);
                if (functionT == null) {
                    le2.a("can not cast to byte ", obj.getClass());
                    return null;
                }
                bByteValue = ((Byte) functionT.apply(obj)).byteValue();
            }
            bArr[i] = bByteValue;
            i++;
        }
        Function function = this.d;
        return function != null ? function.apply(bArr) : bArr;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        byte[] bArrDecode;
        if (xf2Var.S0((byte) -110)) {
            long jG2 = xf2Var.G2();
            if (jG2 != g && jG2 != pa3.e) {
                le2.a("not support autoType : ", xf2Var.m0());
                return null;
            }
        }
        if (xf2Var.u0()) {
            bArrDecode = xf2Var.D1();
        } else if (xf2Var.F0()) {
            bArrDecode = Base64.getDecoder().decode(xf2Var.E2());
        } else {
            int iQ2 = xf2Var.Q2();
            if (iQ2 == -1) {
                return null;
            }
            byte[] bArr = new byte[iQ2];
            for (int i = 0; i < iQ2; i++) {
                bArr[i] = (byte) xf2Var.T1();
            }
            bArrDecode = bArr;
        }
        Function function = this.d;
        return function != null ? function.apply(bArrDecode) : bArrDecode;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        byte[] bArrD1;
        if (xf2Var.Q1()) {
            return null;
        }
        if (!xf2Var.P0()) {
            if (!xf2Var.F0()) {
                he2.a(xf2Var.s0("TODO"));
                return null;
            }
            if ((xf2Var.Y(this.e | j) & xf2$d.Base64StringAsByteArray.mask) != 0) {
                bArrD1 = Base64.getDecoder().decode(xf2Var.E2());
            } else {
                bArrD1 = xf2Var.D1();
            }
            Function function = this.d;
            return function != null ? function.apply(bArrD1) : bArrD1;
        }
        byte[] bArrCopyOf = new byte[16];
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.w0()) {
                he2.a(xf2Var.s0("input end"));
                return null;
            }
            int i2 = i + 1;
            if (i2 - bArrCopyOf.length > 0) {
                int length = bArrCopyOf.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i3);
            }
            bArrCopyOf[i] = (byte) xf2Var.T1();
            i = i2;
        }
        xf2Var.Q0();
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, i);
        Function function2 = this.d;
        return function2 != null ? function2.apply(bArrCopyOf2) : bArrCopyOf2;
    }

    public qa3(String str) {
        super(byte[].class);
        this.c = str;
        this.d = null;
        this.e = 0L;
    }
}
