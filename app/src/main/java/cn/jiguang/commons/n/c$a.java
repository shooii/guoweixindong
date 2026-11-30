package cn.jiguang.commons.n;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a extends Handler {
    public c$a(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 11) {
            cn.jiguang.commons.w.a.a("MeizuIdManager", "message type valid");
            return;
        }
        try {
            c.a(c.a().a(message.getData().getString("type")));
            synchronized (c.c()) {
                c.c().notify();
            }
        } catch (Throwable th) {
            try {
                c.a("");
                cn.jiguang.commons.w.a.a("MeizuIdManager", "getID exception, " + th.getMessage());
            } finally {
                synchronized (c.c()) {
                    c.c().notify();
                }
            }
        }
    }
}
