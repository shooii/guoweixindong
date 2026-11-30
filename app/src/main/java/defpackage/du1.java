package defpackage;

import android.view.ViewGroup;
import androidx.lifecycle.g$b;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class du1 {
    public final gt1 a;
    public final ClassLoader b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public String k;
    public int l;
    public CharSequence m;
    public int n;
    public CharSequence o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList s;
    public ArrayList c = new ArrayList();
    public boolean j = true;
    public boolean r = false;

    public du1(gt1 gt1Var, ClassLoader classLoader) {
        this.a = gt1Var;
        this.b = classLoader;
    }

    public du1 b(int i, ws1 ws1Var) {
        l(i, ws1Var, null, 1);
        return this;
    }

    public du1 c(int i, ws1 ws1Var, String str) {
        l(i, ws1Var, str, 1);
        return this;
    }

    public du1 d(ws1 ws1Var, String str) {
        l(0, ws1Var, str, 1);
        return this;
    }

    public du1 e(ViewGroup viewGroup, ws1 ws1Var, String str) {
        ws1Var.H = viewGroup;
        return c(viewGroup.getId(), ws1Var, str);
    }

    public void f(du1$a du1_a) {
        this.c.add(du1_a);
        du1_a.d = this.d;
        du1_a.e = this.e;
        du1_a.f = this.f;
        du1_a.g = this.g;
    }

    public abstract int g();

    public abstract int h();

    public abstract void i();

    public abstract void j();

    public du1 k() {
        if (this.i) {
            uk5.a("This transaction is already being added to the back stack");
            return null;
        }
        this.j = false;
        return this;
    }

    public void l(int i, ws1 ws1Var, String str, int i2) {
        String str2 = ws1Var.R;
        if (str2 != null) {
            bu1.e(ws1Var, str2);
        }
        Class<?> cls = ws1Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            pz1.a("Fragment ", cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.");
            return;
        }
        if (str != null) {
            String str3 = ws1Var.z;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(ws1Var);
                String str4 = ws1Var.z;
                sb.append(": was ");
                sb.append(str4);
                sb.append(" now ");
                sb.append(str);
                throw new IllegalStateException(sb.toString());
            }
            ws1Var.z = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + ws1Var + " with tag " + str + " to container view with no id");
            }
            int i3 = ws1Var.x;
            if (i3 != 0 && i3 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(ws1Var);
                int i4 = ws1Var.x;
                sb2.append(": was ");
                sb2.append(i4);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            ws1Var.x = i;
            ws1Var.y = i;
        }
        f(new du1$a(i2, ws1Var));
    }

    public du1 m(ws1 ws1Var) {
        f(new du1$a(4, ws1Var));
        return this;
    }

    public abstract boolean n();

    public du1 o(ws1 ws1Var) {
        f(new du1$a(3, ws1Var));
        return this;
    }

    public du1 p(int i, ws1 ws1Var, String str) {
        if (i != 0) {
            l(i, ws1Var, str, 2);
            return this;
        }
        xm5.a("Must use non-zero containerViewId");
        return null;
    }

    public du1 q(ws1 ws1Var, g$b g_b) {
        f(new du1$a(10, ws1Var, g_b));
        return this;
    }

    public du1 r(boolean z) {
        this.r = z;
        return this;
    }

    public du1 s(ws1 ws1Var) {
        f(new du1$a(5, ws1Var));
        return this;
    }
}
