package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class f34$a$a implements Serializable {
    public static final f34$a$a INSTANCE = new f34$a$a();
    private static final long serialVersionUID = 0;

    private f34$a$a() {
    }

    private final Object readResolve() {
        return f34.Default;
    }
}
