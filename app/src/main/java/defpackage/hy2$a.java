package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class hy2$a implements hy2$c {
    public final ByteBuffer a;

    public hy2$a(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
    }

    @Override // defpackage.hy2$c
    public int a() {
        return this.a.getInt();
    }

    @Override // defpackage.hy2$c
    public void b(int i) {
        ByteBuffer byteBuffer = this.a;
        byteBuffer.position(byteBuffer.position() + i);
    }

    @Override // defpackage.hy2$c
    public long c() {
        return hy2.c(this.a.getInt());
    }

    @Override // defpackage.hy2$c
    public long getPosition() {
        return this.a.position();
    }

    @Override // defpackage.hy2$c
    public int readUnsignedShort() {
        return hy2.d(this.a.getShort());
    }
}
