package androidx.room;

import java.lang.ref.WeakReference;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$e extends c$c {
    public final c b;
    public final WeakReference c;

    public c$e(c cVar, c$c c_c) {
        super(c_c.a);
        this.b = cVar;
        this.c = new WeakReference(c_c);
    }

    @Override // androidx.room.c$c
    public void b(Set set) {
        c$c c_c = (c$c) this.c.get();
        if (c_c == null) {
            this.b.k(this);
        } else {
            c_c.b(set);
        }
    }
}
