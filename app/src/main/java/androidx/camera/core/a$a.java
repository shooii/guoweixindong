package androidx.camera.core;

import android.media.Image$Plane;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a$a implements c$a {
    public final Image$Plane a;

    public a$a(Image$Plane image$Plane) {
        this.a = image$Plane;
    }

    @Override // androidx.camera.core.c$a
    public int a() {
        return this.a.getRowStride();
    }

    @Override // androidx.camera.core.c$a
    public int b() {
        return this.a.getPixelStride();
    }

    @Override // androidx.camera.core.c$a
    public ByteBuffer getBuffer() {
        return this.a.getBuffer();
    }
}
