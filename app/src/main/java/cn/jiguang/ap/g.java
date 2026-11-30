package cn.jiguang.ap;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g extends b {
    public g(Context context) {
        super(context, "NET_TCP_REGISTER");
    }

    public void a(int i) {
        f();
        if (i != 0) {
            c(1);
            d(i);
        }
    }

    public void a(String str, int i, String str2) {
        c(str);
        b(i);
        b(str2);
        e();
    }
}
