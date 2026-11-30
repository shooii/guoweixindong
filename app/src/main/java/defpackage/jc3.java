package defpackage;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jc3 extends kc3 {
    public jc3(Class cls, Class cls2, long j) {
        super(cls, cls2, null, String.class, j, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r0.X0('\"', 'n', 'u', 'l', 'l', '\"') != false) goto L22;
     */
    @Override // defpackage.kc3, defpackage.w63
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        xf2 xf2Var2;
        Object objPut;
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, j);
        }
        if (!xf2Var.c1()) {
            if (xf2Var.U() != '[') {
                if (!xf2Var.a1()) {
                    xf2Var2 = xf2Var;
                }
                return null;
            }
            xf2Var.N0();
            if (xf2Var.U() == '{') {
                Object object = readObject(xf2Var, String.class, obj, j);
                if (xf2Var.O0()) {
                    xf2Var.Q0();
                    return object;
                }
            }
            he2.a(xf2Var.s0("expect '{', but '['"));
            return null;
        }
        xf2Var2 = xf2Var;
        xf2$c xf2_cB0 = xf2Var2.b0();
        Map map = this.c == HashMap.class ? new HashMap() : (Map) createInstance(xf2_cB0.h() | j);
        long jH = j | xf2_cB0.h();
        int i = 0;
        while (!xf2Var2.b1()) {
            String strJ1 = xf2Var2.J1();
            String strE2 = xf2Var2.E2();
            if ((i != 0 || (xf2$d.SupportAutoType.mask & jH) == 0 || !strJ1.equals(getTypeKey())) && (objPut = map.put(strJ1, strE2)) != null && (xf2$d.DuplicateKeyValueAsArray.mask & jH) != 0) {
                if (objPut instanceof Collection) {
                    ((Collection) objPut).add(strE2);
                    map.put(strJ1, objPut);
                } else {
                    map.put(strJ1, vd2.of(objPut, (Object) strE2));
                }
            }
            i++;
        }
        xf2Var2.T0(',');
        return map;
    }
}
