package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xy1 {
    public final xy1$a a = new xy1$a();
    public final Map b = new HashMap();

    public static void e(xy1$a xy1_a) {
        xy1$a xy1_a2 = xy1_a.d;
        xy1_a2.c = xy1_a.c;
        xy1_a.c.d = xy1_a2;
    }

    public static void g(xy1$a xy1_a) {
        xy1_a.c.d = xy1_a;
        xy1_a.d.c = xy1_a;
    }

    public Object a(ov3 ov3Var) {
        xy1$a xy1_a = (xy1$a) this.b.get(ov3Var);
        if (xy1_a == null) {
            xy1_a = new xy1$a(ov3Var);
            this.b.put(ov3Var, xy1_a);
        } else {
            ov3Var.a();
        }
        b(xy1_a);
        return xy1_a.b();
    }

    public final void b(xy1$a xy1_a) {
        e(xy1_a);
        xy1$a xy1_a2 = this.a;
        xy1_a.d = xy1_a2;
        xy1_a.c = xy1_a2.c;
        g(xy1_a);
    }

    public final void c(xy1$a xy1_a) {
        e(xy1_a);
        xy1$a xy1_a2 = this.a;
        xy1_a.d = xy1_a2.d;
        xy1_a.c = xy1_a2;
        g(xy1_a);
    }

    public void d(ov3 ov3Var, Object obj) {
        xy1$a xy1_a = (xy1$a) this.b.get(ov3Var);
        if (xy1_a == null) {
            xy1_a = new xy1$a(ov3Var);
            c(xy1_a);
            this.b.put(ov3Var, xy1_a);
        } else {
            ov3Var.a();
        }
        xy1_a.a(obj);
    }

    public Object f() {
        for (xy1$a xy1_a = this.a.d; !xy1_a.equals(this.a); xy1_a = xy1_a.d) {
            Object objB = xy1_a.b();
            if (objB != null) {
                return objB;
            }
            e(xy1_a);
            this.b.remove(xy1_a.a);
            ((ov3) xy1_a.a).a();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
        xy1$a xy1_a = this.a.c;
        boolean z = false;
        while (!xy1_a.equals(this.a)) {
            sb.append('{');
            sb.append(xy1_a.a);
            sb.append(':');
            sb.append(xy1_a.c());
            sb.append("}, ");
            xy1_a = xy1_a.c;
            z = true;
        }
        if (z) {
            sb.delete(sb.length() - 2, sb.length());
        }
        sb.append(" )");
        return sb.toString();
    }
}
