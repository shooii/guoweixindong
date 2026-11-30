package cn.jiguang.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import cn.jiguang.au.d;
import cn.jiguang.dy.b;
import cn.jiguang.w.f;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JCoreInternalHelper {
    private static final String TAG = "JCoreInternalHelper";
    private static JCoreHelperAction jCoreHelperAction;
    private AtomicReference<JCoreHelperAction> localJCoreHelperAction;
    private long startId;

    private JCoreInternalHelper() {
        this.localJCoreHelperAction = new AtomicReference<>();
        this.startId = 0L;
    }

    public static /* synthetic */ JCoreHelperAction access$200() {
        return jCoreHelperAction;
    }

    private Bundle addStartId(Context context, int i, Bundle bundle) {
        if (i != 2) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putLong("jg_time_start_id", getStartId());
        }
        return bundle;
    }

    public static JCoreInternalHelper getInstance() {
        return JCoreInternalHelper$a.a();
    }

    public Object commonMethod(Context context, String str, Object obj) {
        JCoreHelperAction jCoreHelperAction2 = jCoreHelperAction;
        if (jCoreHelperAction2 != null) {
            return jCoreHelperAction2.onCommonMethod(context, str, obj);
        }
        d.a("ONCE_TASK", new JCoreInternalHelper$3(this, "JCoreInternalHelper#commonMethod", context, str, obj));
        return null;
    }

    public Bundle directHandle(Context context, String str, String str2, Bundle bundle) {
        d.a("DYNAMIC_LOAD_TASK", new JCoreInternalHelper$2(this, "JCoreInternalHelper#directHandle", context, str, str2, bundle));
        return new Bundle();
    }

    public long getStartId() {
        long j = this.startId;
        if (j != 0) {
            return j;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.startId = jElapsedRealtime;
        return jElapsedRealtime;
    }

    public synchronized void initLoad(Context context) {
        if (jCoreHelperAction != null) {
            return;
        }
        if (context == null) {
            return;
        }
        try {
            b.a().a(context, 1);
        } catch (Throwable th) {
            f.c(TAG, "load d y failed :" + th.getMessage());
        }
        if (jCoreHelperAction == null) {
            f.c(TAG, "load action by local");
            jCoreHelperAction = new cn.jiguang.c.b();
        }
    }

    public Object onEvent(Context context, String str, int i, boolean z, String str2, Bundle bundle, Object... objArr) {
        Bundle bundleAddStartId = addStartId(context, i, bundle);
        if (z) {
            d.a("DYNAMIC_LOAD_TASK", new JCoreInternalHelper$1(this, "JCoreInternalHelper#onEvent", context, str, i, str2, bundleAddStartId, objArr), !cn.jiguang.c.b.a.contains(Integer.valueOf(i)));
            return null;
        }
        JCoreHelperAction jCoreHelperAction2 = jCoreHelperAction;
        if (jCoreHelperAction2 != null) {
            return jCoreHelperAction2.onEvent(context, str, i, str2, bundleAddStartId, objArr);
        }
        JCoreHelperAction bVar = this.localJCoreHelperAction.get();
        if (bVar == null) {
            bVar = new cn.jiguang.c.b();
            this.localJCoreHelperAction.set(bVar);
        }
        return bVar.onEvent(context, str, i, str2, bundleAddStartId, objArr);
    }

    public void setStartId(Context context) {
        if (this.startId == 0) {
            this.startId = SystemClock.elapsedRealtime();
        }
    }

    public /* synthetic */ JCoreInternalHelper(JCoreInternalHelper$1 jCoreInternalHelper$1) {
        this();
    }
}
