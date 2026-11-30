package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fg3 extends xh3 {
    public static final fg3 d = new fg3();
    public static final byte[] e = wd2.b(c55.o(LinkedHashSet.class));
    public static final long f = wq1.a(c55.o(LinkedHashSet.class));
    public static final byte[] g = wd2.b(c55.o(TreeSet.class));
    public static final long h = wq1.a(c55.o(TreeSet.class));
    public Type b;
    public long c;

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.d) {
            writeJSONB(ig2Var, obj, obj2, type, j);
            return;
        }
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        if (obj instanceof Set) {
            long jU = ig2Var.U(this.c | j);
            if (ig2Var.j0(obj, jU) && (jU & ig2$b.NotWriteSetClassName.mask) == 0) {
                ig2Var.L1("Set");
            }
        }
        ig2Var.C0();
        Class<?> cls = null;
        int i = 0;
        be3 be3VarV = null;
        for (Object obj3 : (Iterable) obj) {
            if (i != 0) {
                ig2Var.T0();
            }
            if (obj3 == null) {
                ig2Var.G1();
                i++;
            } else {
                Class<?> cls2 = obj3.getClass();
                if (cls2 != cls) {
                    be3VarV = ig2Var.V(cls2);
                    cls = cls2;
                }
                be3 be3Var = be3VarV;
                be3Var.write(ig2Var, obj3, Integer.valueOf(i), this.b, this.c);
                i++;
                be3VarV = be3Var;
            }
        }
        ig2Var.e();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Class cls;
        Type type2;
        be3 be3Var;
        String strY0;
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Class<?> cls2 = null;
        if (type instanceof Class) {
            cls = (Class) type;
            type2 = null;
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type type3 = actualTypeArguments.length == 1 ? actualTypeArguments[0] : null;
            Type rawType = parameterizedType.getRawType();
            cls = rawType instanceof Class ? (Class) rawType : null;
            type2 = type3;
        } else {
            cls = null;
            type2 = null;
        }
        Collection collection = (Collection) obj;
        Class<?> cls3 = obj.getClass();
        boolean zK0 = ig2Var.k0(obj, cls);
        if (zK0 && ((cls == Set.class && cls3 == HashSet.class) || (type == Collection.class && cls3 == ArrayList.class))) {
            zK0 = false;
        }
        if (zK0) {
            if (cls3 == LinkedHashSet.class) {
                ig2Var.b2(e, f);
            } else if (cls3 == TreeSet.class) {
                ig2Var.b2(g, h);
            } else {
                ig2Var.a2(c55.o(cls3));
            }
        }
        boolean zD0 = ig2Var.d0();
        if (collection.size() > 1 && !(collection instanceof SortedSet) && !(collection instanceof LinkedHashSet)) {
            zD0 = false;
        }
        ig2Var.D0(collection.size());
        be3 be3VarV = null;
        int i = 0;
        for (Object obj3 : collection) {
            if (obj3 == null) {
                ig2Var.G1();
            } else {
                Class<?> cls4 = obj3.getClass();
                if (cls4 != cls2) {
                    be3VarV = ig2Var.V(cls4);
                    cls2 = cls4;
                }
                boolean z = zD0 && !yh3.n(cls4);
                if (!z || (strY0 = ig2Var.y0(i, obj3)) == null) {
                    be3Var = be3VarV;
                    be3Var.writeJSONB(ig2Var, obj3, Integer.valueOf(i), type2, j);
                    if (z) {
                        ig2Var.w0(obj3);
                    }
                } else {
                    ig2Var.P1(strY0);
                    ig2Var.w0(obj3);
                    be3Var = be3VarV;
                }
                be3VarV = be3Var;
            }
            i++;
        }
    }
}
