package defpackage;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class na1$b$b implements Enumeration {
    public int a = 0;
    public final /* synthetic */ na1$b b;

    public na1$b$b(na1$b na1_b) {
        this.b = na1_b;
    }

    public Map a() {
        this.a++;
        return new HashMap();
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.a < na1.i.length;
    }

    @Override // java.util.Enumeration
    public /* bridge */ /* synthetic */ Object nextElement() {
        return a();
    }
}
