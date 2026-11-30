package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class g56 implements Iterator {
    public int a;
    public int b;
    public int c = -1;
    public final /* synthetic */ s56 d;

    public /* synthetic */ g56(s56 s56Var, d56 d56Var) {
        this.d = s56Var;
        this.a = s56.zza(s56Var);
        this.b = s56Var.zze();
    }

    public abstract Object a(int i);

    public final void b() {
        if (s56.zza(this.d) == this.a) {
            return;
        }
        td.a();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        b();
        if (!hasNext()) {
            gv.a();
            return null;
        }
        int i = this.b;
        this.c = i;
        Object objA = a(i);
        this.b = this.d.zzf(this.b);
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        b();
        p06.e(this.c >= 0, "no calls to next() since the last call to remove()");
        this.a += 32;
        int i = this.c;
        s56 s56Var = this.d;
        s56Var.remove(s56.zzg(s56Var, i));
        this.b--;
        this.c = -1;
    }
}
