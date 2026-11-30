package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class yq2$c implements Map$Entry, yh2 {
    public final yq2 a;
    public final int b;
    public final int c;

    public yq2$c(yq2 yq2Var, int i) {
        yq2Var.getClass();
        this.a = yq2Var;
        this.b = i;
        this.c = yq2.access$getModCount$p(yq2Var);
    }

    private final void a() {
        if (yq2.access$getModCount$p(this.a) != this.c) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map$Entry
    public boolean equals(Object obj) {
        if (!(obj instanceof Map$Entry)) {
            return false;
        }
        Map$Entry map$Entry = (Map$Entry) obj;
        return nc2.a(map$Entry.getKey(), getKey()) && nc2.a(map$Entry.getValue(), getValue());
    }

    @Override // java.util.Map$Entry
    public Object getKey() {
        a();
        return yq2.access$getKeysArray$p(this.a)[this.b];
    }

    @Override // java.util.Map$Entry
    public Object getValue() {
        a();
        Object[] objArrAccess$getValuesArray$p = yq2.access$getValuesArray$p(this.a);
        objArrAccess$getValuesArray$p.getClass();
        return objArrAccess$getValuesArray$p[this.b];
    }

    @Override // java.util.Map$Entry
    public int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map$Entry
    public Object setValue(Object obj) {
        a();
        this.a.checkIsMutable$kotlin_stdlib();
        Object[] objArrAccess$allocateValuesArray = yq2.access$allocateValuesArray(this.a);
        int i = this.b;
        Object obj2 = objArrAccess$allocateValuesArray[i];
        objArrAccess$allocateValuesArray[i] = obj;
        return obj2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
