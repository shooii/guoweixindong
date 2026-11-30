package cn.jiguang.commons.r;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private String a = "";
    private Context c;

    public d(Context context) {
        this.c = context;
    }

    public String a() {
        String strF = c.a(this.c).f();
        return strF == null ? "" : strF;
    }

    public void a(String str) {
        this.a = str;
    }
}
