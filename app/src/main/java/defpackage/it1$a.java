package defpackage;

import android.view.View;
import android.view.View$OnAttachStateChangeListener;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class it1$a implements View$OnAttachStateChangeListener {
    public final /* synthetic */ yt1 a;
    public final /* synthetic */ it1 b;

    public it1$a(it1 it1Var, yt1 yt1Var) {
        this.b = it1Var;
        this.a = yt1Var;
    }

    @Override // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        ws1 ws1VarK = this.a.k();
        this.a.m();
        sk4.p((ViewGroup) ws1VarK.I.getParent(), this.b.a).l();
    }

    @Override // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
