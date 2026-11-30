package defpackage;

import android.view.animation.Interpolator;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zb5 {
    public Interpolator c;
    public ac5 d;
    public boolean e;
    public long b = -1;
    public final bc5 f = new zb5$a(this);
    public final ArrayList a = new ArrayList();

    public void a() {
        if (this.e) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((yb5) obj).c();
            }
            this.e = false;
        }
    }

    public void b() {
        this.e = false;
    }

    public zb5 c(yb5 yb5Var) {
        if (!this.e) {
            this.a.add(yb5Var);
        }
        return this;
    }

    public zb5 d(yb5 yb5Var, yb5 yb5Var2) {
        this.a.add(yb5Var);
        yb5Var2.i(yb5Var.d());
        this.a.add(yb5Var2);
        return this;
    }

    public zb5 e(long j) {
        if (!this.e) {
            this.b = j;
        }
        return this;
    }

    public zb5 f(Interpolator interpolator) {
        if (!this.e) {
            this.c = interpolator;
        }
        return this;
    }

    public zb5 g(ac5 ac5Var) {
        if (!this.e) {
            this.d = ac5Var;
        }
        return this;
    }

    public void h() {
        if (this.e) {
            return;
        }
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            yb5 yb5Var = (yb5) obj;
            long j = this.b;
            if (j >= 0) {
                yb5Var.e(j);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null) {
                yb5Var.f(interpolator);
            }
            if (this.d != null) {
                yb5Var.g(this.f);
            }
            yb5Var.k();
        }
        this.e = true;
    }
}
