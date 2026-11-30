package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class j54 implements i54 {
    public final Map a = new HashMap(3);

    @Override // defpackage.i54
    public Object a(bz3 bz3Var) {
        return this.a.get(bz3Var);
    }

    @Override // defpackage.i54
    public void b(bz3 bz3Var, Object obj) {
        Map map = this.a;
        if (obj == null) {
            map.remove(bz3Var);
        } else {
            map.put(bz3Var, obj);
        }
    }
}
