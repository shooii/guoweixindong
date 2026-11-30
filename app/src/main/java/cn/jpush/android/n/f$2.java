package cn.jpush.android.n;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$2 extends Handler {
    final /* synthetic */ f a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f$2(f fVar, Looper looper) {
        super(looper);
        this.a = fVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (message.what) {
            case 1000:
                f fVar = this.a;
                f.a(fVar, f.a(fVar).b);
                break;
            case 1001:
                break;
            case 1002:
                if (f.c(this.a)) {
                    f.a(this.a, 0L);
                }
                f fVar2 = this.a;
                f.b(fVar2, f.a(fVar2).c);
                return;
            default:
                return;
        }
        f.b(this.a);
    }
}
