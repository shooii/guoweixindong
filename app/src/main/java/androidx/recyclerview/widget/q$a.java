package androidx.recyclerview.widget;

import defpackage.rv3;
import defpackage.tv3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q$a {
    public static rv3 d = new tv3(20);
    public int a;
    public RecyclerView$m$b b;
    public RecyclerView$m$b c;

    public static void a() {
        while (d.acquire() != null) {
        }
    }

    public static q$a b() {
        q$a q_a = (q$a) d.acquire();
        return q_a == null ? new q$a() : q_a;
    }

    public static void c(q$a q_a) {
        q_a.a = 0;
        q_a.b = null;
        q_a.c = null;
        d.a(q_a);
    }
}
