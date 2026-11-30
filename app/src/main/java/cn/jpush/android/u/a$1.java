package cn.jpush.android.u;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements View$OnClickListener {
    final /* synthetic */ int a;
    final /* synthetic */ String b;
    final /* synthetic */ a c;

    public a$1(a aVar, int i, String str) {
        this.c = aVar;
        this.a = i;
        this.b = str;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        this.c.a(this.a, this.b, 1);
    }
}
