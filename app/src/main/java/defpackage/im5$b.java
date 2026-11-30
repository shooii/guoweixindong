package defpackage;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class im5$b {
    public ThreadFactory a;
    public Thread$UncaughtExceptionHandler b;
    public String c;
    public Integer d;
    public Boolean e;
    public int f = im5.e();
    public int g = im5.f();
    public int h = 30;
    public BlockingQueue i;

    public static /* synthetic */ ThreadFactory d(im5$b im5_b) {
        return im5_b.a;
    }

    public static /* synthetic */ int e(im5$b im5_b) {
        return im5_b.f;
    }

    public static /* synthetic */ int g(im5$b im5_b) {
        return im5_b.h;
    }

    public static /* synthetic */ BlockingQueue h(im5$b im5_b) {
        return im5_b.i;
    }

    public static /* synthetic */ String i(im5$b im5_b) {
        return im5_b.c;
    }

    public static /* synthetic */ Integer j(im5$b im5_b) {
        return im5_b.d;
    }

    public static /* synthetic */ Boolean k(im5$b im5_b) {
        return im5_b.e;
    }

    public static /* synthetic */ Thread$UncaughtExceptionHandler l(im5$b im5_b) {
        return im5_b.b;
    }

    public final im5$b a(String str) {
        this.c = str;
        return this;
    }

    public final im5$b b(Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler) {
        if (thread$UncaughtExceptionHandler != null) {
            this.b = thread$UncaughtExceptionHandler;
            return this;
        }
        lj5.a("Uncaught exception handler must not be null!");
        return null;
    }

    public final im5 c() {
        im5 im5Var = new im5(this, (byte) 0);
        f();
        return im5Var;
    }

    public final void f() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }
}
