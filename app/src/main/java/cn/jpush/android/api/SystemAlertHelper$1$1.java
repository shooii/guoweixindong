package cn.jpush.android.api;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SystemAlertHelper$1$1 implements View$OnClickListener {
    final /* synthetic */ SystemAlertHelper$1 a;

    public SystemAlertHelper$1$1(SystemAlertHelper$1 systemAlertHelper$1) {
        this.a = systemAlertHelper$1;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        SystemAlertHelper.close();
    }
}
