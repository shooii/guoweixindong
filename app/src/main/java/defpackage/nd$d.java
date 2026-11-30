package defpackage;

import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nd$d implements Iterator, Map$Entry {
    public int a;
    public int b = -1;
    public boolean c;
    public final /* synthetic */ nd d;

    public nd$d(nd ndVar) {
        this.d = ndVar;
        this.a = ndVar.size() - 1;
    }

    public Map$Entry a() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        this.b++;
        this.c = true;
        return this;
    }

    @Override // java.util.Map$Entry
    public boolean equals(Object obj) {
        if (!this.c) {
            uk5.a("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (!(obj instanceof Map$Entry)) {
            return false;
        }
        Map$Entry map$Entry = (Map$Entry) obj;
        return bk0.c(map$Entry.getKey(), this.d.f(this.b)) && bk0.c(map$Entry.getValue(), this.d.j(this.b));
    }

    @Override // java.util.Map$Entry
    public Object getKey() {
        if (this.c) {
            return this.d.f(this.b);
        }
        uk5.a("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map$Entry
    public Object getValue() {
        if (this.c) {
            return this.d.j(this.b);
        }
        uk5.a("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b < this.a;
    }

    @Override // java.util.Map$Entry
    public int hashCode() {
        if (!this.c) {
            uk5.a("This container does not support retaining Map.Entry objects");
            return 0;
        }
        Object objF = this.d.f(this.b);
        Object objJ = this.d.j(this.b);
        return (objF == null ? 0 : objF.hashCode()) ^ (objJ != null ? objJ.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.c) {
            mq5.a();
            return;
        }
        this.d.h(this.b);
        this.b--;
        this.a--;
        this.c = false;
    }

    @Override // java.util.Map$Entry
    public Object setValue(Object obj) {
        if (this.c) {
            return this.d.i(this.b, obj);
        }
        uk5.a("This container does not support retaining Map.Entry objects");
        return null;
    }

    public String toString() {
        return getKey() + "=" + getValue();
    }
}
