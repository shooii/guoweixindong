package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dt0$e extends Exception {
    private dt0$e(UUID uuid) {
        super("Media does not support uuid: " + uuid);
    }

    public /* synthetic */ dt0$e(UUID uuid, dt0$a dt0_a) {
        this(uuid);
    }
}
