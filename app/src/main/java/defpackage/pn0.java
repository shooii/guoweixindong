package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface pn0 extends ln0 {
    long a(un0 un0Var);

    void close();

    default Map f() {
        return Collections.EMPTY_MAP;
    }

    Uri getUri();

    void i(s25 s25Var);
}
