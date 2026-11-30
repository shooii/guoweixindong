package androidx.media3.ui;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import defpackage.q14;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a implements jw1 {
    public final /* synthetic */ View a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ c c;

    public c$a(c cVar, View view, ViewGroup viewGroup) {
        this.c = cVar;
        this.a = view;
        this.b = viewGroup;
    }

    public void a(Throwable th) {
        this.a.setVisibility(8);
    }

    public void b(View view) {
        ViewGroup$LayoutParams layoutParams = this.a.getLayoutParams();
        if (layoutParams == null) {
            uk5.a("The media route button placeholder missing layout params.");
            return;
        }
        view.setId(q14.w);
        view.setLayoutParams(layoutParams);
        int iIndexOfChild = this.b.indexOfChild(this.a);
        this.b.removeView(this.a);
        this.b.addView(view, iIndexOfChild);
        view.setVisibility(0);
        c.x(this.c).V(view, true);
    }

    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((View) obj);
    }
}
