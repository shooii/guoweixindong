package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ne6 implements f81 {
    public static final g63 d = new ke6();
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public final g63 c = d;

    @Override // defpackage.f81
    public final /* bridge */ /* synthetic */ f81 a(Class cls, g63 g63Var) {
        this.a.put(cls, g63Var);
        this.b.remove(cls);
        return this;
    }

    public final qe6 b() {
        return new qe6(new HashMap(this.a), new HashMap(this.b), this.c);
    }
}
