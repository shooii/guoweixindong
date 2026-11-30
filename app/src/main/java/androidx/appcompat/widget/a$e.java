package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.h;
import defpackage.k04;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$e extends h {
    public final /* synthetic */ a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a$e(a aVar, Context context, e eVar, View view, boolean z) {
        super(context, eVar, view, z, k04.i);
        this.m = aVar;
        h(8388613);
        j(aVar.C);
    }

    @Override // androidx.appcompat.view.menu.h
    public void e() {
        if (a.r(this.m) != null) {
            a.s(this.m).close();
        }
        this.m.y = null;
        super.e();
    }
}
