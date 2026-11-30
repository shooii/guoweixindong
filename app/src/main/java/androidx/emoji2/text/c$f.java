package androidx.emoji2.text;

import defpackage.hw3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$f implements Runnable {
    public final List a;
    public final Throwable b;
    public final int c;

    public c$f(c$e c_e, int i) {
        this(Arrays.asList((c$e) hw3.h(c_e, "initCallback cannot be null")), i, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.a.size();
        int i = 0;
        if (this.c != 1) {
            while (i < size) {
                ((c$e) this.a.get(i)).a(this.b);
                i++;
            }
        } else {
            while (i < size) {
                ((c$e) this.a.get(i)).b();
                i++;
            }
        }
    }

    public c$f(Collection collection, int i) {
        this(collection, i, null);
    }

    public c$f(Collection collection, int i, Throwable th) {
        hw3.h(collection, "initCallbacks cannot be null");
        this.a = new ArrayList(collection);
        this.c = i;
        this.b = th;
    }
}
