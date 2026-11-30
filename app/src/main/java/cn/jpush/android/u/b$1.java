package cn.jpush.android.u;

import android.view.View;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.r.a$a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$1 implements a$a {
    final /* synthetic */ View a;
    final /* synthetic */ b b;

    public b$1(b bVar, View view) {
        this.b = bVar;
        this.a = view;
    }

    @Override // cn.jpush.android.r.a$a
    public void a() {
        Logger.d("BaseInAppWrapper", "notify inapp show animation end");
        b bVar = this.b;
        b$a b_a = bVar.a;
        if (b_a != null) {
            b_a.a(bVar.d, this.a);
        }
    }
}
