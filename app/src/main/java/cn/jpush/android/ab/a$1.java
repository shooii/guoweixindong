package cn.jpush.android.ab;

import android.content.Context;
import cn.jpush.android.api.JPushInterface$ErrorCode;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements Runnable {
    final /* synthetic */ Context a;

    public a$1(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Logger.dd(a.a, "resume status timeout");
        a.a(this.a, JPushInterface$ErrorCode.TIMEOUT, 1);
    }
}
