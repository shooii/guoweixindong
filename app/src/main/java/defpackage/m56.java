package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class m56 extends k36 {
    public final Object a;
    public int b;
    public final /* synthetic */ s56 c;

    public m56(s56 s56Var, int i) {
        this.c = s56Var;
        this.a = s56.zzg(s56Var, i);
        this.b = i;
    }

    public final void a() {
        int i = this.b;
        if (i == -1 || i >= this.c.size() || !j06.a(this.a, s56.zzg(this.c, this.b))) {
            this.b = s56.zzd(this.c, this.a);
        }
    }

    @Override // defpackage.k36, java.util.Map$Entry
    public final Object getKey() {
        return this.a;
    }

    @Override // defpackage.k36, java.util.Map$Entry
    public final Object getValue() {
        Map mapZzl = this.c.zzl();
        if (mapZzl != null) {
            return mapZzl.get(this.a);
        }
        a();
        int i = this.b;
        if (i == -1) {
            return null;
        }
        return s56.zzj(this.c, i);
    }

    @Override // java.util.Map$Entry
    public final Object setValue(Object obj) {
        Map mapZzl = this.c.zzl();
        if (mapZzl != null) {
            return mapZzl.put(this.a, obj);
        }
        a();
        int i = this.b;
        s56 s56Var = this.c;
        if (i == -1) {
            s56Var.put(this.a, obj);
            return null;
        }
        Object objZzj = s56.zzj(s56Var, i);
        s56.zzn(s56Var, this.b, obj);
        return objZzj;
    }
}
