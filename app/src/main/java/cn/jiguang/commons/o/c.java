package cn.jiguang.commons.o;

import android.content.Context;
import android.net.Uri;
import cn.jiguang.commons.L.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private Context a;
    private Uri c;

    public c(Context context) {
        this.a = context;
        String strD = ad.d("k97muQEI3n3mlJTZdD9q3lC6tvCVkeY7wPOrf0wd0l4zQtrGyn5uq0enBKOySISr");
        cn.jiguang.commons.w.a.a("NubiaOpenIDHelper", "url: " + strD);
        this.c = Uri.parse(strD);
    }

    public String a() {
        try {
            return a.a(this.a, this.c);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("NubiaOpenIDHelper", "get Ids-oa error: " + e.getMessage());
            return "";
        }
    }
}
