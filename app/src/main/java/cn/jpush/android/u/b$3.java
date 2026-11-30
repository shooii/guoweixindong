package cn.jpush.android.u;

import android.view.View;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$3 implements cn.jpush.android.s.b$a {
    final /* synthetic */ b a;

    public b$3(b bVar) {
        this.a = bVar;
    }

    @Override // cn.jpush.android.s.b$a
    public void a(View view, Object obj) {
        b bVar = this.a;
        b$a b_a = bVar.a;
        if (b_a != null) {
            b_a.a(bVar.d, view, bVar.b);
        }
    }

    @Override // cn.jpush.android.s.b$a
    public boolean a(Object obj) {
        return true;
    }
}
