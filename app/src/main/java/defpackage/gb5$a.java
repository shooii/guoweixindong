package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class gb5$a extends u74 implements tv1 {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb5$a(View view, rk0 rk0Var) {
        super(2, rk0Var);
        this.$this_allViews = view;
    }

    @Override // defpackage.mn
    public final rk0 create(Object obj, rk0 rk0Var) {
        gb5$a gb5_a = new gb5$a(this.$this_allViews, rk0Var);
        gb5_a.L$0 = obj;
        return gb5_a;
    }

    public final Object invoke(je4 je4Var, rk0 rk0Var) {
        return ((gb5$a) create(je4Var, rk0Var)).invokeSuspend(y55.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r1.b(r6, r5) == r0) goto L17;
     */
    @Override // defpackage.mn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        je4 je4Var;
        Object objB = pc2.b();
        int i = this.label;
        if (i == 0) {
            x74.b(obj);
            je4Var = (je4) this.L$0;
            View view = this.$this_allViews;
            this.L$0 = je4Var;
            this.label = 1;
            if (je4Var.a(view, this) != objB) {
            }
            return objB;
        }
        if (i == 1) {
            je4Var = (je4) this.L$0;
            x74.b(obj);
        } else {
            if (i != 2) {
                uk5.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x74.b(obj);
        }
        return y55.a;
        View view2 = this.$this_allViews;
        if (view2 instanceof ViewGroup) {
            he4 he4VarB = cb5.b((ViewGroup) view2);
            this.L$0 = null;
            this.label = 2;
        }
        return y55.a;
    }

    @Override // defpackage.tv1
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((je4) obj, (rk0) obj2);
    }
}
