package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class db4$a implements hh1$d {
    public final /* synthetic */ db4 a;

    public db4$a(db4 db4Var) {
        this.a = db4Var;
    }

    @Override // defpackage.hh1$d
    public /* bridge */ /* synthetic */ Object a() {
        return b();
    }

    public db4$b b() {
        try {
            return new db4$b(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e) {
            t42.a(e);
            return null;
        }
    }
}
