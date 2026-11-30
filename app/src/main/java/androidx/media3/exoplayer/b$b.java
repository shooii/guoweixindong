package androidx.media3.exoplayer;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b$b {
    public final Map a;

    public b$b(b bVar) {
        this.a = new HashMap(b.a(bVar));
    }

    public b a() {
        return new b(this.a, null);
    }

    public b$b b(String str) {
        this.a.remove(str);
        return this;
    }

    public b$b c(String str, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            this.a.put(str, null);
            return this;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byteBufferAllocate.put(byteBuffer.duplicate());
        byteBufferAllocate.flip();
        this.a.put(str, byteBufferAllocate);
        return this;
    }

    public b$b d(String str, float f) {
        this.a.put(str, Float.valueOf(f));
        return this;
    }

    public b$b e(String str, int i) {
        this.a.put(str, Integer.valueOf(i));
        return this;
    }

    public b$b f(String str, long j) {
        this.a.put(str, Long.valueOf(j));
        return this;
    }

    public b$b g(String str, String str2) {
        this.a.put(str, str2);
        return this;
    }

    public b$b() {
        this.a = new HashMap();
    }

    public /* synthetic */ b$b(b bVar, b$a b_a) {
        this(bVar);
    }
}
