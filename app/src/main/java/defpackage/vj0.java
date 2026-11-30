package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vj0 implements Supplier {
    public final Constructor a;
    public final Class b;
    public final boolean c;

    public vj0(Constructor constructor) {
        constructor.setAccessible(true);
        this.a = constructor;
        Class declaringClass = constructor.getDeclaringClass();
        this.b = declaringClass;
        this.c = constructor.getParameterCount() == 0 && Modifier.isPublic(constructor.getModifiers()) && Modifier.isPublic(declaringClass.getModifiers());
    }

    @Override // java.util.function.Supplier
    public Object get() {
        try {
            if (this.c) {
                return this.b.newInstance();
            }
            int parameterCount = this.a.getParameterCount();
            Constructor constructor = this.a;
            return parameterCount == 1 ? constructor.newInstance(new Object[1]) : constructor.newInstance(null);
        } catch (Throwable th) {
            od2.a("create instance error", th);
            return null;
        }
    }
}
