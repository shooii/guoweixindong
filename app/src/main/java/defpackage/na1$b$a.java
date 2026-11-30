package defpackage;

import java.util.Enumeration;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class na1$b$a implements Enumeration {
    public int a = 0;

    public HashMap a() {
        HashMap map = new HashMap();
        for (ua1 ua1Var : na1.i[this.a]) {
            map.put(ua1Var.b, ua1Var);
        }
        this.a++;
        return map;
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
