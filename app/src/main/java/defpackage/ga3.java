package defpackage;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Base64;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ga3 implements w63 {
    public final Type b;
    public final Class c;
    public final Type d;
    public final Class e;
    public w63 f;
    public final String g;
    public final long h;

    public ga3(GenericArrayType genericArrayType) {
        this.b = genericArrayType;
        this.c = c55.j(genericArrayType);
        Type genericComponentType = genericArrayType.getGenericComponentType();
        this.d = genericComponentType;
        Class clsN = c55.n(genericComponentType);
        this.e = clsN;
        String str = "[" + c55.o(clsN);
        this.g = str;
        this.h = wq1.a(str);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110) && xf2Var.G2() != this.h) {
            me2.a("not support input typeName ", xf2Var.m0());
            return null;
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 > 0 && this.f == null) {
            this.f = xf2Var.b0().j(this.d);
        }
        Object objNewInstance = Array.newInstance((Class<?>) this.e, iQ2);
        int i = 0;
        while (i < iQ2) {
            xf2 xf2Var2 = xf2Var;
            Array.set(objNewInstance, i, this.f.readJSONBObject(xf2Var2, this.d, null, 0L));
            i++;
            xf2Var = xf2Var2;
        }
        return objNewInstance;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        xf2 xf2Var2;
        Object objE2;
        if (this.f == null) {
            this.f = xf2Var.b0().j(this.d);
        }
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, 0L);
        }
        if (xf2Var.Q1()) {
            return null;
        }
        char cU = xf2Var.U();
        if (cU == '\"') {
            if ((type instanceof GenericArrayType) && ((GenericArrayType) type).getGenericComponentType() == Byte.TYPE) {
                if ((xf2Var.Y(j) & xf2$d.Base64StringAsByteArray.mask) == 0) {
                    return xf2Var.D1();
                }
                return Base64.getDecoder().decode(xf2Var.E2());
            }
            if (xf2Var.E2().isEmpty()) {
                return null;
            }
            he2.a(xf2Var.r0());
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (cU != '[') {
            he2.a(xf2Var.r0());
            return null;
        }
        xf2Var.N0();
        while (!xf2Var.O0()) {
            w63 w63Var = this.f;
            Type type2 = this.d;
            if (w63Var != null) {
                xf2Var2 = xf2Var;
                objE2 = w63Var.readObject(xf2Var2, type2, null, 0L);
            } else {
                xf2Var2 = xf2Var;
                if (type2 != String.class) {
                    he2.a(xf2Var2.s0("TODO : " + this.d));
                    return null;
                }
                objE2 = xf2Var2.E2();
            }
            arrayList.add(objE2);
            xf2Var2.Q0();
            xf2Var = xf2Var2;
        }
        xf2Var.Q0();
        Object objNewInstance = Array.newInstance((Class<?>) this.e, arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }
}
