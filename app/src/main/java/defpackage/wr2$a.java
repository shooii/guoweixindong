package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class wr2$a implements vr2$a {
    public final Map a = new HashMap(3);

    @Override // defpackage.vr2$a
    public vr2$a a(Class cls, ek4 ek4Var) {
        Map map = this.a;
        if (ek4Var == null) {
            map.remove(cls);
            return this;
        }
        map.put(cls, ek4Var);
        return this;
    }

    @Override // defpackage.vr2$a
    public vr2 build() {
        return new wr2(Collections.unmodifiableMap(this.a));
    }
}
