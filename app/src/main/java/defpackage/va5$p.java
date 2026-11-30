package defpackage;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class va5$p implements OnReceiveContentListener {
    public final fm3 a;

    public va5$p(fm3 fm3Var) {
        this.a = fm3Var;
    }

    public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        fk0 fk0VarG = fk0.g(contentInfo);
        fk0 fk0VarA = this.a.a(view, fk0VarG);
        if (fk0VarA == null) {
            return null;
        }
        return fk0VarA == fk0VarG ? contentInfo : fk0VarA.f();
    }
}
