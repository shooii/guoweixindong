package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ba3 extends gd3 {
    public static final ba3 d = new ba3(null);
    public static final long e = wq1.a("[F");
    public final Function c;

    public ba3(Function function) {
        super(float[].class);
        this.c = function;
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        float fFloatValue;
        float[] fArr = new float[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            if (obj == null) {
                fFloatValue = BitmapDescriptorFactory.HUE_RED;
            } else if (obj instanceof Number) {
                fFloatValue = ((Number) obj).floatValue();
            } else {
                Function functionT = ce2.i().t(obj.getClass(), Float.TYPE);
                if (functionT == null) {
                    le2.a("can not cast to float ", obj.getClass());
                    return null;
                }
                fFloatValue = ((Float) functionT.apply(obj)).floatValue();
            }
            fArr[i] = fFloatValue;
            i++;
        }
        Function function = this.c;
        return function != null ? function.apply(fArr) : fArr;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110) && xf2Var.G2() != e) {
            le2.a("not support autoType : ", xf2Var.m0());
            return null;
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        float[] fArr = new float[iQ2];
        for (int i = 0; i < iQ2; i++) {
            fArr[i] = xf2Var.O1();
        }
        Function function = this.c;
        return function != null ? function.apply(fArr) : fArr;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Q1()) {
            return null;
        }
        if (!xf2Var.P0()) {
            if (!xf2Var.F0()) {
                he2.a(xf2Var.s0("TODO"));
                return null;
            }
            String strE2 = xf2Var.E2();
            if (strE2.isEmpty()) {
                return null;
            }
            he2.a(xf2Var.s0("not support input ".concat(strE2)));
            return null;
        }
        float[] fArrCopyOf = new float[16];
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.w0()) {
                he2.a(xf2Var.s0("input end"));
                return null;
            }
            int i2 = i + 1;
            if (i2 - fArrCopyOf.length > 0) {
                int length = fArrCopyOf.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                fArrCopyOf = Arrays.copyOf(fArrCopyOf, i3);
            }
            fArrCopyOf[i] = xf2Var.O1();
            i = i2;
        }
        xf2Var.Q0();
        float[] fArrCopyOf2 = Arrays.copyOf(fArrCopyOf, i);
        Function function = this.c;
        return function != null ? function.apply(fArrCopyOf2) : fArrCopyOf2;
    }
}
