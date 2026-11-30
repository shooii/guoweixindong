package androidx.appcompat.widget;

import android.view.View;
import android.view.View$OnClickListener;
import defpackage.p2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionBarContextView$a implements View$OnClickListener {
    public final /* synthetic */ p2 a;
    public final /* synthetic */ ActionBarContextView b;

    public ActionBarContextView$a(ActionBarContextView actionBarContextView, p2 p2Var) {
        this.b = actionBarContextView;
        this.a = p2Var;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        this.a.c();
    }
}
