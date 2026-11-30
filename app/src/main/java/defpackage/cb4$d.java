package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cb4$d extends cb4$f implements Iterator {
    public cb4$c a;
    public boolean b = true;
    public final /* synthetic */ cb4 c;

    public cb4$d(cb4 cb4Var) {
        this.c = cb4Var;
    }

    @Override // defpackage.cb4$f
    public void a(cb4$c cb4_c) {
        cb4$c cb4_c2 = this.a;
        if (cb4_c == cb4_c2) {
            cb4$c cb4_c3 = cb4_c2.d;
            this.a = cb4_c3;
            this.b = cb4_c3 == null;
        }
    }

    public Map$Entry b() {
        if (this.b) {
            this.b = false;
            cb4$c cb4_c = this.c.a;
            this.a = cb4_c;
            return cb4_c;
        }
        cb4$c cb4_c2 = this.a;
        cb4$c cb4_c3 = cb4_c2 != null ? cb4_c2.c : null;
        this.a = cb4_c3;
        return cb4_c3;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.b) {
            return this.c.a != null;
        }
        cb4$c cb4_c = this.a;
        return (cb4_c == null || cb4_c.c == null) ? false : true;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return b();
    }
}
