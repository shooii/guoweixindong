package androidx.lifecycle;

import defpackage.uk2;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a {
    public static a c = new a();
    public final Map a = new HashMap();
    public final Map b = new HashMap();

    public final a$a a(Class cls, Method[] methodArr) {
        int i;
        a$a a_aC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (a_aC = c(superclass)) != null) {
            map.putAll(a_aC.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map$Entry map$Entry : c(cls2).b.entrySet()) {
                e(map, (a$b) map$Entry.getKey(), (g$a) map$Entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            m mVar = (m) method.getAnnotation(m.class);
            if (mVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!uk2.class.isAssignableFrom(parameterTypes[0])) {
                        xm5.a("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                    i = 1;
                }
                g$a g_aValue = mVar.value();
                if (parameterTypes.length > 1) {
                    if (!g$a.class.isAssignableFrom(parameterTypes[1])) {
                        xm5.a("invalid parameter type. second arg must be an event");
                        return null;
                    }
                    if (g_aValue != g$a.ON_ANY) {
                        xm5.a("Second arg is supported only for ON_ANY value");
                        return null;
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    xm5.a("cannot have more than 2 params");
                    return null;
                }
                e(map, new a$b(i, method), g_aValue, cls);
                z = true;
            }
        }
        a$a a_a = new a$a(map);
        this.a.put(cls, a_a);
        this.b.put(cls, Boolean.valueOf(z));
        return a_a;
    }

    public final Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    public a$a c(Class cls) {
        a$a a_a = (a$a) this.a.get(cls);
        return a_a != null ? a_a : a(cls, null);
    }

    public boolean d(Class cls) {
        Boolean bool = (Boolean) this.b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((m) method.getAnnotation(m.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.b.put(cls, Boolean.FALSE);
        return false;
    }

    public final void e(Map map, a$b a_b, g$a g_a, Class cls) {
        g$a g_a2 = (g$a) map.get(a_b);
        if (g_a2 == null || g_a == g_a2) {
            if (g_a2 == null) {
                map.put(a_b, g_a);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + a_b.b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + g_a2 + ", new value " + g_a);
    }
}
