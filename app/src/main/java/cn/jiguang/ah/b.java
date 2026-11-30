package cn.jiguang.ah;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import cn.jiguang.w.f;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private boolean a;
    private ConcurrentHashMap<Integer, a> b;
    private Handler c;
    private HandlerThread d;

    private b() {
        this.a = false;
        this.b = new ConcurrentHashMap<>();
    }

    public synchronized void a(Context context) {
        if (this.a) {
            return;
        }
        if (context == null) {
            f.c("TaskHandlerManager_xxx", "init context is null");
            return;
        }
        f.c("TaskHandlerManager_xxx", "init task manager...");
        try {
            HandlerThread handlerThread = this.d;
            if (handlerThread == null || !handlerThread.isAlive()) {
                b$1 b_1 = new b$1(this, "jg_tsk_thread");
                this.d = b_1;
                b_1.start();
            }
            this.c = new b$b(this, this.d.getLooper() == null ? Looper.getMainLooper() : this.d.getLooper());
        } catch (Exception unused) {
            this.c = new b$b(this, Looper.getMainLooper());
        }
        this.a = true;
    }

    public void b(int i, long j, a aVar) {
        if (this.c == null) {
            return;
        }
        aVar.c = 2;
        this.b.put(Integer.valueOf(i), aVar);
        if (this.c.hasMessages(i)) {
            f.c("TaskHandlerManager_xxx", "sendMsg,replace:" + i);
            this.c.removeMessages(i);
        } else {
            f.c("TaskHandlerManager_xxx", "sendMsg,action=" + i);
        }
        this.c.sendEmptyMessageDelayed(i, j);
    }

    public /* synthetic */ b(b$1 b_1) {
        this();
    }

    public void b(int i) {
        if (this.c == null) {
            return;
        }
        this.b.remove(Integer.valueOf(i));
        this.c.removeMessages(i);
    }

    public static /* synthetic */ ConcurrentHashMap a(b bVar) {
        return bVar.b;
    }

    private void a(int i, int i2, long j, a aVar) {
        if (this.c == null) {
            return;
        }
        aVar.b = j;
        aVar.c = i;
        this.b.put(Integer.valueOf(i2), aVar);
        if (this.c.hasMessages(i2)) {
            f.i("TaskHandlerManager_xxx", "register,same action in handler,will replace " + i2);
            this.c.removeMessages(i2);
        }
        this.c.sendEmptyMessageDelayed(i2, j);
    }

    public void a(int i, long j, a aVar) {
        a(1, i, j, aVar);
    }

    public static b a() {
        return b$a.a();
    }

    public boolean a(int i) {
        Handler handler = this.c;
        if (handler == null) {
            return false;
        }
        return handler.hasMessages(i);
    }
}
