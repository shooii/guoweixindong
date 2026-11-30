package defpackage;

import android.content.Context;
import android.os.Process;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ja0 {
    public final Context a;
    public final Set b = new HashSet();

    public ja0(Context context) {
        this.a = context;
    }

    public boolean a(String[] strArr) {
        for (String str : strArr) {
            if (b(str)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(String str) {
        if (str == null) {
            xm5.a("permission is null");
            return false;
        }
        if (this.b.contains(str)) {
            return true;
        }
        boolean z = this.a.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        if (z) {
            this.b.add(str);
        }
        return z;
    }
}
