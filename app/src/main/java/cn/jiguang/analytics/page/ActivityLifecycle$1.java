package cn.jiguang.analytics.page;

import android.content.Context;
import cn.jiguang.au.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActivityLifecycle$1 extends b {
    final /* synthetic */ Context a;
    final /* synthetic */ ActivityLifecycle b;

    public ActivityLifecycle$1(ActivityLifecycle activityLifecycle, Context context) {
        this.b = activityLifecycle;
        this.a = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            cn.jiguang.z.b.a(this.a, new JSONObject(), "wake_violation");
        } catch (Throwable unused) {
        }
    }
}
