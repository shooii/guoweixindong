package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cb4$c implements Map$Entry {
    public final Object a;
    public final Object b;
    public cb4$c c;
    public cb4$c d;

    public cb4$c(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    @Override // java.util.Map$Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cb4$c)) {
            return false;
        }
        cb4$c cb4_c = (cb4$c) obj;
        return this.a.equals(cb4_c.a) && this.b.equals(cb4_c.b);
    }

    @Override // java.util.Map$Entry
    public Object getKey() {
        return this.a;
    }

    @Override // java.util.Map$Entry
    public Object getValue() {
        return this.b;
    }

    @Override // java.util.Map$Entry
    public int hashCode() {
        return this.b.hashCode() ^ this.a.hashCode();
    }

    @Override // java.util.Map$Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public String toString() {
        return this.a + "=" + this.b;
    }
}
