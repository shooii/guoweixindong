package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class zo5 {
    public String a;
    public File b;
    public Handler e;
    public String f;
    public boolean g;
    public boolean c = false;
    public Map d = new ConcurrentHashMap();
    public Runnable h = new zo5$b(this);

    public zo5(Context context, String str, Handler handler) {
        this.f = null;
        if (context == null) {
            return;
        }
        this.e = handler;
        this.a = TextUtils.isEmpty(str) ? "unknow" : str;
        this.f = gq5.e0(context);
        try {
            this.b = new File(context.getFilesDir().getPath(), this.a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        p();
    }

    public static int a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    public static /* synthetic */ Map b(zo5 zo5Var) {
        return zo5Var.d;
    }

    public static /* synthetic */ boolean k(zo5 zo5Var) {
        return zo5Var.c;
    }

    public static /* synthetic */ boolean n(zo5 zo5Var) {
        return zo5Var.g;
    }

    public static /* synthetic */ void q(zo5 zo5Var) {
        zo5Var.s();
    }

    public static /* synthetic */ boolean t(zo5 zo5Var) {
        zo5Var.g = false;
        return false;
    }

    public static /* synthetic */ Handler u(zo5 zo5Var) {
        return zo5Var.e;
    }

    public static /* synthetic */ Runnable v(zo5 zo5Var) {
        return zo5Var.h;
    }

    public final void c() {
        Handler handler;
        if (!this.c && (handler = this.e) != null) {
            handler.removeCallbacks(this.h);
            this.e.postDelayed(this.h, 60000L);
        }
        this.c = true;
    }

    public final void d(Object obj) {
        j(obj, gq5.B());
    }

    public abstract void e(Object obj, long j);

    public final void f(List list) {
        long jB = gq5.B();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j(it.next(), jB);
        }
        if (this.d.size() >= list.size()) {
            this.g = true;
        }
        if (this.d.size() > 16384 || m() <= 0) {
            this.d.clear();
            for (Object obj : list) {
                this.d.put(i(obj), new zo5$c(l(obj), o(obj), jB));
            }
        }
    }

    public final void g(boolean z) {
        Handler handler = this.e;
        if (handler != null) {
            handler.removeCallbacks(this.h);
        }
        if (!z) {
            this.h.run();
        }
        this.c = false;
    }

    public abstract long h();

    public abstract String i(Object obj);

    public final void j(Object obj, long j) {
        if (obj == null || o(obj) < 0) {
            return;
        }
        String strI = i(obj);
        zo5$c zo5_c = (zo5$c) this.d.get(strI);
        if (zo5_c == null) {
            e(obj, j);
            this.d.put(strI, new zo5$c(l(obj), o(obj), j));
            this.g = true;
            return;
        }
        zo5_c.c = j;
        if (zo5_c.a == l(obj)) {
            e(obj, zo5_c.b);
            return;
        }
        e(obj, j);
        zo5_c.a = l(obj);
        zo5_c.b = o(obj);
        this.g = true;
    }

    public abstract int l(Object obj);

    public abstract long m();

    public abstract long o(Object obj);

    public final void p() {
        try {
            Iterator it = gq5.l(this.b).iterator();
            while (it.hasNext()) {
                try {
                    String[] strArrSplit = new String(lp5.h(xq5.g((String) it.next()), this.f), "UTF-8").split(",");
                    this.d.put(strArrSplit[0], new zo5$c(Integer.parseInt(strArrSplit[1]), Long.parseLong(strArrSplit[2]), strArrSplit.length >= 4 ? Long.parseLong(strArrSplit[3]) : gq5.B()));
                } catch (Throwable th) {
                    if (this.b.exists()) {
                        this.b.delete();
                    }
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final long r(Object obj) {
        return (gq5.B() - o(obj)) / 1000;
    }

    public final void s() {
        if (m() > 0) {
            this.d.size();
            if (h() > 0) {
                long jB = gq5.B();
                Iterator it = this.d.entrySet().iterator();
                while (it.hasNext()) {
                    if (jB - ((zo5$c) this.d.get(((Map$Entry) it.next()).getKey())).c > h()) {
                        it.remove();
                    }
                }
            }
            if (this.d.size() > m()) {
                ArrayList arrayList = new ArrayList(this.d.keySet());
                Collections.sort(arrayList, new zo5$a(this));
                for (int iM = (int) m(); iM < arrayList.size(); iM++) {
                    this.d.remove(arrayList.get(iM));
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map$Entry map$Entry : this.d.entrySet()) {
            try {
                sb.append(xq5.f(lp5.e((((String) map$Entry.getKey()) + "," + ((zo5$c) map$Entry.getValue()).a + "," + ((zo5$c) map$Entry.getValue()).b + "," + ((zo5$c) map$Entry.getValue()).c).getBytes("UTF-8"), this.f)) + "\n");
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        gq5.m(this.b, string);
    }
}
