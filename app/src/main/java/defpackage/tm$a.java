package defpackage;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class tm$a implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ tm c;

    public tm$a(tm tmVar, View view, FrameLayout frameLayout) {
        this.c = tmVar;
        this.a = view;
        this.b = frameLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.y(this.a, this.b);
    }
}
