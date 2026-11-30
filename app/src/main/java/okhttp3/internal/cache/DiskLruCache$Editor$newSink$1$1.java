package okhttp3.internal.cache;

import defpackage.qi2;
import defpackage.y55;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DiskLruCache$Editor$newSink$1$1 extends qi2 implements Function1 {
    final /* synthetic */ DiskLruCache this$0;
    final /* synthetic */ DiskLruCache$Editor this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$Editor$newSink$1$1(DiskLruCache diskLruCache, DiskLruCache$Editor diskLruCache$Editor) {
        super(1);
        this.this$0 = diskLruCache;
        this.this$1 = diskLruCache$Editor;
    }

    public final void invoke(IOException iOException) {
        iOException.getClass();
        DiskLruCache diskLruCache = this.this$0;
        DiskLruCache$Editor diskLruCache$Editor = this.this$1;
        synchronized (diskLruCache) {
            diskLruCache$Editor.detach$okhttp();
            y55 y55Var = y55.a;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((IOException) obj);
        return y55.a;
    }
}
