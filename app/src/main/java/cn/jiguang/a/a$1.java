package cn.jiguang.a;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import cn.jiguang.w.f;
import cn.jiguang.z.b;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements ServiceConnection {
    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        f.c("JCoreGobal", "action - onServiceConnected, ComponentName:" + componentName);
        try {
            b.d(new a$1$1(this, "onServiceConnected-" + componentName, iBinder));
        } catch (Throwable th) {
            f.l("JCoreGobal", "onServiceConnected e:" + th);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        f.c("JCoreGobal", "action - onServiceDisconnected, ComponentName:" + componentName);
        a.l = false;
    }
}
