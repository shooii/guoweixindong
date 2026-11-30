package defpackage;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class rp4 {
    public static final Map d = new ConcurrentHashMap();
    public static final rp4$a[] e = new rp4$a[4];
    public List a;
    public final boolean b;
    public final boolean c;

    public rp4(List list, boolean z, boolean z2) {
        this.a = list;
        this.b = z;
        this.c = z2;
    }

    public List a(Class cls) {
        Map map = d;
        List list = (List) map.get(cls);
        if (list != null) {
            return list;
        }
        List listC = this.c ? c(cls) : b(cls);
        if (!listC.isEmpty()) {
            map.put(cls, listC);
            return listC;
        }
        throw new o91("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }

    public final List b(Class cls) {
        rp4$a rp4_aG = g();
        rp4_aG.c(cls);
        while (rp4_aG.f != null) {
            f(rp4_aG);
            d(rp4_aG);
            rp4_aG.d();
        }
        return e(rp4_aG);
    }

    public final List c(Class cls) {
        rp4$a rp4_aG = g();
        rp4_aG.c(cls);
        while (rp4_aG.f != null) {
            d(rp4_aG);
            rp4_aG.d();
        }
        return e(rp4_aG);
    }

    public final void d(rp4$a rp4_a) {
        Method[] methods;
        try {
            try {
                methods = rp4_a.f.getDeclaredMethods();
            } catch (LinkageError e2) {
                String strConcat = "Could not inspect methods of ".concat(rp4_a.f.getName());
                throw new o91(this.c ? strConcat.concat(". Please consider using EventBus annotation processor to avoid reflection.") : strConcat.concat(". Please make this class visible to EventBus annotation processor to avoid reflection."), e2);
            }
        } catch (Throwable unused) {
            methods = rp4_a.f.getMethods();
            rp4_a.g = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    mp4 mp4Var = (mp4) method.getAnnotation(mp4.class);
                    if (mp4Var != null) {
                        Class<?> cls = parameterTypes[0];
                        if (rp4_a.a(method, cls)) {
                            rp4_a.a.add(new qp4(method, cls, mp4Var.threadMode(), mp4Var.priority(), mp4Var.sticky()));
                        }
                    }
                } else if (this.b && method.isAnnotationPresent(mp4.class)) {
                    throw new o91("@Subscribe method " + (method.getDeclaringClass().getName() + "." + method.getName()) + "must have exactly 1 parameter but has " + parameterTypes.length);
                }
            } else if (this.b && method.isAnnotationPresent(mp4.class)) {
                throw new o91((method.getDeclaringClass().getName() + "." + method.getName()).concat(" is a illegal @Subscribe method: must be public, non-static, and non-abstract"));
            }
        }
    }

    public final List e(rp4$a rp4_a) {
        ArrayList arrayList = new ArrayList(rp4_a.a);
        rp4_a.e();
        synchronized (e) {
            for (int i = 0; i < 4; i++) {
                try {
                    rp4$a[] rp4_aArr = e;
                    if (rp4_aArr[i] == null) {
                        rp4_aArr[i] = rp4_a;
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    public final pp4 f(rp4$a rp4_a) {
        rp4_a.getClass();
        List list = this.a;
        if (list != null) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                ch5.a(it.next());
                throw null;
            }
        }
        return null;
    }

    public final rp4$a g() {
        synchronized (e) {
            for (int i = 0; i < 4; i++) {
                try {
                    rp4$a[] rp4_aArr = e;
                    rp4$a rp4_a = rp4_aArr[i];
                    if (rp4_a != null) {
                        rp4_aArr[i] = null;
                        return rp4_a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new rp4$a();
        }
    }
}
