package cn.jiguang.e;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.jiguang.au.d;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a$a extends Handler {
    public b$a$a(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            d.a("FUTURE_TASK", (Runnable) new b$a$a$1(this), false);
        }
    }
}
