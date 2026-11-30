package cn.jiguang.commons.n;

import android.content.Context;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private String a = "";
    private Context c;

    public d(Context context) {
        this.c = context;
    }

    public String a() {
        String strE = c.c(this.c).e();
        return strE == null ? "" : strE;
    }
}
