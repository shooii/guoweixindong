package defpackage;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class m91 implements np4, oz3 {
    public final Map a = new HashMap();
    public Queue b = new ArrayDeque();
    public final Executor c;

    public m91(Executor executor) {
        this.c = executor;
    }

    public static /* synthetic */ void c(Map$Entry map$Entry, i91 i91Var) {
        ch5.a(map$Entry.getKey());
        throw null;
    }

    public void a() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.b;
                if (queue != null) {
                    this.b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                ch5.a(it.next());
                d(null);
            }
        }
    }

    public final synchronized Set b(i91 i91Var) {
        throw null;
    }

    public void d(i91 i91Var) {
        gw3.b(i91Var);
        synchronized (this) {
            try {
                Queue queue = this.b;
                if (queue != null) {
                    queue.add(i91Var);
                    return;
                }
                for (Map$Entry map$Entry : b(i91Var)) {
                    ((Executor) map$Entry.getValue()).execute(k91.a(map$Entry, i91Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
