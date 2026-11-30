package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ik0 {
    static long a(ik0 ik0Var) {
        return ik0Var.get("exo_len", -1L);
    }

    static Uri b(ik0 ik0Var) {
        String strC = ik0Var.c("exo_redir", null);
        if (strC == null) {
            return null;
        }
        return Uri.parse(strC);
    }

    String c(String str, String str2);

    long get(String str, long j);
}
