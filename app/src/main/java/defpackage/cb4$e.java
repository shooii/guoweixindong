package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class cb4$e extends cb4$f implements Iterator {
    public cb4$c a;
    public cb4$c b;

    public cb4$e(cb4$c cb4_c, cb4$c cb4_c2) {
        this.a = cb4_c2;
        this.b = cb4_c;
    }

    @Override // defpackage.cb4$f
    public void a(cb4$c cb4_c) {
        cb4$c cb4_c2 = this.a;
        if (cb4_c2 == cb4_c && cb4_c == this.b) {
            cb4_c2 = null;
            this.b = null;
            this.a = null;
        }
        if (cb4_c2 == cb4_c) {
            this.a = b(cb4_c2);
        }
        if (this.b == cb4_c) {
            this.b = e();
        }
    }

    public abstract cb4$c b(cb4$c cb4_c);

    public abstract cb4$c c(cb4$c cb4_c);

    public Map$Entry d() {
        cb4$c cb4_c = this.b;
        this.b = e();
        return cb4_c;
    }

    public final cb4$c e() {
        cb4$c cb4_c = this.b;
        cb4$c cb4_c2 = this.a;
        if (cb4_c == cb4_c2 || cb4_c2 == null) {
            return null;
        }
        return c(cb4_c);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return d();
    }
}
