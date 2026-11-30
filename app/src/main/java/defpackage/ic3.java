package defpackage;

import java.lang.reflect.Type;
import java.util.AbstractMap$SimpleEntry;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ic3 extends gd3 {
    public final Type c;
    public final Type d;
    public volatile w63 e;
    public volatile w63 f;

    public ic3(Type type, Type type2) {
        super(Map$Entry.class);
        this.c = type;
        this.d = type2;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object object;
        Object object2;
        int iQ2 = xf2Var.Q2();
        if (iQ2 != 2) {
            he2.a(xf2Var.s0("entryCnt must be 2, but " + iQ2));
            return null;
        }
        if (this.c == null) {
            object = xf2Var.w1();
        } else {
            if (this.e == null) {
                this.e = xf2Var.j0(this.c);
            }
            object = this.e.readObject(xf2Var, type, obj, j);
        }
        if (this.d == null) {
            object2 = xf2Var.w1();
        } else {
            if (this.f == null) {
                this.f = xf2Var.j0(this.d);
            }
            object2 = this.f.readObject(xf2Var, type, obj, j);
        }
        return new AbstractMap$SimpleEntry(object, object2);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object object;
        xf2Var.c1();
        Object objW1 = xf2Var.w1();
        xf2Var.T0(':');
        if (this.d == null) {
            object = xf2Var.w1();
        } else {
            if (this.f == null) {
                this.f = xf2Var.j0(this.d);
            }
            object = this.f.readObject(xf2Var, type, obj, j);
        }
        xf2Var.b1();
        xf2Var.Q0();
        return new AbstractMap$SimpleEntry(objW1, object);
    }
}
