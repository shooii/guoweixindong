package cn.jiguang.analytics.page;

import android.content.Context;
import cn.jiguang.au.b;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PushSA$1 extends b {
    final /* synthetic */ Context a;
    final /* synthetic */ PushSA b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PushSA$1(PushSA pushSA, String str, Context context) {
        super(str);
        this.b = pushSA;
        this.a = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            PushSA.access$000(this.b, this.a);
        } catch (Throwable unused) {
        }
    }
}
