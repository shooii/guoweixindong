package defpackage;

import android.text.TextUtils;
import java.util.Vector;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dl5$d {
    public Vector a;
    public volatile dl5$e b;

    public dl5$d() {
        this.a = new Vector();
        this.b = new dl5$e((byte) 0);
    }

    public final dl5$e a(String str) {
        if (TextUtils.isEmpty(str)) {
            return this.b;
        }
        for (int i = 0; i < this.a.size(); i++) {
            dl5$e dl5_e = (dl5$e) this.a.get(i);
            if (dl5_e != null && dl5_e.a().equals(str)) {
                return dl5_e;
            }
        }
        dl5$e dl5_e2 = new dl5$e((byte) 0);
        dl5_e2.c(str);
        this.a.add(dl5_e2);
        return dl5_e2;
    }

    public /* synthetic */ dl5$d(byte b) {
        this();
    }
}
