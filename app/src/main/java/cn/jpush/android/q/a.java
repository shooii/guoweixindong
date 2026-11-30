package cn.jpush.android.q;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p.b;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static volatile a a;
    private a$a b;
    private String c;
    private d d;

    public void a(Context context) {
        if (b.a().b() <= 0) {
            Logger.d("InAppConnect", "no notify inapp cache to deal");
            return;
        }
        b(context);
        Logger.d("InAppConnect", "checkCacheOnRemoteProcess target=" + this.c);
        d dVarB = b.a().b(this.c);
        this.d = dVarB;
        if (dVarB == null) {
            Logger.d("InAppConnect", "no find  message match target");
        } else {
            Logger.d("InAppConnect", "start to deal cache notify inapp message");
            JCoreHelper.majorExecutor(context, "InAppConnect", new cn.jpush.android.o.a$a(context, this.d));
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053 A[Catch: all -> 0x0021, PHI: r8
  0x0053: PHI (r8v4 long) = (r8v1 long), (r8v6 long) binds: [B:26:0x0050, B:20:0x003a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0021, blocks: (B:6:0x000f, B:8:0x0016, B:32:0x005d, B:11:0x001c, B:16:0x0028, B:18:0x0032, B:28:0x0053, B:22:0x003d, B:24:0x0047, B:25:0x004e, B:5:0x000c), top: B:36:0x000c }] */
    public void b(Context context, d dVar, int i) {
        long jB;
        if (i == 1003 || i == 1002) {
            try {
                a(1002);
            } catch (Throwable th) {
                Logger.w("InAppConnect", "sendToMainHandler failed, " + th.getMessage());
                return;
            }
        }
        int i2 = dVar.bu;
        long jA = 0;
        if (1 == i2) {
            long j = dVar.aR;
            if (i == 1002) {
                jA = cn.jpush.android.r.b.a(context, j, true);
            }
        } else if (4 == i2) {
            jB = cn.jpush.android.o.a.a().b() ? cn.jpush.android.r.b.b(context, dVar.bR) : 0L;
            if (i == 1002) {
                jA = cn.jpush.android.r.b.a(context, jB, false);
            }
        } else {
            jB = cn.jpush.android.o.a.a().b() ? cn.jpush.android.r.b.b(context, dVar.bR) : dVar.bQ;
            if (i == 1002) {
                jA = cn.jpush.android.r.b.a(context, jB, false);
            }
        }
        if (i == 1005) {
            jA = 1000;
        }
        Bundle bundle = new Bundle();
        bundle.putString("n_content", dVar.c());
        Message message = new Message();
        message.what = i;
        message.arg1 = (int) jA;
        message.setData(bundle);
        b().sendMessageDelayed(message, jA);
        Logger.dd("InAppConnect", "notify inapp send to handler succeed, delayTime: " + jA + ", what: " + i);
    }

    public void a(int i) {
        if (b().hasMessages(i)) {
            Logger.d("InAppConnect", "removeHandler remove waht=" + i);
            b().removeMessages(i);
        }
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public void a(Context context, Bundle bundle, String str) {
        if (context != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, str, bundle);
        }
    }

    public void a(Context context, d dVar) {
        if (context == null || dVar == null) {
            return;
        }
        Logger.d("InAppConnect", "start to process notify message");
        cn.jpush.android.d.b.a(context, dVar);
    }

    public void a(Context context, d dVar, int i) {
        b(context, dVar, i);
    }

    public void a(Context context, d dVar, String str) {
        Logger.d("InAppConnect", "processOnRemoteProcess mCurrentTarget=" + this.c);
        if (dVar == null) {
            Logger.d("InAppConnect", "parsing json failed");
            cn.jpush.android.helper.d.a(context, str, 2004L, 4);
        } else {
            if (40 != dVar.bt) {
                cn.jpush.android.helper.d.a(context, dVar.d, 2005L, 4);
            }
            b.a().a(dVar);
            a().b(context, dVar, "check_can_show_message");
        }
    }

    public void a(Context context, String str) {
        cn.jpush.android.o.a.a().b(context, str);
    }

    public void a(Context context, boolean z) {
        if (z) {
            cn.jpush.android.ad.d.d(context, this.d.d);
            b.a().b(this.d);
        }
        b.a().c(this.d.d);
    }

    private void b(Context context) {
        List<d> listA = b.a().a(104);
        if (listA == null || listA.isEmpty() || 1 != cn.jpush.android.x.b.d(context)) {
            return;
        }
        Logger.d("InAppConnect", "is Notification Enabled ON");
        for (d dVar : listA) {
            Logger.d("InAppConnect", "is show:" + dVar.d);
            a(context, dVar);
        }
        b.a().a(listA);
    }

    private synchronized Handler b() {
        if (this.b == null) {
            try {
                this.b = new a$a(Looper.getMainLooper());
            } catch (Throwable th) {
                Logger.w("InAppConnect", "build handle failed, " + th.getMessage());
                try {
                    this.b = new a$a(Looper.getMainLooper());
                } catch (Throwable unused) {
                }
            }
        }
        return this.b;
    }

    public void b(Context context, d dVar, String str) {
        cn.jpush.android.x.b.a(context, str, dVar, (Intent) null);
    }

    public void b(Context context, String str) {
        Logger.d("InAppConnect", "onTargetChange localTarget=" + this.c + " newTarget=" + str);
        this.c = str;
        b.a().c();
    }
}
