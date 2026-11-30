package defpackage;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ws0 implements hp0 {
    public Collection a;
    public Map b;
    public String c;
    public int d;

    public ws0(Collection collection, Map map, String str, int i) {
        this.a = collection;
        this.b = map;
        this.c = str;
        this.d = i;
    }

    @Override // defpackage.hp0
    public dp0 a(Map map) {
        EnumMap enumMap = new EnumMap(oo0.class);
        enumMap.putAll(map);
        Map map2 = this.b;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        Collection collection = this.a;
        if (collection != null) {
            enumMap.put(oo0.POSSIBLE_FORMATS, collection);
        }
        String str = this.c;
        if (str != null) {
            enumMap.put(oo0.CHARACTER_SET, str);
        }
        v23 v23Var = new v23();
        v23Var.e(enumMap);
        int i = this.d;
        if (i == 0) {
            return new dp0(v23Var);
        }
        if (i != 1) {
            return i != 2 ? new dp0(v23Var) : new xz2(v23Var);
        }
        return new wc2(v23Var);
    }

    public ws0(Collection collection) {
        this.a = collection;
    }

    public ws0() {
    }
}
