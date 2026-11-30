package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ml1 extends tl1 {
    public final long y;
    public final long z;

    public ml1(String str, Type type, Class cls, Type type2, Class cls2, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i, j, str2, locale, obj, eg2Var, method, field, biConsumer);
        this.t = type2;
        this.u = cls2;
        this.z = cls2 == null ? 0L : wq1.a(cls2.getName());
        this.y = cls != null ? wq1.a(c55.o(cls)) : 0L;
        if (str2 == null || type2 != Date.class) {
            return;
        }
        this.v = new s93(str2, locale);
    }

    public Collection C(xf2$c xf2_c) {
        Class cls = this.c;
        return (cls == List.class || cls == Collection.class || cls == ArrayList.class) ? new ArrayList() : (Collection) n(xf2_c).createInstance();
    }

    @Override // defpackage.tl1, defpackage.ri1
    public Object y(xf2 xf2Var) {
        Function functionT;
        int i = 0;
        if (xf2Var.A0()) {
            int iQ2 = xf2Var.Q2();
            Object[] objArr = new Object[iQ2];
            w63 w63VarL = l(xf2Var.b0());
            while (i < iQ2) {
                objArr[i] = w63VarL.readObject(xf2Var, null, null, 0L);
                i++;
            }
            return Arrays.asList(objArr);
        }
        if (xf2Var.U() == '[') {
            xf2$c xf2_cB0 = xf2Var.b0();
            w63 w63VarL2 = l(xf2_cB0);
            Collection collectionC = C(xf2_cB0);
            xf2Var.N0();
            while (!xf2Var.O0()) {
                collectionC.add(w63VarL2.readObject(xf2Var, null, null, 0L));
                xf2Var.Q0();
                w63VarL2 = w63VarL2;
            }
            xf2Var.Q0();
            return collectionC;
        }
        if (xf2Var.F0()) {
            String strE2 = xf2Var.E2();
            Type type = this.t;
            if ((type instanceof Class) && Number.class.isAssignableFrom((Class) type) && (functionT = xf2Var.b0().o().t(String.class, this.t)) != null) {
                Collection collectionC2 = C(xf2Var.b0());
                if (strE2.indexOf(44) != -1) {
                    String[] strArrSplit = strE2.split(",");
                    int length = strArrSplit.length;
                    while (i < length) {
                        collectionC2.add(functionT.apply(strArrSplit[i]));
                        i++;
                    }
                }
                return collectionC2;
            }
        }
        he2.a(xf2Var.s0("TODO : " + getClass()));
        return null;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        Object object;
        xf2 xf2Var2;
        if (xf2Var.A0()) {
            A(xf2Var, obj);
            return;
        }
        Function buildFunction = null;
        if (xf2Var.Z0()) {
            c(obj, null);
            return;
        }
        xf2$c xf2_cB0 = xf2Var.b0();
        w63 w63VarN = n(xf2_cB0);
        w63 w63Var = this.w;
        if (w63Var != null) {
            buildFunction = w63Var.getBuildFunction();
        } else if (w63VarN instanceof qb3) {
            buildFunction = w63VarN.getBuildFunction();
        }
        char cU = xf2Var.U();
        if (cU != '[') {
            if (cU != '{' || !(l(xf2_cB0) instanceof m83)) {
                boolean zA0 = xf2Var.A0();
                long j = this.e;
                c(obj, zA0 ? w63VarN.readJSONBObject(xf2Var, null, null, j) : w63VarN.readObject(xf2Var, null, null, j));
                return;
            }
            boolean zA1 = xf2Var.A0();
            w63 w63Var2 = this.v;
            Object jSONBObject = zA1 ? w63Var2.readJSONBObject(xf2Var, null, null, this.e) : w63Var2.readObject(xf2Var, null, null, this.e);
            Collection collection = (Collection) w63VarN.createInstance(this.e);
            collection.add(jSONBObject);
            if (buildFunction != null) {
                collection = (Collection) buildFunction.apply(collection);
            }
            c(obj, collection);
            xf2Var.Q0();
            return;
        }
        w63 w63VarL = l(xf2_cB0);
        Collection collectionC = C(xf2_cB0);
        xf2Var.N0();
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.E0()) {
                String strD2 = xf2Var.D2();
                if ("..".equals(strD2)) {
                    xf2Var2 = xf2Var;
                    object = collectionC;
                } else {
                    h(xf2Var, (List) collectionC, i, strD2);
                    xf2Var2 = xf2Var;
                }
                i++;
                xf2Var = xf2Var2;
            } else {
                xf2 xf2Var3 = xf2Var;
                object = w63VarL.readObject(xf2Var3, null, null, 0L);
                xf2Var2 = xf2Var3;
            }
            collectionC.add(object);
            xf2Var2.Q0();
            i++;
            xf2Var = xf2Var2;
        }
        if (buildFunction != null) {
            collectionC = (Collection) buildFunction.apply(collectionC);
        }
        c(obj, collectionC);
        xf2Var.Q0();
    }
}
