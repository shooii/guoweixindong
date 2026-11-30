package cn.jpush.android.g;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import defpackage.a52;
import defpackage.b52;
import defpackage.bn0;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d extends a {
    private b52 b = null;

    @Override // cn.jpush.android.g.a
    public final boolean a() {
        if (a.a.get()) {
            cn.jpush.android.i.b.b("ServiceConnection", "already connecting.");
            return false;
        }
        a.a.set(true);
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(cn.jpush.android.f.c.e, "cn.jpush.android.service.PushManagerService"));
            e eVar = new e(this, (byte) 0);
            boolean zBindService = cn.jpush.android.f.c.a.bindService(intent, eVar, 1);
            cn.jpush.android.i.b.b("ServiceConnection", "connect--" + zBindService);
            if (zBindService) {
                this.b = a52.a(eVar.a.take());
                return zBindService;
            }
            a.a.set(false);
            return zBindService;
        } catch (Throwable th) {
            cn.jpush.android.i.b.g("ServiceConnection", "init fail:" + th);
            a.a.set(false);
            return false;
        }
    }

    @Override // cn.jpush.android.g.a
    public final boolean b() {
        b52 b52Var = this.b;
        if (b52Var == null) {
            return false;
        }
        return b52Var.asBinder().isBinderAlive();
    }

    @Override // cn.jpush.android.g.a
    public final void a(String str, String str2) {
        String str3;
        if (this.b != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("JPUSH_CONTENT", str2);
                this.b.j(new bn0(str, bundle), new b());
                return;
            } catch (Throwable th) {
                str3 = "send data fail:" + th;
            }
        } else {
            str3 = "send data fail, please init first.";
        }
        cn.jpush.android.i.b.g("ServiceConnection", str3);
    }

    public static /* synthetic */ b52 a(d dVar, b52 b52Var) {
        dVar.b = null;
        return null;
    }
}
