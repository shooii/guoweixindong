package defpackage;

import androidx.media3.exoplayer.q;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jw0$c extends jw0$i implements Comparable {
    public final int e;
    public final int f;

    public jw0$c(int i, d25 d25Var, int i2, jw0$e jw0_e, int i3) {
        super(i, d25Var, i2);
        this.e = q.m(i3, jw0_e.I0) ? 1 : 0;
        this.f = this.d.e();
    }

    public static int c(List list, List list2) {
        return ((jw0$c) list.get(0)).d((jw0$c) list2.get(0));
    }

    public static p e(int i, d25 d25Var, jw0$e jw0_e, int[] iArr) {
        p$a p_aBuilder = p.builder();
        for (int i2 = 0; i2 < d25Var.a; i2++) {
            p_aBuilder.j(new jw0$c(i, d25Var, i2, jw0_e, iArr[i2]));
        }
        return p_aBuilder.n();
    }

    @Override // defpackage.jw0$i
    public int a() {
        return this.e;
    }

    @Override // defpackage.jw0$i
    public /* bridge */ /* synthetic */ boolean b(jw0$i jw0_i) {
        return f((jw0$c) jw0_i);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return d((jw0$c) obj);
    }

    public int d(jw0$c jw0_c) {
        return Integer.compare(this.f, jw0_c.f);
    }

    public boolean f(jw0$c jw0_c) {
        return false;
    }
}
