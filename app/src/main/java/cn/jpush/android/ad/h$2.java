package cn.jpush.android.ad;

import cn.jiguang.api.JCoreManager;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$2 implements Thread$UncaughtExceptionHandler {
    final /* synthetic */ h a;

    public h$2(h hVar) {
        this.a = hVar;
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        JCoreManager.onEvent(null, JPushConstants.SDK_TYPE, 93, null, null, thread, th);
        StringBuilder sb = new StringBuilder("name: ");
        sb.append(this.a.e);
        sb.append(", thread id: ");
        sb.append(thread != null ? thread.getName() : "");
        sb.append("-");
        sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
        sb.append("\n e:");
        sb.append(th);
        Logger.e("JPushRunnable", sb.toString());
    }
}
