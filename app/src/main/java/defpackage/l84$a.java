package defpackage;

import androidx.camera.core.c$a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l84$a implements c$a {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ByteBuffer c;

    public l84$a(int i, int i2, ByteBuffer byteBuffer) {
        this.a = i;
        this.b = i2;
        this.c = byteBuffer;
    }

    @Override // androidx.camera.core.c$a
    public int a() {
        return this.a;
    }

    @Override // androidx.camera.core.c$a
    public int b() {
        return this.b;
    }

    @Override // androidx.camera.core.c$a
    public ByteBuffer getBuffer() {
        return this.c;
    }
}
