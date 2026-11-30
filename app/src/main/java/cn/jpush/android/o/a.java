package cn.jpush.android.o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import cn.jpush.android.ad.i;
import cn.jpush.android.api.JPushInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.r.d;
import cn.jpush.android.s.c;
import cn.jpush.android.u.b;
import cn.jpush.android.u.b$a;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a implements b$a {
    private static volatile a a;
    private b b;
    private c d;
    private String e;
    private d c = new d();
    private List<String> f = new ArrayList();

    private void d(Context context) {
        if (this.c == null || this.b == null) {
            Logger.d("InAppManager", "notify inapp destroy wm is null");
            return;
        }
        try {
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                this.c.b(context, this.b);
                this.b.a((b$a) null);
                this.b = null;
            } else {
                cn.jpush.android.q.a.a().b(context, this.b.j(), 1003);
            }
            Logger.d("InAppManager", "notify inapp release completed");
        } catch (Throwable th) {
            Logger.w("InAppManager", "notify inapp release failed, " + th.getMessage());
        }
    }

    public static /* synthetic */ boolean h(Context context, cn.jpush.android.d.d dVar) {
        return o(context, dVar);
    }

    private void i(Context context, cn.jpush.android.d.d dVar) {
        Logger.d("InAppManager", "start h5 load timeout timer listener");
        d();
        c cVar = new c();
        this.d = cVar;
        cVar.a(new a$1(this, context, dVar), 10000L, 1000L);
    }

    private void j(Context context, cn.jpush.android.d.d dVar) {
        try {
            Logger.d("InAppManager", "handleCancelMessage  msgId=" + dVar.d);
            int i = dVar.bt;
            String str = dVar.d;
            if (40 == i) {
                cn.jpush.android.helper.d.a(str, 1602L, context);
            } else {
                cn.jpush.android.helper.d.a(context, str, 2000L, 4);
            }
        } catch (Throwable th) {
            Logger.d("InAppManager", "handleCancelMessage  throwable=" + th);
        }
    }

    private void k(Context context, cn.jpush.android.d.d dVar) {
        try {
            Logger.d("InAppManager", "handleShowSuccess  msgId=" + dVar.d);
            cn.jpush.android.x.b.a(context, JPushInterface.ACTION_IN_APP_MSG_SHOW, dVar, (Intent) null);
            n(context, dVar);
            if (40 != dVar.bt) {
                this.b.d();
                if (30 == dVar.bt) {
                    cn.jpush.android.q.a.a().a(context, dVar, AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
                }
            }
            l(context, dVar);
            this.f.add(dVar.d);
            a(context, true);
            cn.jpush.android.r.b.a(context, dVar.bb);
        } catch (Throwable th) {
            Logger.d("InAppManager", "handleCancelMessage  throwable=" + th);
        }
    }

    private void l(Context context, cn.jpush.android.d.d dVar) {
        int i = dVar.bt;
        String str = dVar.d;
        if (40 == i) {
            cn.jpush.android.helper.d.a(str, 1600L, context);
        } else {
            cn.jpush.android.helper.d.a(context, str, 3000L, 4);
        }
    }

    private void m(Context context, cn.jpush.android.d.d dVar) {
        int i = dVar.bt;
        String str = dVar.d;
        if (40 == i) {
            cn.jpush.android.helper.d.a(str, 1604L, context);
        } else {
            cn.jpush.android.helper.d.a(context, str, 3012L, 4);
        }
    }

    private void n(Context context, cn.jpush.android.d.d dVar) {
        try {
            if (context == null || dVar == null) {
                Logger.w("InAppManager", "checkIsNeedSeedToNotification  context: " + context);
            } else if (dVar.az == 104) {
                Logger.d("InAppManager", "start process notify message, msgType: " + dVar.az + ", processName: " + cn.jpush.android.ad.b.d(context));
                Bundle bundle = new Bundle();
                bundle.putString("content", dVar.c());
                cn.jpush.android.q.a.a().a(context, bundle, "handle_notify_inapp_message");
            }
        } catch (Throwable th) {
            Logger.d("InAppManager", "checkIsNeedSeedToNotification  throwable=" + th);
        }
    }

    private static boolean o(Context context, cn.jpush.android.d.d dVar) {
        if (context == null || dVar == null) {
            Logger.w("InAppManager", "notify inapp handle param is null");
            return false;
        }
        if ((40 == dVar.bt ? cn.jpush.android.r.c.a(context, dVar) : cn.jpush.android.r.c.b(context, dVar)) != null) {
            return true;
        }
        Logger.ww("InAppManager", "notify inapp tpl dl failed");
        return false;
    }

    public void a(Context context, cn.jpush.android.d.d dVar) {
        StringBuilder sb;
        Logger.dd("InAppManager", "notify inapp inflate start");
        if (context == null || dVar == null) {
            sb = new StringBuilder("notify inapp inflate failed, param is null, context: ");
            sb.append(context);
        } else {
            try {
                cn.jpush.android.r.b.a(context, dVar, dVar.bt);
                if (c()) {
                    Logger.d("InAppManager", "notify inapp is showing now, return ");
                    return;
                }
                cn.jpush.android.t.a aVarA = cn.jpush.android.r.b.a(context, dVar.bt);
                if (aVarA == null) {
                    f(context, dVar);
                    Logger.w("InAppManager", "notify inapp inflate failed, layout config is null");
                    return;
                }
                b bVarA = b.a(context, aVarA, dVar, dVar.bt);
                this.b = bVarA;
                if (!bVarA.f()) {
                    f(context, dVar);
                    Logger.ww("InAppManager", "notify inapp inflate failed");
                    return;
                }
                this.b.a(this);
                if (40 != dVar.bt) {
                    Logger.dd("InAppManager", "inapp start to show native");
                    cn.jpush.android.q.a.a().b(context, dVar, 1002);
                } else {
                    Logger.dd("InAppManager", "inapp start to show js web");
                    i(context, dVar);
                }
                Logger.dd("InAppManager", "notify inapp inflate succeed");
                return;
            } catch (Throwable th) {
                f(context, dVar);
                sb = new StringBuilder("inflateNotifyInApp failed, ");
                sb.append(th.getMessage());
            }
        }
        Logger.w("InAppManager", sb.toString());
    }

    public void b(Context context, cn.jpush.android.d.d dVar) {
        try {
            if (context == null || dVar == null) {
                Logger.w("InAppManager", "notify inapp not display, param is null, context: " + context);
                f(context, dVar);
                return;
            }
            if (!cn.jpush.android.ad.b.j(context)) {
                Logger.ww("InAppManager", "notify inapp not display in background");
                return;
            }
            if (cn.jpush.android.x.d.a(context, dVar.d, "", dVar.a)) {
                Logger.dd("InAppManager", "notify inapp is canceled already, not to show");
                j(context, dVar);
                return;
            }
            Activity activityA = cn.jpush.android.s.a.a(context);
            try {
                if (!TextUtils.isEmpty(dVar.bS) && !TextUtils.equals(dVar.bS, this.e)) {
                    Logger.dd("InAppManager", "notify inapp not target activity,not to show");
                    return;
                }
            } catch (Throwable unused) {
            }
            if (activityA == null || !this.c.a(activityA, this.b)) {
                Logger.ww("InAppManager", "notify inapp message display failed");
                f(context, dVar);
            } else {
                Logger.dd("InAppManager", "notify inapp message display success");
                k(context, dVar);
            }
        } catch (Throwable th) {
            f(context, dVar);
            Logger.ww("InAppManager", "notify inapp show failed" + th.getMessage());
        }
    }

    public void c(Context context, cn.jpush.android.d.d dVar) {
        b bVar;
        cn.jpush.android.d.d dVarJ;
        if (context == null || dVar == null) {
            return;
        }
        String str = dVar.d;
        if (!c() || (bVar = this.b) == null || (dVarJ = bVar.j()) == null) {
            return;
        }
        Logger.d("InAppManager", "notify inapp cancel, cancel_messageId: " + str + ", msgId: " + dVarJ.d);
        if (TextUtils.equals(str, dVarJ.d)) {
            cn.jpush.android.q.a.a().b(context, dVarJ, 1003);
            cn.jpush.android.helper.d.a(str, 1602L, context);
            b(context);
            cn.jpush.android.p.a.a(context, System.currentTimeMillis());
        }
    }

    public void e(Context context, cn.jpush.android.d.d dVar) {
        try {
            Logger.d("InAppManager", "handleMessageFailed  msgId=" + dVar.d);
            n(context, dVar);
            m(context, dVar);
            b(context);
        } catch (Throwable th) {
            Logger.d("InAppManager", "handleMessageFailed  throwable=" + th);
        }
    }

    public void f(Context context, cn.jpush.android.d.d dVar) {
        try {
            Logger.d("InAppManager", "handleShowFailed  msgId=" + dVar.d);
            a(context, false);
            n(context, dVar);
            c(context);
            m(context, dVar);
            b(context);
        } catch (Throwable th) {
            Logger.d("InAppManager", "handleShowFailed  throwable=" + th);
        }
    }

    public void g(Context context, cn.jpush.android.d.d dVar) {
        try {
            b bVar = this.b;
            if (bVar != null) {
                bVar.g();
                cn.jpush.android.q.a.a().a(context, dVar, AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
            }
        } catch (Throwable th) {
            Logger.d("InAppManager", "handleCancelMessage  throwable=" + th);
        }
    }

    private void c(Context context) {
        try {
            d();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                d(context);
            } else {
                cn.jpush.android.q.a.a().b(context, this.b.j(), 1003);
            }
        } catch (Throwable th) {
            Logger.w("InAppManager", "notify inapp dismiss failed, " + th.getMessage());
        }
    }

    public boolean c() {
        d dVar = this.c;
        return dVar != null && dVar.b(this.b);
    }

    private void d() {
        if (this.d != null) {
            Logger.d("InAppManager", "cancel js load timer");
            this.d.a();
        }
    }

    public void d(Context context, cn.jpush.android.d.d dVar) {
        Logger.dd("InAppManager", "notify inapp click");
        if (dVar != null) {
            i.a().a(context, dVar);
        }
        cn.jpush.android.p.a.a(context, System.currentTimeMillis());
        c(context);
        b(context);
    }

    private void b(Context context) {
        try {
            if (context == null) {
                Logger.w("InAppManager", "dealNextCacheMessage param is null, context: " + context);
            } else {
                if (!cn.jpush.android.ad.b.j(context) || c()) {
                    return;
                }
                cn.jpush.android.q.a.a().a(context, (Bundle) null, "handle_cache_message");
            }
        } catch (Throwable th) {
            Logger.d("InAppManager", "handleNextCacheMessage  throwable=" + th);
        }
    }

    public void b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.w("InAppManager", "[cancelNotifyInApp] unexpected param is null, cancelIds: " + str);
            return;
        }
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        for (int i = 0; i < length; i++) {
            String str2 = strArrSplit[i];
            if (!TextUtils.isEmpty(str2)) {
                cn.jpush.android.d.d dVarA = cn.jpush.android.p.b.a().a(str2);
                if (cn.jpush.android.p.b.a().c(str2)) {
                    if (strArrSplit.length == 2) {
                        str2 = strArrSplit[1];
                    }
                    if (dVarA == null || 40 == dVarA.bt) {
                        cn.jpush.android.helper.d.a(str2, 1602L, context);
                    } else {
                        cn.jpush.android.helper.d.a(context, str2, 4005L, 4);
                    }
                } else {
                    cn.jpush.android.d.d dVar = new cn.jpush.android.d.d();
                    dVar.d = str2;
                    cn.jpush.android.x.b.a(context, "cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_CANCEL", dVar, (Intent) null);
                }
            }
        }
    }

    public void a(Context context) {
        if (context != null) {
            d(context);
        }
        cn.jpush.android.q.a.a().a(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
    }

    public boolean b() {
        StringBuilder sb = new StringBuilder("hadDeleteMessage size=");
        sb.append(this.f.size() > 0);
        Logger.d("InAppManager", sb.toString());
        return this.f.size() > 0;
    }

    @Override // cn.jpush.android.u.b$a
    public void a(Context context, View view) {
    }

    @Override // cn.jpush.android.u.b$a
    public void a(Context context, View view, Object obj) {
        Logger.dd("InAppManager", "notify inapp dismiss");
        cn.jpush.android.q.a.a().a(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
        cn.jpush.android.p.a.a(context, System.currentTimeMillis());
        c(context);
        b(context);
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                try {
                    if (a == null) {
                        a = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public void a(Context context, cn.jpush.android.d.d dVar, boolean z) {
        d();
        if (context != null && dVar != null && z) {
            Logger.dd("InAppManager", "notify inapp tpl load success will display");
            cn.jpush.android.q.a.a().b(context, dVar, 1002);
            return;
        }
        f(context, dVar);
        Logger.w("InAppManager", "notify inapp  load failed");
        Logger.d("InAppManager", "onLoadFail state, context: " + context + ", isSuccess: " + z + ", entity: " + dVar);
    }

    public void a(Context context, String str) {
        d dVar;
        if (context == null || (dVar = this.c) == null || this.b == null || !dVar.a(str) || !this.c.a(this.b)) {
            return;
        }
        Logger.d("InAppManager", "[onActivityDestroy] dismiss showing notify inapp, activityName: " + str);
        c(context);
    }

    public void a(Context context, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("result", z);
        cn.jpush.android.q.a.a().a(context, bundle, "sync_view_show_success");
    }

    public void a(Context context, boolean z, String str) {
        Logger.d("InAppManager", "onForegroundStateChange isForeground=" + z + " currentActivity=" + str);
        this.f.clear();
        this.e = str;
        cn.jpush.android.p.a.a(context, -1L);
        a(context);
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("targert", str);
        }
        cn.jpush.android.q.a.a().a(context, bundle, "sync_target");
        if (z) {
            Logger.d("InAppManager", "change to foreground, deal cache notify inapp");
            cn.jpush.android.q.a.a().a(context, (Bundle) null, "handle_cache_message");
        }
    }
}
