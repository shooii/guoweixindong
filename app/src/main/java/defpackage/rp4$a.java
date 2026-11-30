package defpackage;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class rp4$a {
    public final List a = new ArrayList();
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public final StringBuilder d = new StringBuilder(128);
    public Class e;
    public Class f;
    public boolean g;

    public boolean a(Method method, Class cls) {
        Object objPut = this.b.put(cls, method);
        if (objPut == null) {
            return true;
        }
        if (objPut instanceof Method) {
            if (!b((Method) objPut, cls)) {
                mq5.a();
                return false;
            }
            this.b.put(cls, this);
        }
        return b(method, cls);
    }

    public final boolean b(Method method, Class cls) {
        this.d.setLength(0);
        this.d.append(method.getName());
        StringBuilder sb = this.d;
        sb.append('>');
        sb.append(cls.getName());
        String string = this.d.toString();
        Class<?> declaringClass = method.getDeclaringClass();
        Class cls2 = (Class) this.c.put(string, declaringClass);
        if (cls2 == null || cls2.isAssignableFrom(declaringClass)) {
            return true;
        }
        this.c.put(string, cls2);
        return false;
    }

    public void c(Class cls) {
        this.f = cls;
        this.e = cls;
        this.g = false;
    }

    public void d() {
        if (this.g) {
            this.f = null;
            return;
        }
        Class superclass = this.f.getSuperclass();
        this.f = superclass;
        String name = superclass.getName();
        if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
            this.f = null;
        }
    }

    public void e() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.setLength(0);
        this.e = null;
        this.f = null;
        this.g = false;
    }
}
