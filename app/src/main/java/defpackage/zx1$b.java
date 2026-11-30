package defpackage;

import android.text.TextUtils;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zx1$b {
    public final boolean a;
    public int b;
    public int c;
    public final ThreadFactory d = new zx1$c(null);
    public zx1$e e = zx1$e.d;
    public String f;
    public long g;

    public zx1$b(boolean z) {
        this.a = z;
    }

    public zx1 a() {
        if (TextUtils.isEmpty(this.f)) {
            yt.a("Name must be non-null and non-empty, but given: ", this.f);
            return null;
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.b, this.c, this.g, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new zx1$d(this.d, this.f, this.e, this.a));
        if (this.g != 0) {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        }
        return new zx1(threadPoolExecutor);
    }

    public zx1$b b(String str) {
        this.f = str;
        return this;
    }

    public zx1$b c(int i) {
        this.b = i;
        this.c = i;
        return this;
    }
}
