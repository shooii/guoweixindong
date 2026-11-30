package defpackage;

import android.view.View;
import android.view.View$OnAttachStateChangeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yt1$a implements View$OnAttachStateChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ yt1 b;

    public yt1$a(yt1 yt1Var, View view) {
        this.b = yt1Var;
        this.a = view;
    }

    @Override // android.view.View$OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.a.removeOnAttachStateChangeListener(this);
        va5.a0(this.a);
    }

    @Override // android.view.View$OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
    }
}
