package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bu1$c {
    public static final bu1$c$a c = new bu1$c$a(null);
    public static final bu1$c d = new bu1$c(uf4.d(), null, lr2.g());
    public final Set a;
    public final Map b;

    public bu1$c(Set set, bu1$b bu1_b, Map map) {
        set.getClass();
        map.getClass();
        this.a = set;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map$Entry map$Entry : map.entrySet()) {
            linkedHashMap.put((String) map$Entry.getKey(), (Set) map$Entry.getValue());
        }
        this.b = linkedHashMap;
    }

    public final Set a() {
        return this.a;
    }

    public final bu1$b b() {
        return null;
    }

    public final Map c() {
        return this.b;
    }
}
