package cn.jpush.android.u;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$2 implements View$OnClickListener {
    final /* synthetic */ int a;
    final /* synthetic */ String b;
    final /* synthetic */ int c;
    final /* synthetic */ e d;

    public e$2(e eVar, int i, String str, int i2) {
        this.d = eVar;
        this.a = i;
        this.b = str;
        this.c = i2;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        this.d.a(this.a, this.b, this.c);
    }
}
