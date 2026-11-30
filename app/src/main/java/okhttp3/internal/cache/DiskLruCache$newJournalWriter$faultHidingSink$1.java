package okhttp3.internal.cache;

import defpackage.l21;
import defpackage.qi2;
import defpackage.y55;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DiskLruCache$newJournalWriter$faultHidingSink$1 extends qi2 implements Function1 {
    final /* synthetic */ DiskLruCache this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$newJournalWriter$faultHidingSink$1(DiskLruCache diskLruCache) {
        super(1);
        this.this$0 = diskLruCache;
    }

    public final void invoke(IOException iOException) {
        iOException.getClass();
        DiskLruCache diskLruCache = this.this$0;
        if (!Util.assertionsEnabled || Thread.holdsLock(diskLruCache)) {
            DiskLruCache.access$setHasJournalErrors$p(this.this$0, true);
        } else {
            l21.a(Thread.currentThread().getName(), " MUST hold lock on ", diskLruCache);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((IOException) obj);
        return y55.a;
    }
}
