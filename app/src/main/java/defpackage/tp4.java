package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class tp4 implements vn2 {
    public final String a;
    public volatile vn2 b;
    public Boolean c;
    public Method d;
    public u91 e;
    public Queue f;
    public final boolean g;

    public tp4(String str, Queue queue, boolean z) {
        this.a = str;
        this.f = queue;
        this.g = z;
    }

    public vn2 a() {
        if (this.b != null) {
            return this.b;
        }
        return this.g ? l33.NOP_LOGGER : b();
    }

    public final vn2 b() {
        u91 u91Var = this.e;
        if (u91Var != null) {
            return u91Var;
        }
        u91 u91Var2 = new u91(this, this.f);
        this.e = u91Var2;
        return u91Var2;
    }

    public boolean c() {
        Boolean bool;
        Boolean bool2 = this.c;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        try {
            this.d = this.b.getClass().getMethod("log", co2.class);
            bool = Boolean.TRUE;
            this.c = bool;
        } catch (NoSuchMethodException unused) {
            bool = Boolean.FALSE;
            this.c = bool;
        }
        return bool.booleanValue();
    }

    public boolean d() {
        return this.b instanceof l33;
    }

    @Override // defpackage.vn2
    public void debug(String str) {
        a().debug(str);
    }

    public boolean e() {
        return this.b == null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.a.equals(((tp4) obj).a);
    }

    @Override // defpackage.vn2
    public void error(String str) {
        a().error(str);
    }

    public void f(co2 co2Var) {
        if (c()) {
            try {
                this.d.invoke(this.b, co2Var);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    public void g(vn2 vn2Var) {
        this.b = vn2Var;
    }

    @Override // defpackage.vn2
    public String getName() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.vn2
    public void info(String str) {
        a().info(str);
    }

    @Override // defpackage.vn2
    public boolean isDebugEnabled() {
        return a().isDebugEnabled();
    }

    @Override // defpackage.vn2
    public boolean isErrorEnabled() {
        return a().isErrorEnabled();
    }

    @Override // defpackage.vn2
    public boolean isInfoEnabled() {
        return a().isInfoEnabled();
    }

    @Override // defpackage.vn2
    public boolean isTraceEnabled() {
        return a().isTraceEnabled();
    }

    @Override // defpackage.vn2
    public boolean isWarnEnabled() {
        return a().isWarnEnabled();
    }

    @Override // defpackage.vn2
    public void trace(String str) {
        a().trace(str);
    }

    @Override // defpackage.vn2
    public void warn(String str) {
        a().warn(str);
    }

    @Override // defpackage.vn2
    public void debug(String str, Object obj) {
        a().debug(str, obj);
    }

    @Override // defpackage.vn2
    public void error(String str, Object obj) {
        a().error(str, obj);
    }

    @Override // defpackage.vn2
    public void info(String str, Object obj) {
        a().info(str, obj);
    }

    @Override // defpackage.vn2
    public void trace(String str, Object obj) {
        a().trace(str, obj);
    }

    @Override // defpackage.vn2
    public void warn(String str, Object obj) {
        a().warn(str, obj);
    }

    @Override // defpackage.vn2
    public void debug(String str, Object obj, Object obj2) {
        a().debug(str, obj, obj2);
    }

    @Override // defpackage.vn2
    public void error(String str, Object obj, Object obj2) {
        a().error(str, obj, obj2);
    }

    @Override // defpackage.vn2
    public void info(String str, Object obj, Object obj2) {
        a().info(str, obj, obj2);
    }

    @Override // defpackage.vn2
    public void trace(String str, Object obj, Object obj2) {
        a().trace(str, obj, obj2);
    }

    @Override // defpackage.vn2
    public void warn(String str, Object obj, Object obj2) {
        a().warn(str, obj, obj2);
    }

    @Override // defpackage.vn2
    public void debug(String str, Object... objArr) {
        a().debug(str, objArr);
    }

    @Override // defpackage.vn2
    public void error(String str, Object... objArr) {
        a().error(str, objArr);
    }

    @Override // defpackage.vn2
    public void info(String str, Object... objArr) {
        a().info(str, objArr);
    }

    @Override // defpackage.vn2
    public void trace(String str, Object... objArr) {
        a().trace(str, objArr);
    }

    @Override // defpackage.vn2
    public void warn(String str, Object... objArr) {
        a().warn(str, objArr);
    }

    @Override // defpackage.vn2
    public void debug(String str, Throwable th) {
        a().debug(str, th);
    }

    @Override // defpackage.vn2
    public void error(String str, Throwable th) {
        a().error(str, th);
    }

    @Override // defpackage.vn2
    public void info(String str, Throwable th) {
        a().info(str, th);
    }

    @Override // defpackage.vn2
    public void trace(String str, Throwable th) {
        a().trace(str, th);
    }

    @Override // defpackage.vn2
    public void warn(String str, Throwable th) {
        a().warn(str, th);
    }
}
