package cn.jiguang.e;

import android.os.Handler;
import android.os.Looper;
import cn.jiguang.w.f;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a {
    private static volatile Handler a;
    private static final Object b = new Object();
    private static final LinkedList<Runnable> c = new LinkedList<>();
    private static boolean d = true;
    private static final Object e = new Object();

    public static void a(Runnable runnable, boolean z) {
        try {
            Handler handlerB = b();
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
            f.i("Sp", "sp task add queue failed, " + th2.getMessage());
        }
    }

    private static Handler b() {
        if (a == null) {
            synchronized (b) {
                try {
                    if (a == null) {
                        a = new b$a$a(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private static void c() {
        LinkedList linkedList;
        try {
            System.currentTimeMillis();
            synchronized (e) {
                try {
                    synchronized (b) {
                        try {
                            LinkedList<Runnable> linkedList2 = c;
                            linkedList = (LinkedList) linkedList2.clone();
                            linkedList2.clear();
                            Handler handlerB = b();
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
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            f.i("Sp", "sp commit task error, " + th3.getMessage());
        }
    }

    public static /* synthetic */ void a() {
        c();
    }
}
