package defpackage;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rb3 implements w63 {
    public final Class b;
    public final Class c;
    public final long d;

    public rb3(Class cls, Class cls2) {
        this.b = cls;
        this.c = cls2;
        this.d = wq1.a(c55.o(cls2));
    }

    @Override // defpackage.w63
    public Object createInstance(long j) {
        Class cls = this.c;
        if (cls == ArrayList.class) {
            return new ArrayList();
        }
        if (cls == LinkedList.class) {
            return new LinkedList();
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            le2.a("create list error, type ", this.c);
            return null;
        }
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Collection vd2Var;
        Function buildFunction;
        if (xf2Var.Z0()) {
            return null;
        }
        Class objectClass = this.b;
        w63 w63VarT = xf2Var.T(objectClass, this.d, j);
        if (w63VarT != null) {
            objectClass = w63VarT.getObjectClass();
        }
        if (objectClass == ArrayList.class) {
            vd2Var = new ArrayList();
        } else if (objectClass == vd2.class) {
            vd2Var = new vd2();
        } else {
            vd2Var = (objectClass == null || objectClass == this.b) ? (Collection) createInstance(xf2Var.b0().h() | j) : (Collection) w63VarT.createInstance(j);
        }
        int iQ2 = xf2Var.Q2();
        for (int i = 0; i < iQ2; i++) {
            vd2Var.add(xf2Var.U1());
        }
        return (w63VarT == null || (buildFunction = w63VarT.getBuildFunction()) == null) ? vd2Var : (Collection) buildFunction.apply(vd2Var);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, 0L);
        }
        if (xf2Var.Q1()) {
            return null;
        }
        if (xf2Var.F0()) {
            Collection collection = (Collection) createInstance(xf2Var.b0().h() | j);
            String strE2 = xf2Var.E2();
            if (strE2.indexOf(44) != -1) {
                for (String str : strE2.split(",")) {
                    collection.add(Long.valueOf(Long.parseLong(str)));
                }
            } else {
                collection.add(Long.valueOf(Long.parseLong(strE2)));
            }
            xf2Var.Q0();
            return collection;
        }
        boolean zD1 = xf2Var.d1();
        if (xf2Var.U() != '[') {
            he2.a(xf2Var.s0("format error"));
            return null;
        }
        xf2Var.N0();
        Collection linkedHashSet = (zD1 && this.c == Collection.class) ? new LinkedHashSet() : (Collection) createInstance(j | xf2Var.b0().h());
        while (!xf2Var.w0()) {
            if (xf2Var.O0()) {
                xf2Var.Q0();
                return linkedHashSet;
            }
            linkedHashSet.add(xf2Var.U1());
        }
        he2.a(xf2Var.s0("illegal input error"));
        return null;
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        Collection collection2 = (Collection) createInstance(0L);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            collection2.add(c55.a0(it.next()));
        }
        return collection2;
    }
}
