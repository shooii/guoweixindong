package defpackage;

import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wk {
    public final ByteBuffer a = ByteBuffer.allocateDirect(500);
    public bj3$e b;

    public final boolean a(bj3$d bj3_d, boolean z) {
        bj3$e bj3_e;
        bj3$b bj3_bB;
        int i = bj3_d.a;
        if (i == 2 || i == 15) {
            return true;
        }
        if (i != 3 || z) {
            return ((i != 6 && i != 3) || (bj3_e = this.b) == null || (bj3_bB = bj3$b.b(bj3_e, bj3_d)) == null || bj3_bB.a()) ? false : true;
        }
        return false;
    }

    public final void b() {
        ByteBuffer byteBuffer = this.a;
        byteBuffer.position(byteBuffer.limit());
    }

    public void c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, iPosition + 500));
        this.a.clear();
        this.a.put(byteBuffer);
        this.a.flip();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iLimit);
    }

    public void d() {
        this.b = null;
        b();
    }

    public int e(ByteBuffer byteBuffer, boolean z) {
        if (this.a.hasRemaining()) {
            f(bj3.e(this.a));
            b();
        }
        List listE = bj3.e(byteBuffer);
        f(listE);
        int size = listE.size() - 1;
        int i = 0;
        while (size >= 0 && a((bj3$d) listE.get(size), z)) {
            if (((bj3$d) listE.get(size)).a == 6 || ((bj3$d) listE.get(size)).a == 3) {
                i++;
            }
            size--;
        }
        if (i > 1 || size + 1 >= 8) {
            return byteBuffer.limit();
        }
        return size >= 0 ? ((bj3$d) listE.get(size)).b.limit() : byteBuffer.position();
    }

    public final void f(List list) {
        for (int i = 0; i < list.size(); i++) {
            if (((bj3$d) list.get(i)).a == 1) {
                this.b = bj3$e.a((bj3$d) list.get(i));
            }
        }
    }
}
