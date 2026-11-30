package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class cw4 {
    public int a = new p70().a();
    public final Map b = new HashMap();

    public static /* synthetic */ void a(cw4 cw4Var, m62 m62Var) {
        boolean z = cw4Var.j() != null;
        cw4Var.l();
        if (!z) {
            uk5.a("One and only one callback is allowed.");
            return;
        }
        i62$e i62_eJ = cw4Var.j();
        Objects.requireNonNull(i62_eJ);
        i62_eJ.d(m62Var);
    }

    public static /* synthetic */ void b(cw4 cw4Var, i62$h i62_h) {
        cw4Var.l();
        throw null;
    }

    public static /* synthetic */ void c(cw4 cw4Var, c cVar) {
        i62$e i62_eJ = cw4Var.j();
        Objects.requireNonNull(i62_eJ);
        Objects.requireNonNull(cVar);
        i62_eJ.c(cVar);
    }

    public static /* synthetic */ void d(cw4 cw4Var, Bitmap bitmap) {
        cw4Var.l();
        if (cw4Var.j() != null) {
            cw4Var.j().e(bitmap);
        }
    }

    public static /* synthetic */ void e(cw4 cw4Var, int i) {
        cw4Var.l();
        if (cw4Var.j() != null) {
            cw4Var.j().a(i);
        }
    }

    public static cw4 v(Executor executor, i62$e i62_e, i62$f i62_f, i62$g i62_g, i62$g i62_g2, Rect rect, Matrix matrix, int i, int i2, int i3, boolean z, List list) {
        hw3.b(i62_f == null, "onDiskCallback and outputFileOptions should be both null or both non-null.");
        hw3.b((i62_e == null) ^ (i62_f == null), "One and only one on-disk or in-memory callback should be present.");
        sk skVar = new sk(executor, i62_e, i62_f, i62_g, i62_g2, rect, matrix, i, i2, i3, z, list);
        if (z) {
            skVar.r();
        }
        return skVar;
    }

    public void A(c cVar) {
        g().execute(new xv4(this, cVar));
    }

    public boolean f() {
        wy4.b();
        int i = this.a;
        if (i <= 0) {
            return false;
        }
        this.a = i - 1;
        return true;
    }

    public abstract Executor g();

    public abstract int h();

    public abstract Rect i();

    public abstract i62$e j();

    public abstract int k();

    public abstract i62$f l();

    public abstract i62$g m();

    public abstract int n();

    public abstract i62$g o();

    public abstract Matrix p();

    public abstract List q();

    public void r() {
        Map map = this.b;
        Boolean bool = Boolean.FALSE;
        map.put(32, bool);
        this.b.put(256, bool);
    }

    public boolean s() {
        Iterator it = this.b.entrySet().iterator();
        while (it.hasNext()) {
            if (!((Boolean) ((Map$Entry) it.next()).getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public abstract boolean t();

    public void u(int i, boolean z) {
        if (this.b.containsKey(Integer.valueOf(i))) {
            this.b.put(Integer.valueOf(i), Boolean.valueOf(z));
        } else {
            wn2.c("TakePictureRequest", "The format is not supported in simultaneous capture");
        }
    }

    public void w(int i) {
        g().execute(new aw4(this, i));
    }

    public void x(m62 m62Var) {
        g().execute(new bw4(this, m62Var));
    }

    public void y(Bitmap bitmap) {
        g().execute(new yv4(this, bitmap));
    }

    public void z(i62$h i62_h) {
        g().execute(new zv4(this, i62_h));
    }
}
