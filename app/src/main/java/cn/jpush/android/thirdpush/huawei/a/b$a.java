package cn.jpush.android.thirdpush.huawei.a;

import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a implements Thread$UncaughtExceptionHandler {
    final /* synthetic */ b a;

    public b$a(b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        JThirdPlatFormInterface.onEvent(thread, th);
        StringBuilder sb = new StringBuilder("name: ");
        sb.append(this.a.a);
        sb.append(", thread id:");
        sb.append(thread != null ? thread.getName() : "");
        sb.append("-");
        sb.append(thread != null ? Long.valueOf(thread.getId()) : "");
        sb.append("\n e:");
        sb.append(th);
        Logger.e("JHWRunnable", sb.toString());
    }
}
