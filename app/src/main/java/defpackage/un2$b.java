package defpackage;

import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class un2$b implements un2 {
    @Override // defpackage.un2
    public void a(Level level, String str, Throwable th) {
        System.out.println("[" + level + "] " + str);
        th.printStackTrace(System.out);
    }

    @Override // defpackage.un2
    public void b(Level level, String str) {
        System.out.println("[" + level + "] " + str);
    }
}
