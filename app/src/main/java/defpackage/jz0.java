package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class jz0 implements Map {
    public final HashMap a;
    public final lz0$a b;

    public jz0(lz0$a lz0_a) {
        this.a = new HashMap();
        this.b = lz0_a;
    }

    public final void a() {
        Iterator it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            if (((lz0) ((Map$Entry) it.next()).getValue()).b()) {
                it.remove();
            }
        }
    }

    public iz0 b(Object obj) {
        lz0 lz0Var = (lz0) this.a.get(obj);
        if (lz0Var != null) {
            return (iz0) lz0Var.get();
        }
        return null;
    }

    public iz0 c(String str, iz0 iz0Var) {
        this.a.put(str, this.b.a(iz0Var));
        a();
        return iz0Var;
    }

    @Override // java.util.Map
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.a.containsKey(obj) && b(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            if (((lz0) it.next()).a(obj)) {
                return true;
            }
        }
        return false;
    }

    public iz0 d(Object obj) {
        lz0 lz0Var = (lz0) this.a.remove(obj);
        a();
        if (lz0Var != null) {
            return (iz0) lz0Var.get();
        }
        return null;
    }

    @Override // java.util.Map
    public Set entrySet() {
        HashSet hashSet = new HashSet();
        for (Map$Entry map$Entry : this.a.entrySet()) {
            lz0 lz0Var = (lz0) map$Entry.getValue();
            if (!lz0Var.b()) {
                hashSet.add(new lv((String) map$Entry.getKey(), this.b.a((iz0) lz0Var.get())));
            }
        }
        return hashSet;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return b(obj);
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        a();
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    public Set keySet() {
        return this.a.keySet();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        return c((String) obj, (iz0) obj2);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        for (Map$Entry map$Entry : map.entrySet()) {
            c((String) map$Entry.getKey(), (iz0) map$Entry.getValue());
        }
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ Object remove(Object obj) {
        return d(obj);
    }

    @Override // java.util.Map
    public int size() {
        a();
        return this.a.size();
    }

    @Override // java.util.Map
    public Collection values() {
        ArrayList arrayList = new ArrayList();
        for (lz0 lz0Var : this.a.values()) {
            if (!lz0Var.b()) {
                arrayList.add((iz0) lz0Var.get());
            }
        }
        return arrayList;
    }

    public jz0() {
        this(new jz0$a());
    }
}
