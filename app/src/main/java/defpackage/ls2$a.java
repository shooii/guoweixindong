package defpackage;

import android.view.View;
import android.widget.AdapterView;
import android.widget.AdapterView$OnItemClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ls2$a implements AdapterView$OnItemClickListener {
    public final /* synthetic */ ls2 a;

    public ls2$a(ls2 ls2Var) {
        this.a = ls2Var;
    }

    @Override // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ls2 ls2Var = this.a;
        ls2.c(this.a, i < 0 ? ls2.b(ls2Var).v() : ls2Var.getAdapter().getItem(i));
        AdapterView$OnItemClickListener onItemClickListener = this.a.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i < 0) {
                view = ls2.b(this.a).y();
                i = ls2.b(this.a).x();
                j = ls2.b(this.a).w();
            }
            onItemClickListener.onItemClick(ls2.b(this.a).o(), view, i, j);
        }
        ls2.b(this.a).dismiss();
    }
}
