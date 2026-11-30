package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class tj2 implements gz3 {
    public volatile Set b = null;
    public volatile Set a = Collections.newSetFromMap(new ConcurrentHashMap());

    public tj2(Collection collection) {
        this.a.addAll(collection);
    }

    public static tj2 b(Collection collection) {
        return new tj2((Set) collection);
    }

    public synchronized void a(gz3 gz3Var) {
        try {
            if (this.b == null) {
                this.a.add(gz3Var);
            } else {
                this.b.add(gz3Var.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public Set c() {
        if (this.b == null) {
            synchronized (this) {
                try {
                    if (this.b == null) {
                        this.b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.b);
    }

    public final synchronized void d() {
        try {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                this.b.add(((gz3) it.next()).get());
            }
            this.a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.gz3
    public /* bridge */ /* synthetic */ Object get() {
        return c();
    }
}
