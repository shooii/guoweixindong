package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class na implements be3 {
    public static final byte[] h = wd2.b("left");
    public static final byte[] i = wd2.b("right");
    public final Class b;
    public final String c;
    public final long d;
    public Function e;
    public Function f;
    public byte[] g;

    public na(Class cls) {
        this.b = cls;
        String name = cls.getName();
        this.c = name;
        this.d = wq1.a(name);
    }

    public Object a(Object obj) {
        Class<?> cls = obj.getClass();
        Function function = this.e;
        if (function == null) {
            try {
                Function functionD = ri2.d(cls.getMethod("getLeft", null));
                this.e = functionD;
                function = functionD;
            } catch (NoSuchMethodException e) {
                od2.a("getLeft method not found", e);
                return null;
            }
        }
        return function.apply(obj);
    }

    public Object b(Object obj) {
        Class<?> cls = obj.getClass();
        Function function = this.f;
        if (function == null) {
            try {
                Function functionD = ri2.d(cls.getMethod("getRight", null));
                this.f = functionD;
                function = functionD;
            } catch (NoSuchMethodException e) {
                od2.a("getRight method not found", e);
                return null;
            }
        }
        return function.apply(obj);
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Object objA = a(obj);
        Object objB = b(obj);
        ig2Var.E0();
        if ((ig2Var.U(j) & ig2$b.WritePairAsJavaBean.mask) != 0) {
            ig2Var.B1("left");
            ig2Var.S0();
            ig2Var.J0(objA);
            ig2Var.B1("right");
        } else {
            ig2Var.C1(objA);
        }
        ig2Var.S0();
        ig2Var.J0(objB);
        ig2Var.i();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        if ((ig2Var.U(j) & ig2$b.WriteClassName.mask) != 0) {
            byte[] bArrB = this.g;
            if (bArrB == null) {
                bArrB = wd2.b(this.c);
                this.g = bArrB;
            }
            ig2Var.b2(bArrB, this.d);
        }
        ig2Var.E0();
        Object objA = a(obj);
        Object objB = b(obj);
        ig2Var.E1(h, ma.f);
        ig2Var.J0(objA);
        ig2Var.E1(i, ma.g);
        ig2Var.J0(objB);
        ig2Var.i();
    }
}
