package defpackage;

import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cb5$d implements he4 {
    public final /* synthetic */ ViewGroup a;

    public cb5$d(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    public Iterator iterator() {
        return new a45(cb5.a(this.a).iterator(), cb5$b.INSTANCE);
    }
}
