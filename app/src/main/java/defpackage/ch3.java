package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ch3 extends xh3 {
    public static final ch3 b = new ch3();

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        List list = (List) obj;
        ig2Var.C0();
        for (int i = 0; i < list.size(); i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            String str = (String) list.get(i);
            if (str == null) {
                ig2Var.G1();
            } else {
                ig2Var.S1(str);
            }
        }
        ig2Var.e();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Class<List> cls;
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        if (type == c55.k) {
            cls = List.class;
        } else if (type instanceof Class) {
            cls = (Class) type;
        } else if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                cls = (Class) rawType;
            } else {
                cls = null;
            }
        } else {
            cls = null;
        }
        Class<?> cls2 = obj.getClass();
        if (cls2 != ArrayList.class && ig2Var.l0(obj, cls, j)) {
            if (cls2 == ah3.l) {
                cls2 = ArrayList.class;
            }
            ig2Var.a2(c55.o(cls2));
        }
        ig2Var.T1((List) obj);
    }
}
