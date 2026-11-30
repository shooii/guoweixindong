package cn.jiguang.commons.t;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a implements ServiceConnection {
    final /* synthetic */ c a;

    public c$a(c cVar) {
        this.a = cVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            this.a.d.put(iBinder);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("MsaOpenIDHelper", "linkedBlockingQueue error: " + th.getMessage());
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }
}
