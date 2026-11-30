package defpackage;

import java.lang.reflect.Type;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class oa3 extends gd3 {
    public static final oa3 d = new oa3(long[].class, null);
    public static final long e = wq1.a("[J");
    public final Function c;

    public oa3(Class cls, Function function) {
        super(cls);
        this.c = function;
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        long jLongValue;
        long[] jArr = new long[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            if (obj == null) {
                jLongValue = 0;
            } else if (obj instanceof Number) {
                jLongValue = ((Number) obj).longValue();
            } else {
                Function functionT = ce2.i().t(obj.getClass(), Long.TYPE);
                if (functionT == null) {
                    le2.a("can not cast to long ", obj.getClass());
                    return null;
                }
                jLongValue = ((Long) functionT.apply(obj)).longValue();
            }
            jArr[i] = jLongValue;
            i++;
        }
        Function function = this.c;
        return function != null ? function.apply(jArr) : jArr;
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Function function;
        long[] jArrW1 = xf2Var.W1();
        return (jArrW1 == null || (function = this.c) == null) ? jArrW1 : function.apply(jArrW1);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Function function;
        long[] jArrW1 = xf2Var.W1();
        return (jArrW1 == null || (function = this.c) == null) ? jArrW1 : function.apply(jArrW1);
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(long j) {
        return super.createInstance(j);
    }
}
