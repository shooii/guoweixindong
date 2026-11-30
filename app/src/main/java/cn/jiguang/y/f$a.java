package cn.jiguang.y;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.n;
import cn.jiguang.av.x;
import cn.jiguang.h.c$a;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$a extends cn.jiguang.au.b {
    private final Context a;

    private f$a(Context context) {
        this.a = context;
        this.h = "SisTask";
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            String strA = f.a(this.a);
            LinkedHashSet linkedHashSetB = f.b(this.a);
            linkedHashSetB.addAll(f.a());
            LinkedHashSet<String> linkedHashSetA = x.a(this.a, (LinkedHashSet<String>) linkedHashSetB);
            cn.jiguang.w.f.c("ReportSis", "sis urls=" + linkedHashSetA.toString() + " post json=" + strA);
            if (!n.a()) {
                cn.jiguang.w.f.i("ReportSis", "give up sis, because network is not connected");
                return;
            }
            for (String str : linkedHashSetA) {
                if (!TextUtils.isEmpty(str)) {
                    if (!str.startsWith(c$a.d)) {
                        cn.jiguang.w.f.i("ReportSis", "won't use http at device since 28");
                    } else if (f.a(this.a, str, strA)) {
                        return;
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public /* synthetic */ f$a(Context context, f$1 f_1) {
        this(context);
    }
}
