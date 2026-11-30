package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j03$a {
    public final Map a = new HashMap();

    public void a() {
        this.a.clear();
    }

    public List b(Class cls) {
        j03$a$a j03_a_a = (j03$a$a) this.a.get(cls);
        if (j03_a_a == null) {
            return null;
        }
        return j03_a_a.a;
    }

    public void c(Class cls, List list) {
        if (((j03$a$a) this.a.put(cls, new j03$a$a(list))) == null) {
            return;
        }
        qh4.a("Already cached loaders for model: ", cls);
    }
}
