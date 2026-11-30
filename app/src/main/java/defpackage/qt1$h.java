package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qt1$h implements w2 {
    public final /* synthetic */ qt1 a;

    public qt1$h(qt1 qt1Var) {
        this.a = qt1Var;
    }

    @Override // defpackage.w2
    public /* bridge */ /* synthetic */ void a(Object obj) {
        b((v2) obj);
    }

    public void b(v2 v2Var) {
        qt1$l qt1_l = (qt1$l) this.a.G.pollLast();
        if (qt1_l == null) {
            Log.w("FragmentManager", "No Activities were started for result for " + this);
            return;
        }
        String str = qt1_l.a;
        int i = qt1_l.b;
        ws1 ws1VarI = qt1.f(this.a).i(str);
        if (ws1VarI != null) {
            ws1VarI.o0(i, v2Var.b(), v2Var.a());
            return;
        }
        Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
    }
}
