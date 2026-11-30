package defpackage;

import androidx.lifecycle.a;
import androidx.lifecycle.b;
import androidx.lifecycle.c;
import androidx.lifecycle.d;
import androidx.lifecycle.i;
import androidx.lifecycle.o;
import androidx.lifecycle.v;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yk2 {
    public static final yk2 a = new yk2();
    public static final Map b = new HashMap();
    public static final Map c = new HashMap();

    public static final String c(String str) {
        str.getClass();
        return ap4.x(str, ".", "_", false, 4, (Object) null) + "_LifecycleAdapter";
    }

    public static final i f(Object obj) {
        obj.getClass();
        boolean z = obj instanceof i;
        boolean z2 = obj instanceof vt0;
        if (z && z2) {
            return new c((vt0) obj, (i) obj);
        }
        if (z2) {
            return new c((vt0) obj, null);
        }
        if (z) {
            return (i) obj;
        }
        Class<?> cls = obj.getClass();
        yk2 yk2Var = a;
        if (yk2Var.d(cls) != 2) {
            return new o(obj);
        }
        Object obj2 = c.get(cls);
        obj2.getClass();
        List list = (List) obj2;
        if (list.size() == 1) {
            yk2Var.a((Constructor) list.get(0), obj);
            return new v(null);
        }
        int size = list.size();
        d[] dVarArr = new d[size];
        for (int i = 0; i < size; i++) {
            a.a((Constructor) list.get(i), obj);
            dVarArr[i] = null;
        }
        return new b(dVarArr);
    }

    public final d a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            objNewInstance.getClass();
            ch5.a(objNewInstance);
            return null;
        } catch (IllegalAccessException e) {
            t42.a(e);
            return null;
        } catch (InstantiationException e2) {
            t42.a(e2);
            return null;
        } catch (InvocationTargetException e3) {
            t42.a(e3);
            return null;
        }
    }

    public final Constructor b(Class cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            name.getClass();
            if (name.length() != 0) {
                canonicalName.getClass();
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            canonicalName.getClass();
            String strC = c(canonicalName);
            if (name.length() != 0) {
                strC = name + '.' + strC;
            }
            Constructor<?> declaredConstructor = Class.forName(strC).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            t42.a(e);
            return null;
        }
    }

    public final int d(Class cls) {
        Map map = b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    public final boolean e(Class cls) {
        return cls != null && tk2.class.isAssignableFrom(cls);
    }

    public final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorB = b(cls);
        if (constructorB != null) {
            c.put(cls, gf0.e(constructorB));
            return 2;
        }
        if (a.c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            superclass.getClass();
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = c.get(superclass);
            obj.getClass();
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Iterator itA = ld.a(cls.getInterfaces());
        while (itA.hasNext()) {
            Class cls2 = (Class) itA.next();
            if (e(cls2)) {
                cls2.getClass();
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = c.get(cls2);
                obj2.getClass();
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        c.put(cls, arrayList);
        return 2;
    }
}
