package cn.jpush.android.helper;

import android.content.Context;
import cn.jpush.android.ad.h;
import cn.jpush.android.local.ActionHelper$CallBack;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 extends h {
    final /* synthetic */ String a;
    final /* synthetic */ Object b;
    final /* synthetic */ Context c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a$1(String str, String str2, Object obj, Context context) {
        super(str);
        this.a = str2;
        this.b = obj;
        this.c = context;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        try {
            a.a().put(this.a, this.b);
        } catch (Throwable th) {
            Logger.d("AddCallBackHelper", "onData error: " + th.getMessage());
        }
        try {
            for (ActionHelper$CallBack actionHelper$CallBack : a.b().values()) {
                try {
                    Logger.d("AddCallBackHelper", "onData callBack: " + actionHelper$CallBack + ", type: " + this.a + ", object: " + this.b);
                    actionHelper$CallBack.onData(this.c, this.a, this.b);
                } catch (Throwable th2) {
                    Logger.d("AddCallBackHelper", "onData error1: " + th2.getMessage());
                }
            }
        } catch (Throwable th3) {
            Logger.d("AddCallBackHelper", "onData error2: " + th3.getMessage());
        }
    }
}
