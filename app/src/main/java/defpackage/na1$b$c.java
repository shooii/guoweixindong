package defpackage;

import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class na1$b$c implements Enumeration {
    public final Enumeration a;
    public final /* synthetic */ na1$b b;

    public na1$b$c(na1$b na1_b) {
        this.b = na1_b;
        this.a = Collections.enumeration(na1_b.a);
    }

    public Map a() {
        return new HashMap((Map) this.a.nextElement());
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.a.hasMoreElements();
    }

    @Override // java.util.Enumeration
    public /* bridge */ /* synthetic */ Object nextElement() {
        return a();
    }
}
