package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class lv implements Map$Entry {
    public final String a;
    public final lz0 b;

    public lv(String str, lz0 lz0Var) {
        this.a = str;
        this.b = lz0Var;
    }

    public String a() {
        return this.a;
    }

    public iz0 b() {
        return (iz0) this.b.get();
    }

    public iz0 c(iz0 iz0Var) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override // java.util.Map$Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lv)) {
            return false;
        }
        lv lvVar = (lv) obj;
        return this.a.equals(lvVar.a()) && this.b.equals(lvVar.b);
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ Object getKey() {
        return a();
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ Object getValue() {
        return b();
    }

    @Override // java.util.Map$Entry
    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @Override // java.util.Map$Entry
    public /* bridge */ /* synthetic */ Object setValue(Object obj) {
        return c((iz0) obj);
    }
}
