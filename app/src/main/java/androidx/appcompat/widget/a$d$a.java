package androidx.appcompat.widget;

import android.view.View;
import defpackage.jh4;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$d$a extends js1 {
    public final /* synthetic */ a j;
    public final /* synthetic */ a$d k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a$d$a(a$d a_d, View view, a aVar) {
        super(view);
        this.k = a_d;
        this.j = aVar;
    }

    @Override // defpackage.js1
    public jh4 b() {
        a$e a_e = this.k.d.y;
        if (a_e == null) {
            return null;
        }
        return a_e.c();
    }

    @Override // defpackage.js1
    public boolean c() {
        this.k.d.K();
        return true;
    }

    @Override // defpackage.js1
    public boolean d() {
        a aVar = this.k.d;
        if (aVar.A != null) {
            return false;
        }
        aVar.B();
        return true;
    }
}
