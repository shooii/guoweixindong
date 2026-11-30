package cn.jpush.android.ad;

import android.content.Context;
import android.os.Message;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f {
    public static void a(Context context, int i, long j, Runnable runnable) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.obj = runnable;
        f$a.a(context).sendMessageDelayed(messageObtain, j);
    }

    public static void a(Context context, int i) {
        f$a.a(context).removeMessages(i);
    }
}
