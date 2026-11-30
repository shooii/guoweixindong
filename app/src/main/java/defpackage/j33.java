package defpackage;

import android.util.ArrayMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j33 extends pv4 {
    public j33(Map map) {
        super(map);
    }

    public static j33 g() {
        return new j33(new ArrayMap());
    }

    public static j33 h(pv4 pv4Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : pv4Var.e()) {
            arrayMap.put(str, pv4Var.d(str));
        }
        return new j33(arrayMap);
    }

    public void f(pv4 pv4Var) {
        Map map;
        Map map2 = this.a;
        if (map2 == null || (map = pv4Var.a) == null) {
            return;
        }
        map2.putAll(map);
    }

    public void i(String str, Object obj) {
        this.a.put(str, obj);
    }
}
