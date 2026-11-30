package defpackage;

import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h64 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());
    public final Set b = new HashSet();
    public boolean c;

    public boolean a(q54 q54Var) {
        boolean z = true;
        if (q54Var == null) {
            return true;
        }
        boolean zRemove = this.a.remove(q54Var);
        if (!this.b.remove(q54Var) && !zRemove) {
            z = false;
        }
        if (z) {
            q54Var.clear();
        }
        return z;
    }

    public void b() {
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            a((q54) it.next());
        }
        this.b.clear();
    }

    public void c() {
        this.c = true;
        for (q54 q54Var : b85.i(this.a)) {
            if (q54Var.isRunning() || q54Var.g()) {
                q54Var.clear();
                this.b.add(q54Var);
            }
        }
    }

    public void d() {
        this.c = true;
        for (q54 q54Var : b85.i(this.a)) {
            if (q54Var.isRunning()) {
                q54Var.pause();
                this.b.add(q54Var);
            }
        }
    }

    public void e() {
        for (q54 q54Var : b85.i(this.a)) {
            if (!q54Var.g() && !q54Var.e()) {
                q54Var.clear();
                if (this.c) {
                    this.b.add(q54Var);
                } else {
                    q54Var.begin();
                }
            }
        }
    }

    public void f() {
        this.c = false;
        for (q54 q54Var : b85.i(this.a)) {
            if (!q54Var.g() && !q54Var.isRunning()) {
                q54Var.begin();
            }
        }
        this.b.clear();
    }

    public void g(q54 q54Var) {
        this.a.add(q54Var);
        if (!this.c) {
            q54Var.begin();
            return;
        }
        q54Var.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.b.add(q54Var);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.a.size() + ", isPaused=" + this.c + "}";
    }
}
