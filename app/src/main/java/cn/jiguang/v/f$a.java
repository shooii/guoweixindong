package cn.jiguang.v;

import android.os.Bundle;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$a {
    private static volatile f$a a;
    private final ConcurrentLinkedQueue<String> b = new ConcurrentLinkedQueue<>();

    private f$a() {
    }

    public boolean a(Bundle bundle) {
        if (bundle == null) {
            return false;
        }
        long jA = f.a(bundle);
        long jB = f.b(bundle);
        cn.jiguang.w.f.c("MessageProcessor", "isMessageProcessed Message " + jA + " from run " + jB);
        if (jA == -1 || jB == -1) {
            return false;
        }
        String str = jB + "_" + jA;
        if (this.b.contains(str)) {
            cn.jiguang.w.f.c("MessageProcessor", "Message " + jA + " from run " + jB + " has been processed before");
            return true;
        }
        synchronized (this) {
            try {
                if (this.b.size() >= 1000) {
                    this.b.poll();
                }
                this.b.offer(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return false;
    }

    public static f$a a() {
        if (a == null) {
            synchronized (f$a.class) {
                try {
                    if (a == null) {
                        a = new f$a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }
}
