package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import net.bitdynamic.bitdynamicapp.model.SherpaModelInfo;
import net.bitdynamic.bitdynamicapp.translate.OfflineTranslation;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class fj3 {
    public static final String[] k = {"你好！", "早上好！", "晚上好！", "你想吃什么？", "我要一个汉堡，还有一杯红茶。", "你能帮我一个忙吗？", "能帮我照张相吗？", "保持联系！", "多保重！", "再见！"};
    public static volatile fj3 l;
    public volatile zz3 c;
    public volatile ih4 d;
    public Context j;
    public final Object a = new Object();
    public final Object b = new Object();
    public volatile int e = -1;
    public volatile boolean f = false;
    public volatile boolean g = false;
    public volatile int h = 0;
    public final Handler i = new Handler(Looper.getMainLooper());

    public static /* synthetic */ void a(fj3 fj3Var, int i, Runnable runnable) {
        fj3Var.m(i, runnable);
    }

    public static /* synthetic */ void b(fj3 fj3Var, Context context, int i, Runnable runnable) {
        fj3Var.n(context, i, runnable);
    }

    public static /* synthetic */ void c(fj3 fj3Var) {
        fj3Var.o();
    }

    public static SherpaModelInfo e(boolean z) {
        SherpaModelInfo sherpaModelInfo = new SherpaModelInfo();
        if (z) {
            sherpaModelInfo.setModelType(1);
            sherpaModelInfo.setPath("matcha-icefall-zh-en.zip");
            return sherpaModelInfo;
        }
        sherpaModelInfo.setModelType(0);
        sherpaModelInfo.setPath("supertonic-3.zip");
        return sherpaModelInfo;
    }

    public static fj3 h() {
        if (l == null) {
            synchronized (fj3.class) {
                try {
                    if (l == null) {
                        l = new fj3();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return l;
    }

    public static boolean k(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            File file = new File(g85.j(context), str);
            if (file.exists() && file.length() > 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean r(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("zh") || str.startsWith("en");
    }

    public void d() {
        synchronized (this) {
            this.h++;
            this.g = false;
        }
    }

    public zz3 f(Context context) {
        zz3 zz3Var = this.c;
        if (zz3Var != null) {
            return zz3Var;
        }
        Context applicationContext = context.getApplicationContext();
        synchronized (this.a) {
            try {
                if (this.c != null) {
                    return this.c;
                }
                if (!k(applicationContext, "sherpa-onnx-qwen3-asr-0.6B.zip")) {
                    return null;
                }
                zz3 zz3Var2 = new zz3(applicationContext);
                SherpaModelInfo sherpaModelInfo = new SherpaModelInfo();
                sherpaModelInfo.setRecognizerType(0);
                sherpaModelInfo.setModelType(5);
                sherpaModelInfo.setPath("sherpa-onnx-qwen3-asr-0.6B.zip");
                zz3Var2.o(sherpaModelInfo);
                if (!zz3Var2.h()) {
                    zz3Var2.m();
                    return null;
                }
                this.c = zz3Var2;
                return this.c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ih4 g(Context context, SherpaModelInfo sherpaModelInfo) {
        if (sherpaModelInfo == null || TextUtils.isEmpty(sherpaModelInfo.getPath())) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        synchronized (this.b) {
            try {
                if (this.d != null && this.e == sherpaModelInfo.getModelType()) {
                    return this.d;
                }
                if (!k(applicationContext, sherpaModelInfo.getPath())) {
                    sherpaModelInfo.getPath();
                    return null;
                }
                ih4 ih4Var = new ih4(applicationContext);
                ih4Var.m();
                ih4Var.o(sherpaModelInfo);
                ih4Var.e();
                if (!ih4Var.k()) {
                    ih4Var.n();
                    sherpaModelInfo.getPath();
                    return null;
                }
                ih4 ih4Var2 = this.d;
                this.d = ih4Var;
                this.e = sherpaModelInfo.getModelType();
                if (ih4Var2 != null) {
                    ih4Var2.n();
                }
                sherpaModelInfo.getPath();
                return this.d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public SherpaModelInfo i() {
        try {
            cj2 cj2VarO = ej2.o();
            return e(r(cj2VarO == null ? null : cj2VarO.getTranslateCode()));
        } catch (Exception e) {
            e.getMessage();
            return e(false);
        }
    }

    public ih4 j(int i) {
        ih4 ih4Var = this.d;
        if (ih4Var == null || this.e != i) {
            return null;
        }
        return ih4Var;
    }

    public boolean l(int i) {
        return j(i) != null;
    }

    public final /* synthetic */ void m(int i, Runnable runnable) {
        if (i == this.h) {
            runnable.run();
        }
    }

    public final /* synthetic */ void n(Context context, int i, Runnable runnable) {
        try {
            System.currentTimeMillis();
            f(context);
            if (i != this.h) {
                synchronized (this) {
                    try {
                        if (i == this.h) {
                            this.g = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            if (runnable != null) {
                this.i.post(new ej3(this, i, runnable));
            }
            if (k(context, "Hy-MT1.5-1.8B-1.25bit.gguf")) {
                try {
                    OfflineTranslation.c().d(context);
                } catch (Exception e) {
                    Log.e("AABB", "翻译模型预加载失败: " + e.getMessage());
                }
            }
            if (i != this.h) {
                synchronized (this) {
                    try {
                        if (i == this.h) {
                            this.g = false;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return;
            }
            synchronized (this.b) {
                try {
                    if (this.d == null) {
                        g(context, i());
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            if (i != this.h) {
                synchronized (this) {
                    try {
                        if (i == this.h) {
                            this.g = false;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return;
            }
            this.f = true;
            System.currentTimeMillis();
            OfflineTranslation.c().e();
            synchronized (this) {
                try {
                    if (i == this.h) {
                        this.g = false;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            synchronized (this) {
                try {
                    if (i == this.h) {
                        this.g = false;
                    }
                    throw th6;
                } catch (Throwable th7) {
                    throw th7;
                }
            }
        }
    }

    public final /* synthetic */ void o() {
        synchronized (this.a) {
            try {
                if (this.c != null) {
                    this.c.m();
                    this.c = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.b) {
            try {
                if (this.d != null) {
                    this.d.n();
                    this.d = null;
                    this.e = -1;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            OfflineTranslation.c().b();
        } catch (Exception e) {
            Log.e("AABB", "释放翻译模型失败: " + e.getMessage());
        }
    }

    public void p(Context context, Runnable runnable) {
        int i;
        if (context == null) {
            return;
        }
        this.j = context.getApplicationContext();
        synchronized (this) {
            try {
                boolean z = this.c != null;
                if (this.f || (this.g && z)) {
                    i = -1;
                } else {
                    if (this.g) {
                        return;
                    }
                    this.g = true;
                    i = this.h + 1;
                    this.h = i;
                }
                if (i >= 0) {
                    new Thread(new dj3(this, this.j, i, runnable), "OfflineModelPreload").start();
                } else if (runnable != null) {
                    runnable.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void q() {
        if (this.c == null && this.d == null && !OfflineTranslation.c().e()) {
            return;
        }
        synchronized (this) {
            this.h++;
            this.g = false;
            this.f = false;
        }
        new Thread(new cj3(this), "OfflineModelRelease").start();
    }
}
