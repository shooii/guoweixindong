package cn.jpush.android.local;

import android.content.Context;
import cn.jpush.android.ad.h;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionHelper$a extends h {
    final /* synthetic */ ActionHelper a;
    private Context b;
    private String c;
    private Object d;

    public ActionHelper$a(ActionHelper actionHelper, Context context, String str, Object obj) {
        this.a = actionHelper;
        this.b = context;
        this.c = str;
        this.d = obj;
        this.e = "ActionHelper#Action";
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        try {
            ActionHelper.access$000(this.a, this.b);
            ActionHelper.access$100(this.a).handleAction(this.b, this.c, this.d);
        } catch (Throwable unused) {
        }
    }
}
