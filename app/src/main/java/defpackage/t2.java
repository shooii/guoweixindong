package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t2 implements hk2 {
    public final Set a = Collections.newSetFromMap(new WeakHashMap());
    public boolean b;
    public boolean c;

    @Override // defpackage.hk2
    public void a(sk2 sk2Var) {
        this.a.add(sk2Var);
        if (this.c) {
            sk2Var.onDestroy();
        } else if (this.b) {
            sk2Var.onStart();
        } else {
            sk2Var.onStop();
        }
    }

    @Override // defpackage.hk2
    public void b(sk2 sk2Var) {
        this.a.remove(sk2Var);
    }

    public void c() {
        this.c = true;
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            ((sk2) it.next()).onDestroy();
        }
    }

    public void d() {
        this.b = true;
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            ((sk2) it.next()).onStart();
        }
    }

    public void e() {
        this.b = false;
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            ((sk2) it.next()).onStop();
        }
    }
}
