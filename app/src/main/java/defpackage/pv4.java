package defpackage;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pv4 {
    public static final pv4 b = new pv4(new ArrayMap());
    public final Map a;

    public pv4(Map map) {
        this.a = map;
    }

    public static pv4 a(Pair pair) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        return new pv4(arrayMap);
    }

    public static pv4 b() {
        return b;
    }

    public static pv4 c(pv4 pv4Var) {
        ArrayMap arrayMap = new ArrayMap();
        for (String str : pv4Var.e()) {
            arrayMap.put(str, pv4Var.d(str));
        }
        return new pv4(arrayMap);
    }

    public Object d(String str) {
        return this.a.get(str);
    }

    public Set e() {
        return this.a.keySet();
    }

    public final String toString() {
        return "android.hardware.camera2.CaptureRequest.setTag.CX";
    }
}
