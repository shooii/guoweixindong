package cn.jpush.android.cache;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Sp$a {
    private static Handler a;
    private static Context e;
    private static final Object b = new Object();
    private static final LinkedList<Runnable> c = new LinkedList<>();
    private static boolean d = true;
    private static final Object f = new Object();

    public static void a(Context context, Runnable runnable, boolean z) {
        try {
            Handler handlerB = b(context);
            if (handlerB != null) {
                synchronized (b) {
                    try {
                        c.add(runnable);
                        if (z && d) {
                            handlerB.sendEmptyMessageDelayed(1, 100L);
                        } else {
                            handlerB.sendEmptyMessage(1);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            Logger.w("Sp", "sp task add queue failed, " + th2.getMessage());
        }
    }

    private static Handler b(Context context) {
        Handler sp$a$a;
        e = context != null ? context.getApplicationContext() : JPushConstants.getAppContext(null);
        Handler handler = a;
        if (handler != null) {
            return handler;
        }
        synchronized (b) {
            try {
                sp$a$a = a;
                if (sp$a$a == null) {
                    sp$a$a = new Sp$a$a(Looper.getMainLooper());
                    a = sp$a$a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sp$a$a;
    }

    private static void c(Context context) {
        LinkedList linkedList;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (f) {
                try {
                    synchronized (b) {
                        try {
                            LinkedList<Runnable> linkedList2 = c;
                            linkedList = (LinkedList) linkedList2.clone();
                            linkedList2.clear();
                            Handler handlerB = b(context);
                            if (handlerB != null) {
                                handlerB.removeMessages(1);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (linkedList.size() > 0) {
                        Iterator it = linkedList.iterator();
                        while (it.hasNext()) {
                            ((Runnable) it.next()).run();
                        }
                        if (JConstants.DEBUG_MODE) {
                            Logger.d("Sp", "sp processing " + linkedList.size() + " items took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            Logger.w("Sp", "sp commit task error, " + th3.getMessage());
        }
    }

    public static /* synthetic */ void a(Context context) {
        c(context);
    }

    public static /* synthetic */ Context a() {
        return e;
    }
}
