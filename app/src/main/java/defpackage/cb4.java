package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cb4 implements Iterable {
    public cb4$c a;
    public cb4$c b;
    public final WeakHashMap c = new WeakHashMap();
    public int d = 0;

    public Map$Entry a() {
        return this.a;
    }

    public cb4$c c(Object obj) {
        cb4$c cb4_c = this.a;
        while (cb4_c != null && !cb4_c.a.equals(obj)) {
            cb4_c = cb4_c.c;
        }
        return cb4_c;
    }

    public cb4$d d() {
        cb4$d cb4_d = new cb4$d(this);
        this.c.put(cb4_d, Boolean.FALSE);
        return cb4_d;
    }

    public Iterator descendingIterator() {
        cb4$b cb4_b = new cb4$b(this.b, this.a);
        this.c.put(cb4_b, Boolean.FALSE);
        return cb4_b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cb4)) {
            return false;
        }
        cb4 cb4Var = (cb4) obj;
        if (size() != cb4Var.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = cb4Var.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map$Entry map$Entry = (Map$Entry) it.next();
            Object next = it2.next();
            if ((map$Entry == null && next != null) || (map$Entry != null && !map$Entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public Map$Entry f() {
        return this.b;
    }

    public cb4$c g(Object obj, Object obj2) {
        cb4$c cb4_c = new cb4$c(obj, obj2);
        this.d++;
        cb4$c cb4_c2 = this.b;
        if (cb4_c2 == null) {
            this.a = cb4_c;
            this.b = cb4_c;
            return cb4_c;
        }
        cb4_c2.c = cb4_c;
        cb4_c.d = cb4_c2;
        this.b = cb4_c;
        return cb4_c;
    }

    public Object h(Object obj, Object obj2) {
        cb4$c cb4_cC = c(obj);
        if (cb4_cC != null) {
            return cb4_cC.b;
        }
        g(obj, obj2);
        return null;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map$Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    public Object i(Object obj) {
        cb4$c cb4_cC = c(obj);
        if (cb4_cC == null) {
            return null;
        }
        this.d--;
        if (!this.c.isEmpty()) {
            Iterator it = this.c.keySet().iterator();
            while (it.hasNext()) {
                ((cb4$f) it.next()).a(cb4_cC);
            }
        }
        cb4$c cb4_c = cb4_cC.d;
        cb4$c cb4_c2 = cb4_cC.c;
        if (cb4_c != null) {
            cb4_c.c = cb4_c2;
        } else {
            this.a = cb4_c2;
        }
        cb4$c cb4_c3 = cb4_cC.c;
        if (cb4_c3 != null) {
            cb4_c3.d = cb4_c;
        } else {
            this.b = cb4_c;
        }
        cb4_cC.c = null;
        cb4_cC.d = null;
        return cb4_cC.b;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        cb4$a cb4_a = new cb4$a(this.a, this.b);
        this.c.put(cb4_a, Boolean.FALSE);
        return cb4_a;
    }

    public int size() {
        return this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb.append(((Map$Entry) it.next()).toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
