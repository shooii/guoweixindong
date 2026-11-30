package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h81 {
    public final List a = new ArrayList();

    public synchronized void a(Class cls, e81 e81Var) {
        this.a.add(new h81$a(cls, e81Var));
    }

    public synchronized e81 b(Class cls) {
        for (h81$a h81_a : this.a) {
            if (h81_a.a(cls)) {
                return h81_a.b;
            }
        }
        return null;
    }
}
