package cn.jiguang.o;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.jiguang.p.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends Handler {
    private final Context a;

    public a(Context context, Looper looper) {
        super(looper);
        this.a = context;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            f.a().a(this.a, message.what, message.obj);
        } catch (Throwable unused) {
        }
    }
}
