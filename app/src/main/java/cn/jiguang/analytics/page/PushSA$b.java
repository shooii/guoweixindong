package cn.jiguang.analytics.page;

import android.content.Context;
import cn.jiguang.au.b;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PushSA$b extends b {
    boolean a;
    Context b;
    PushSA c;

    public PushSA$b(boolean z, Context context, PushSA pushSA) {
        this.a = z;
        this.b = context;
        this.c = pushSA;
        this.h = "PushSA";
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            boolean z = this.a;
            PushSA pushSA = this.c;
            if (z) {
                PushSA.access$000(pushSA, this.b);
            } else {
                PushSA.access$100(pushSA, this.b);
            }
        } catch (Throwable unused) {
        }
    }
}
