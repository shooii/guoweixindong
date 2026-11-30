package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y50 implements ha2 {
    public final Object a = new Object();
    public final Map b = new LinkedHashMap();
    public final Set c = new HashSet();
    public yl2 d;
    public iy$a e;
    public r40 f;

    public static /* synthetic */ void i(y50 y50Var, b50 b50Var) {
        synchronized (y50Var.a) {
            try {
                y50Var.c.remove(b50Var);
                if (y50Var.c.isEmpty()) {
                    hw3.g(y50Var.e);
                    y50Var.e.c(null);
                    y50Var.e = null;
                    y50Var.d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* synthetic */ Object j(y50 y50Var, iy$a iy_a) {
        synchronized (y50Var.a) {
            y50Var.e = iy_a;
        }
        return "CameraRepository-deinit";
    }

    @Override // defpackage.ha2
    public void f(List list) throws n60 {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, this.f.b(str));
            }
            synchronized (this.a) {
                try {
                    HashSet hashSet2 = new HashSet(this.b.keySet());
                    hashSet2.removeAll(list);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        arrayList.add((b50) this.b.get((String) it.next()));
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        if (this.b.containsKey(str2)) {
                            linkedHashMap.put(str2, (b50) this.b.get(str2));
                        } else {
                            linkedHashMap.put(str2, (b50) map.get(str2));
                        }
                    }
                    this.b.clear();
                    this.b.putAll(linkedHashMap);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        b50 b50Var = (b50) obj;
                        if (b50Var != null) {
                            b50Var.o();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (l60 e) {
            throw new n60("Failed to create CameraInternal", e);
        }
    }

    public yl2 k() {
        synchronized (this.a) {
            try {
                boolean zIsEmpty = this.b.isEmpty();
                yl2 yl2VarA = this.d;
                if (zIsEmpty) {
                    if (yl2VarA == null) {
                        yl2VarA = vw1.p(null);
                    }
                    return yl2VarA;
                }
                if (yl2VarA == null) {
                    yl2VarA = iy.a(new w50(this));
                    this.d = yl2VarA;
                }
                this.c.addAll(this.b.values());
                for (b50 b50Var : this.b.values()) {
                    b50Var.release().a(new x50(this, b50Var), b70.a());
                }
                this.b.clear();
                return yl2VarA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public b50 l(String str) {
        b50 b50Var;
        synchronized (this.a) {
            try {
                b50Var = (b50) this.b.get(str);
                if (b50Var == null) {
                    throw new IllegalArgumentException("Invalid camera: " + str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return b50Var;
    }

    public LinkedHashSet m() {
        LinkedHashSet linkedHashSet;
        synchronized (this.a) {
            linkedHashSet = new LinkedHashSet(this.b.values());
        }
        return linkedHashSet;
    }

    public void n(r40 r40Var) {
        this.f = r40Var;
        synchronized (this.a) {
            try {
                for (String str : r40Var.d()) {
                    wn2.a("CameraRepository", "Added camera: " + str);
                    b50 b50Var = (b50) this.b.put(str, r40Var.b(str));
                    if (b50Var != null) {
                        b50Var.release();
                    }
                }
            } catch (l60 e) {
                throw new c92(e);
            }
        }
    }
}
