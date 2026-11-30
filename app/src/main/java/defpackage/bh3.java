package defpackage;

import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bh3 extends xh3 {
    public final Class b;
    public final Class c;
    public final long d;

    public bh3(Class cls, Class cls2, long j) {
        this.b = cls;
        this.c = cls2;
        this.d = j;
    }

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

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ig2 ig2Var2;
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Class<?> cls = obj.getClass();
        if (ig2Var.i0(obj) && this.b != cls) {
            ig2Var.a2(c55.o(cls));
        }
        List list = (List) obj;
        int size = list.size();
        ig2Var.D0(size);
        boolean zB0 = ig2Var.b0(ig2$b.WriteEnumUsingToString);
        int i = 0;
        while (i < size) {
            Enum r4 = (Enum) list.get(i);
            Class<?> cls2 = r4.getClass();
            if (cls2 != this.c) {
                ig2Var2 = ig2Var;
                ig2Var.V(cls2).writeJSONB(ig2Var2, r4, null, this.c, this.d | j);
            } else {
                ig2Var2 = ig2Var;
                ig2Var2.S1(zB0 ? r4.toString() : r4.name());
            }
            i++;
            ig2Var = ig2Var2;
        }
        ig2Var.e();
    }
}
