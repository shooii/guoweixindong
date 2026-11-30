package cn.jpush.android.local;

import android.content.Context;
import cn.jpush.android.ad.h;
import cn.jpush.android.api.CallBackParams;
import java.util.Set;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionHelper$b extends h {
    final /* synthetic */ ActionHelper a;
    private Context b;
    private String c;
    private int d;
    private Set<String> f;
    private CallBackParams g;

    public ActionHelper$b(ActionHelper actionHelper, Context context, String str, Set<String> set, int i, CallBackParams callBackParams) {
        this.a = actionHelper;
        this.g = callBackParams;
        this.c = str;
        this.d = i;
        this.b = context;
        this.f = set;
        this.e = "ActionHelper#TagAliasAction";
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        try {
            ActionHelper.access$000(this.a, this.b);
            ActionHelper.access$100(this.a).setAliasAndTags(this.b, this.c, this.f, this.g);
        } catch (Throwable unused) {
        }
    }
}
