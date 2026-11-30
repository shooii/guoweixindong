package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class oz implements c40 {
    public final d50 b;
    public final Object a = new Object();
    public Map d = new HashMap();
    public Set e = new HashSet();
    public List f = new ArrayList();
    public int g = 0;
    public final List c = new ArrayList();

    public oz(d50 d50Var) {
        this.b = d50Var;
        try {
            f(Arrays.asList(d50Var.d()));
        } catch (n60 | s20 e) {
            wn2.d("Camera2CameraCoordinator", "Failed to get concurrent camera ids", e);
        }
    }

    @Override // defpackage.c40
    public void b(c40$a c40_a) {
        synchronized (this.a) {
            this.c.add(c40_a);
        }
    }

    @Override // defpackage.c40
    public String d(String str) {
        synchronized (this.a) {
            try {
                if (!this.d.containsKey(str)) {
                    return null;
                }
                List<String> list = (List) this.d.get(str);
                if (list == null) {
                    return null;
                }
                for (String str2 : list) {
                    Iterator it = this.f.iterator();
                    while (it.hasNext()) {
                        if (str2.equals(q00.a((v40) it.next()).c())) {
                            return str2;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.c40
    public int e() {
        int i;
        synchronized (this.a) {
            i = this.g;
        }
        return i;
    }

    @Override // defpackage.ha2
    public void f(List list) throws n60 {
        HashMap map = new HashMap();
        HashSet hashSet = new HashSet();
        try {
            for (Set set : this.b.e()) {
                if (list.containsAll(set)) {
                    ArrayList arrayList = new ArrayList(set);
                    if (arrayList.size() >= 2) {
                        String str = (String) arrayList.get(0);
                        String str2 = (String) arrayList.get(1);
                        try {
                            if (t40.a(this.b, str) && t40.a(this.b, str2)) {
                                hashSet.add(new HashSet(Arrays.asList(str, str2)));
                                if (!map.containsKey(str)) {
                                    map.put(str, new ArrayList());
                                }
                                ((List) map.get(str)).add(str2);
                                if (!map.containsKey(str2)) {
                                    map.put(str2, new ArrayList());
                                }
                                ((List) map.get(str2)).add(str);
                            }
                        } catch (c92 unused) {
                            wn2.a("Camera2CameraCoordinator", "Concurrent camera id pair: (" + str + ", " + str + ") is not backward compatible");
                        }
                    }
                }
            }
            synchronized (this.a) {
                this.d = map;
                this.e = hashSet;
                wn2.a("Camera2CameraCoordinator", "Updated concurrent camera map: " + this.d);
            }
        } catch (s20 e) {
            throw new n60("Failed to retrieve concurrent camera id info.", e);
        }
    }

    @Override // defpackage.c40
    public void h(int i) {
        synchronized (this.a) {
            try {
                int i2 = this.g;
                if (i == i2) {
                    return;
                }
                this.g = i;
                ArrayList arrayList = new ArrayList(this.c);
                if (i2 == 2 && i != 2) {
                    this.f.clear();
                }
                i(arrayList, i2, i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(List list, int i, int i2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((c40$a) it.next()).a(i, i2);
        }
    }

    @Override // defpackage.c40
    public void shutdown() {
        synchronized (this.a) {
            this.c.clear();
            this.d.clear();
            this.f.clear();
            this.e.clear();
            this.g = 0;
        }
    }
}
