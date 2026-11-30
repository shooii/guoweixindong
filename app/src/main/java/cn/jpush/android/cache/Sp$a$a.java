package cn.jpush.android.cache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.jpush.android.helper.JCoreHelper;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Sp$a$a extends Handler {
    public Sp$a$a(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what == 1) {
            JCoreHelper.futureExecutor(Sp$a.a(), new Sp$a$a$1(this));
        }
    }
}
