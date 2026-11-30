package defpackage;

import android.database.Cursor;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ma4 implements ya4$b {
    public final Map a;

    public ma4(Map map) {
        this.a = map;
    }

    public static ya4$b a(Map map) {
        return new ma4(map);
    }

    @Override // defpackage.ya4$b
    public Object apply(Object obj) {
        return ya4.f0(this.a, (Cursor) obj);
    }
}
