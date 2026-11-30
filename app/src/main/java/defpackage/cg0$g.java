package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class cg0$g extends z0 {
    public final Object a;
    public int b;
    public final /* synthetic */ cg0 c;

    public cg0$g(cg0 cg0Var, int i) {
        this.c = cg0Var;
        this.a = cg0.access$100(cg0Var, i);
        this.b = i;
    }

    public final void a() {
        int i = this.b;
        if (i == -1 || i >= this.c.size() || !ci3.a(this.a, cg0.access$100(this.c, this.b))) {
            this.b = cg0.access$500(this.c, this.a);
        }
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public Object getKey() {
        return this.a;
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public Object getValue() {
        Map<Object, Object> mapDelegateOrNull = this.c.delegateOrNull();
        if (mapDelegateOrNull != null) {
            return o53.a(mapDelegateOrNull.get(this.a));
        }
        a();
        int i = this.b;
        return i == -1 ? o53.b() : cg0.access$600(this.c, i);
    }

    @Override // defpackage.z0, java.util.Map$Entry
    public Object setValue(Object obj) {
        Map<Object, Object> mapDelegateOrNull = this.c.delegateOrNull();
        if (mapDelegateOrNull != null) {
            return o53.a(mapDelegateOrNull.put(this.a, obj));
        }
        a();
        int i = this.b;
        cg0 cg0Var = this.c;
        if (i == -1) {
            cg0Var.put(this.a, obj);
            return o53.b();
        }
        Object objAccess$600 = cg0.access$600(cg0Var, i);
        cg0.access$1300(this.c, this.b, obj);
        return objAccess$600;
    }
}
