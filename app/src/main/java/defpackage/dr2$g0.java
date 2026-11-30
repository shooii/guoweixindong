package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$g0 extends z0 {
    public final Object a;
    public Object b;
    public final /* synthetic */ dr2 c;

    public dr2$g0(dr2 dr2Var, Object obj, Object obj2) {
        this.c = dr2Var;
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public boolean equals(Object obj) {
        if (obj instanceof Map$Entry) {
            Map$Entry map$Entry = (Map$Entry) obj;
            if (this.a.equals(map$Entry.getKey()) && this.b.equals(map$Entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public Object getKey() {
        return this.a;
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public Object getValue() {
        return this.b;
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public int hashCode() {
        return this.b.hashCode() ^ this.a.hashCode();
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public Object setValue(Object obj) {
        Object objPut = this.c.put(this.a, obj);
        this.b = obj;
        return objPut;
    }
}
