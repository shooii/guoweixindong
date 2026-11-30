package defpackage;

import java.lang.reflect.Type;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bz1$a implements be3 {
    public final Class b;
    public final String c;
    public final long d;
    public final Function e;
    public byte[] f;

    public bz1$a(Class cls) {
        this.b = cls;
        String strO = c55.o(cls);
        this.c = strO;
        this.d = wq1.a(strO);
        try {
            this.e = ri2.d(cls.getMethod("asMap", null));
        } catch (NoSuchMethodException e) {
            od2.a("create Guava AsMapWriter error", e);
            throw null;
        }
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ig2Var.H0((Map) this.e.apply(obj));
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.n0(obj, type, j)) {
            byte[] bArrB = this.f;
            if (bArrB == null) {
                bArrB = wd2.b(this.c);
                this.f = bArrB;
            }
            ig2Var.b2(bArrB, this.d);
        }
        ig2Var.H0((Map) this.e.apply(obj));
    }
}
