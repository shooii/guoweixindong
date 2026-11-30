package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e74 {
    public final List a = new ArrayList();

    public synchronized void a(Class cls, d74 d74Var) {
        this.a.add(new e74$a(cls, d74Var));
    }

    public synchronized d74 b(Class cls) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            e74$a e74_a = (e74$a) this.a.get(i);
            if (e74_a.a(cls)) {
                return e74_a.b;
            }
        }
        return null;
    }
}
