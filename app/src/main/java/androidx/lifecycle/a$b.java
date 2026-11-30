package androidx.lifecycle;

import defpackage.uk2;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a$b {
    public final int a;
    public final Method b;

    public a$b(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public void a(uk2 uk2Var, g$a g_a, Object obj) {
        try {
            int i = this.a;
            if (i == 0) {
                this.b.invoke(obj, null);
            } else if (i == 1) {
                this.b.invoke(obj, uk2Var);
            } else {
                if (i != 2) {
                    return;
                }
                this.b.invoke(obj, uk2Var, g_a);
            }
        } catch (IllegalAccessException e) {
            t42.a(e);
        } catch (InvocationTargetException e2) {
            uy4.a("Failed to call observer method", e2.getCause());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a$b)) {
            return false;
        }
        a$b a_b = (a$b) obj;
        return this.a == a_b.a && this.b.getName().equals(a_b.b.getName());
    }

    public int hashCode() {
        return (this.a * 31) + this.b.getName().hashCode();
    }
}
