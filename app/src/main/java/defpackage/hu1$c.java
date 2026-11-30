package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hu1$c extends d35 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ hu1 g;

    public hu1$c(hu1 hu1Var, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.g = hu1Var;
        this.a = obj;
        this.b = arrayList;
        this.c = obj2;
        this.d = arrayList2;
        this.e = obj3;
        this.f = arrayList3;
    }

    @Override // defpackage.d35, defpackage.a35$f
    public void a(a35 a35Var) {
        Object obj = this.a;
        if (obj != null) {
            this.g.w(obj, this.b, null);
        }
        Object obj2 = this.c;
        if (obj2 != null) {
            this.g.w(obj2, this.d, null);
        }
        Object obj3 = this.e;
        if (obj3 != null) {
            this.g.w(obj3, this.f, null);
        }
    }

    @Override // defpackage.a35$f
    public void b(a35 a35Var) {
        a35Var.O(this);
    }
}
