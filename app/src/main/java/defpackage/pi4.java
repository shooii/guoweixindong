package defpackage;

import androidx.camera.core.b;
import androidx.camera.core.c;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pi4 extends b {
    public final AtomicBoolean d;

    public pi4(c cVar) {
        super(cVar);
        this.d = new AtomicBoolean(false);
    }

    @Override // androidx.camera.core.b, androidx.camera.core.c, java.lang.AutoCloseable
    public void close() {
        if (this.d.getAndSet(true)) {
            return;
        }
        super.close();
    }
}
