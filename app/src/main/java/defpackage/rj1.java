package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rj1 extends tl1 {
    /* JADX WARN: Code duplicated, block: B:7:0x002a  */
    public rj1(String str, Type type, Class cls, int i, long j, String str2, eg2 eg2Var, Method method, Field field) {
        Type type2;
        super(str, type, cls, i, j, str2, null, null, eg2Var, method, field, null);
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length > 0) {
                type2 = actualTypeArguments[0];
            } else {
                type2 = null;
            }
        } else {
            type2 = null;
        }
        this.t = type2;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        if (obj2 == null) {
            return;
        }
        try {
            Collection collection = (Collection) this.g.invoke(obj, null);
            if (collection == Collections.EMPTY_LIST || collection == Collections.EMPTY_SET || collection == null) {
                eg2 eg2Var = this.l;
                if (eg2Var != null) {
                    eg2Var.j(collection);
                    return;
                }
                return;
            }
            String name = collection.getClass().getName();
            if ("java.util.Collections$UnmodifiableRandomAccessList".equals(name) || "java.util.Arrays$ArrayList".equals(name) || "java.util.Collections$SingletonList".equals(name) || name.startsWith("java.util.ImmutableCollections$") || obj2 == collection) {
                return;
            }
            for (Object objCreateInstance : (Collection) obj2) {
                if (objCreateInstance == null) {
                    collection.add(null);
                } else {
                    if (objCreateInstance instanceof Map) {
                        Type type = this.t;
                        if ((type instanceof Class) && !((Class) type).isAssignableFrom(objCreateInstance.getClass())) {
                            if (this.v == null) {
                                this.v = ce2.i().p(this.t);
                            }
                            objCreateInstance = this.v.createInstance((Map) objCreateInstance, 0L);
                        }
                    }
                    collection.add(objCreateInstance);
                }
            }
            eg2 eg2Var2 = this.l;
            if (eg2Var2 != null) {
                eg2Var2.j(collection);
            }
        } catch (Exception e) {
            sj1.a("set ", this.b, e);
        }
    }

    @Override // defpackage.ri1
    public boolean v() {
        return true;
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void z(xf2 xf2Var, Object obj) {
        if (this.w == null) {
            this.w = xf2Var.b0().j(this.d);
        }
        boolean zA0 = xf2Var.A0();
        w63 w63Var = this.w;
        c(obj, zA0 ? w63Var.readJSONBObject(xf2Var, this.d, this.b, 0L) : w63Var.readObject(xf2Var, this.d, this.b, 0L));
    }
}
