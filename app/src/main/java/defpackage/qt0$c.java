package defpackage;

import com.google.common.collect.p0;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qt0$c extends ks1 {
    public final Map a;

    public qt0$c(Map map) {
        this.a = map;
    }

    public static /* synthetic */ boolean a(Map$Entry map$Entry) {
        return map$Entry.getKey() != null;
    }

    public static /* synthetic */ boolean c(String str) {
        return str != null;
    }

    @Override // defpackage.ks1, java.util.Map
    public boolean containsKey(Object obj) {
        return obj != null && super.containsKey(obj);
    }

    @Override // defpackage.ks1, java.util.Map
    public boolean containsValue(Object obj) {
        return super.standardContainsValue(obj);
    }

    public List d(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) super.get(obj);
    }

    @Override // defpackage.ls1
    public /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // defpackage.ks1, java.util.Map, java.util.SortedMap
    public Set entrySet() {
        return p0.b(super.entrySet(), new rt0());
    }

    @Override // defpackage.ks1, java.util.Map
    public boolean equals(Object obj) {
        return obj != null && super.standardEquals(obj);
    }

    @Override // defpackage.ks1, java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return d(obj);
    }

    @Override // defpackage.ks1, java.util.Map
    public int hashCode() {
        return super.standardHashCode();
    }

    @Override // defpackage.ks1, java.util.Map
    public boolean isEmpty() {
        return super.isEmpty() || (super.size() == 1 && super.containsKey(null));
    }

    @Override // defpackage.ks1, java.util.Map, java.util.SortedMap
    public Set keySet() {
        return p0.b(super.keySet(), new st0());
    }

    @Override // defpackage.ks1, java.util.Map
    public int size() {
        return super.size() - (super.containsKey(null) ? 1 : 0);
    }

    @Override // defpackage.ks1, defpackage.ls1
    public Map delegate() {
        return this.a;
    }
}
