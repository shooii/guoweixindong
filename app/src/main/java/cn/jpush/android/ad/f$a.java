package cn.jpush.android.ad;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.jpush.android.helper.JCoreHelper;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$a extends Handler {
    private static volatile f$a a;
    private Context b;

    public f$a(Context context, Looper looper) {
        super(looper);
        this.b = context.getApplicationContext();
    }

    public static f$a a(Context context) {
        if (a == null) {
            synchronized (f.class) {
                try {
                    if (a == null) {
                        a = new f$a(context, Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        Object obj = message.obj;
        if (obj instanceof Runnable) {
            JCoreHelper.futureExecutor(this.b, "HandlerDelay", new f$a$1(this, (Runnable) obj));
        }
    }
}
