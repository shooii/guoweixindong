package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.l;
import defpackage.k04;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a extends h {
    public final /* synthetic */ a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a$a(a aVar, Context context, l lVar, View view) {
        super(context, lVar, view, false, k04.i);
        this.m = aVar;
        if (!((g) lVar.getItem()).l()) {
            View view2 = aVar.k;
            f(view2 == null ? (View) a.t(aVar) : view2);
        }
        j(aVar.C);
    }

    @Override // androidx.appcompat.view.menu.h
    public void e() {
        a aVar = this.m;
        aVar.z = null;
        aVar.D = 0;
        super.e();
    }
}
