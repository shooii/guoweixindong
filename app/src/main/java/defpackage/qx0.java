package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qx0 implements mx0 {
    public ug5 d;
    public int f;
    public int g;
    public mx0 a = null;
    public boolean b = false;
    public boolean c = false;
    public qx0$a e = qx0$a.UNKNOWN;
    public int h = 1;
    public w11 i = null;
    public boolean j = false;
    public List k = new ArrayList();
    public List l = new ArrayList();

    public qx0(ug5 ug5Var) {
        this.d = ug5Var;
    }

    @Override // defpackage.mx0
    public void a(mx0 mx0Var) {
        Iterator it = this.l.iterator();
        while (it.hasNext()) {
            if (!((qx0) it.next()).j) {
                return;
            }
        }
        this.c = true;
        mx0 mx0Var2 = this.a;
        if (mx0Var2 != null) {
            mx0Var2.a(this);
        }
        if (this.b) {
            this.d.a(this);
            return;
        }
        qx0 qx0Var = null;
        int i = 0;
        for (qx0 qx0Var2 : this.l) {
            if (!(qx0Var2 instanceof w11)) {
                i++;
                qx0Var = qx0Var2;
            }
        }
        if (qx0Var != null && i == 1 && qx0Var.j) {
            w11 w11Var = this.i;
            if (w11Var != null) {
                if (!w11Var.j) {
                    return;
                } else {
                    this.f = this.h * w11Var.g;
                }
            }
            d(qx0Var.g + this.f);
        }
        mx0 mx0Var3 = this.a;
        if (mx0Var3 != null) {
            mx0Var3.a(this);
        }
    }

    public void b(mx0 mx0Var) {
        this.k.add(mx0Var);
        if (this.j) {
            mx0Var.a(mx0Var);
        }
    }

    public void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (mx0 mx0Var : this.k) {
            mx0Var.a(mx0Var);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d.b.r());
        sb.append(":");
        sb.append(this.e);
        sb.append("(");
        sb.append(this.j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.k.size());
        sb.append(">");
        return sb.toString();
    }
}
