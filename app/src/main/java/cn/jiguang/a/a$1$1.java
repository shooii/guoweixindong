package cn.jiguang.a;

import android.os.IBinder;
import cn.jiguang.android.IDataShare$Stub;
import cn.jiguang.au.b;
import cn.jiguang.av.c;
import cn.jiguang.v.d;
import cn.jiguang.w.f;
import cn.jpush.android.service.DataShare;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1$1 extends b {
    final /* synthetic */ IBinder a;
    final /* synthetic */ a$1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a$1$1(a$1 a_1, String str, IBinder iBinder) {
        super(str);
        this.b = a_1;
        this.a = iBinder;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            f.f("JCoreGobal", "Remote Service bind success.");
            DataShare.init(IDataShare$Stub.asInterface(this.a), d.a(c.a(null)));
            a.c();
        } catch (Throwable th) {
            f.l("JCoreGobal", "onServiceConnected run e:" + th);
        }
    }
}
