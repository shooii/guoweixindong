package cn.jpush.android.ui;

import android.app.Activity;
import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$2 implements View$OnClickListener {
    final /* synthetic */ c a;

    public c$2(c cVar) {
        this.a = cVar;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        if (view != null) {
            try {
                if (view.getContext() == null || !(view.getContext() instanceof Activity)) {
                    return;
                }
                ((Activity) view.getContext()).onBackPressed();
            } catch (Throwable unused) {
            }
        }
    }
}
