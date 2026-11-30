package androidx.appcompat.widget;

import android.view.View;
import defpackage.bc5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$b extends bc5 {
    public boolean a = false;
    public final /* synthetic */ int b;
    public final /* synthetic */ d c;

    public d$b(d dVar, int i) {
        this.c = dVar;
        this.b = i;
    }

    @Override // defpackage.bc5, defpackage.ac5
    public void a(View view) {
        this.a = true;
    }

    @Override // defpackage.ac5
    public void b(View view) {
        if (this.a) {
            return;
        }
        this.c.a.setVisibility(this.b);
    }

    @Override // defpackage.bc5, defpackage.ac5
    public void c(View view) {
        this.c.a.setVisibility(0);
    }
}
