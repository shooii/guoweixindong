package cn.jiguang.ah;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.jiguang.ad.g;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$b extends Handler {
    final /* synthetic */ b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$b(b bVar, Looper looper) {
        super(looper);
        this.a = bVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            a aVar = (a) b.a(this.a).get(Integer.valueOf(message.what));
            if (aVar == null) {
                f.i("TaskHandlerManager_xxx", "miss task:" + message.what);
                return;
            }
            aVar.a(message);
            int i = aVar.c;
            if (i == 1) {
                sendEmptyMessageDelayed(message.what, g.a().f() * 1000);
            } else {
                if (i == 3) {
                    return;
                }
                b.a(this.a).remove(Integer.valueOf(message.what));
            }
        } catch (Throwable th) {
            f.i("TaskHandlerManager_xxx", "handleMessage,e:" + th);
        }
    }
}
