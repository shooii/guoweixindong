package defpackage;

import android.hardware.camera2.CameraDevice$StateCallback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t80 {
    public final Executor a;
    public final Object b = new Object();
    public final Set c = new LinkedHashSet();
    public final Set d = new LinkedHashSet();
    public final Set e = new LinkedHashSet();
    public final CameraDevice$StateCallback f = new t80$a(this);

    public t80(Executor executor) {
        this.a = executor;
    }

    public static void b(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            lu4 lu4Var = (lu4) it.next();
            lu4Var.n().s(lu4Var);
        }
    }

    public final void a(lu4 lu4Var) {
        lu4 lu4Var2;
        Iterator it = f().iterator();
        while (it.hasNext() && (lu4Var2 = (lu4) it.next()) != lu4Var) {
            lu4Var2.a();
        }
    }

    public CameraDevice$StateCallback c() {
        return this.f;
    }

    public List d() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList(this.c);
        }
        return arrayList;
    }

    public List e() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList(this.e);
        }
        return arrayList;
    }

    public List f() {
        ArrayList arrayList;
        synchronized (this.b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(e());
        }
        return arrayList;
    }

    public void g(lu4 lu4Var) {
        synchronized (this.b) {
            this.c.remove(lu4Var);
            this.d.remove(lu4Var);
        }
    }

    public void h(lu4 lu4Var) {
        synchronized (this.b) {
            this.d.add(lu4Var);
        }
    }

    public void i(lu4 lu4Var) {
        a(lu4Var);
        synchronized (this.b) {
            this.e.remove(lu4Var);
        }
    }

    public void j(lu4 lu4Var) {
        synchronized (this.b) {
            this.c.add(lu4Var);
            this.e.remove(lu4Var);
        }
        a(lu4Var);
    }

    public void k(lu4 lu4Var) {
        synchronized (this.b) {
            this.e.add(lu4Var);
        }
    }
}
