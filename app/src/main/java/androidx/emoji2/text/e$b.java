package androidx.emoji2.text;

import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import defpackage.hw3;
import defpackage.i55;
import defpackage.rr1;
import defpackage.sr1;
import defpackage.tl5;
import defpackage.vr1$a;
import defpackage.vr1$b;
import defpackage.y15;
import defpackage.zh0;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$b implements c$g {
    public final Context a;
    public final rr1 b;
    public final e$a c;
    public final Object d = new Object();
    public Handler e;
    public Executor f;
    public ThreadPoolExecutor g;
    public c$h h;
    public ContentObserver i;
    public Runnable j;

    public e$b(Context context, rr1 rr1Var, e$a e_a) {
        hw3.h(context, "Context cannot be null");
        hw3.h(rr1Var, "FontRequest cannot be null");
        this.a = context.getApplicationContext();
        this.b = rr1Var;
        this.c = e_a;
    }

    @Override // androidx.emoji2.text.c$g
    public void a(c$h c_h) {
        hw3.h(c_h, "LoaderCallback cannot be null");
        synchronized (this.d) {
            this.h = c_h;
        }
        d();
    }

    public final void b() {
        synchronized (this.d) {
            try {
                this.h = null;
                ContentObserver contentObserver = this.i;
                if (contentObserver != null) {
                    this.c.c(this.a, contentObserver);
                    this.i = null;
                }
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacks(this.j);
                }
                this.e = null;
                ThreadPoolExecutor threadPoolExecutor = this.g;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f = null;
                this.g = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c() {
        synchronized (this.d) {
            try {
                if (this.h == null) {
                    return;
                }
                try {
                    vr1$b vr1_bE = e();
                    int iB = vr1_bE.b();
                    if (iB == 2) {
                        synchronized (this.d) {
                        }
                    }
                    if (iB != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + iB + ")");
                    }
                    try {
                        y15.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        Typeface typefaceA = this.c.a(this.a, vr1_bE);
                        ByteBuffer byteBufferA = i55.a(this.a, null, vr1_bE.d());
                        if (byteBufferA == null || typefaceA == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        f fVarB = f.b(typefaceA, byteBufferA);
                        y15.b();
                        synchronized (this.d) {
                            try {
                                c$h c_h = this.h;
                                if (c_h != null) {
                                    c_h.b(fVarB);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        b();
                    } catch (Throwable th2) {
                        y15.b();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    synchronized (this.d) {
                        try {
                            c$h c_h2 = this.h;
                            if (c_h2 != null) {
                                c_h2.a(th3);
                            }
                            b();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    public void d() {
        synchronized (this.d) {
            try {
                if (this.h == null) {
                    return;
                }
                Executor executor = this.f;
                Executor executor2 = executor;
                if (executor == null) {
                    ThreadPoolExecutor threadPoolExecutorB = zh0.b("emojiCompat");
                    this.g = threadPoolExecutorB;
                    this.f = threadPoolExecutorB;
                    executor2 = threadPoolExecutorB;
                }
                executor2.execute(new sr1(this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final vr1$b e() {
        try {
            vr1$a vr1_aB = this.c.b(this.a, this.b);
            if (vr1_aB.c() != 0) {
                throw new RuntimeException("fetchFonts failed (" + vr1_aB.c() + ")");
            }
            vr1$b[] vr1_bArrB = vr1_aB.b();
            if (vr1_bArrB != null && vr1_bArrB.length != 0) {
                return vr1_bArrB[0];
            }
            tl5.a("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager$NameNotFoundException e) {
            uy4.a("provider not found", e);
            return null;
        }
    }

    public void f(Executor executor) {
        synchronized (this.d) {
            this.f = executor;
        }
    }
}
