package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fp5 {
    public File b;
    public Handler d;
    public String e;
    public boolean f;
    public LinkedList a = new LinkedList();
    public boolean c = false;
    public Runnable g = new fp5$a(this);

    public fp5(Context context, Handler handler) {
        this.e = null;
        this.d = handler;
        String path = context.getFilesDir().getPath();
        if (this.e == null) {
            this.e = gq5.e0(context);
        }
        try {
            this.b = new File(path, "hisloc");
        } catch (Throwable th) {
            ko5.a(th);
        }
        b();
        Handler handler2 = this.d;
        if (handler2 != null) {
            handler2.removeCallbacks(this.g);
            this.d.postDelayed(this.g, 60000L);
        }
    }

    public static /* synthetic */ boolean f(fp5 fp5Var) {
        return fp5Var.c;
    }

    public static /* synthetic */ boolean i(fp5 fp5Var) {
        return fp5Var.f;
    }

    public static boolean j(ArrayList arrayList, ArrayList arrayList2) {
        return arrayList == null || arrayList.size() <= 0 || arrayList2 == null || arrayList2.size() <= 0 || (((long) arrayList.size()) < 4 && ((long) arrayList2.size()) < 20);
    }

    public static /* synthetic */ void l(fp5 fp5Var) {
        fp5Var.g();
    }

    public static /* synthetic */ boolean m(fp5 fp5Var) {
        fp5Var.f = false;
        return false;
    }

    public static /* synthetic */ Handler n(fp5 fp5Var) {
        return fp5Var.d;
    }

    public static /* synthetic */ Runnable o(fp5 fp5Var) {
        return fp5Var.g;
    }

    public final List a(ArrayList arrayList, ArrayList arrayList2) {
        if (!j(arrayList, arrayList2)) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList3 = new ArrayList();
        int i = 0;
        for (ep5 ep5Var : this.a) {
            if (jCurrentTimeMillis - ep5Var.d < 21600000000L) {
                arrayList3.add(ep5Var);
                i++;
            }
            if (i == 10) {
                break;
            }
        }
        return arrayList3;
    }

    public final void b() {
        LinkedList linkedList = this.a;
        if (linkedList == null || linkedList.size() <= 0) {
            Iterator it = gq5.l(this.b).iterator();
            while (it.hasNext()) {
                try {
                    String str = new String(lp5.h(xq5.g((String) it.next()), this.e), "UTF-8");
                    ep5 ep5Var = new ep5();
                    ep5Var.b(new JSONObject(str));
                    this.a.add(ep5Var);
                } catch (UnsupportedEncodingException | JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public final void c(ep5 ep5Var) {
        d(ep5Var, 1);
    }

    public final void d(ep5 ep5Var, int i) {
        if (ep5Var == null) {
            return;
        }
        ep5 ep5Var2 = null;
        int i2 = 0;
        ep5 ep5Var3 = null;
        for (ep5 ep5Var4 : this.a) {
            if (ep5Var4.a == i) {
                if (ep5Var3 == null) {
                    ep5Var3 = ep5Var4;
                }
                i2++;
                ep5Var2 = ep5Var4;
            }
        }
        if (ep5Var2 == null || ep5Var.d - ep5Var2.d >= 20000 || gq5.e(new double[]{ep5Var.b, ep5Var.c, ep5Var2.b, ep5Var2.c}) >= 20.0f) {
            if (i2 >= 5) {
                this.a.remove(ep5Var3);
            }
            if (this.a.size() >= 10) {
                this.a.removeFirst();
            }
            this.a.add(ep5Var);
            this.f = true;
        }
    }

    public final void e(boolean z) {
        if (!z) {
            this.g.run();
        }
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacks(this.g);
        }
        this.c = true;
    }

    public final void g() {
        StringBuilder sb = new StringBuilder();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            try {
                sb.append(xq5.f(lp5.e(((ep5) it.next()).a().getBytes("UTF-8"), this.e)) + "\n");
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

    public final void h(ep5 ep5Var) {
        d(ep5Var, 12);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public final void k(ep5 ep5Var) {
        if (this.a.size() > 0) {
            int i = ep5Var.a;
            if (i == 6 || i == 5) {
                ep5 ep5Var2 = (ep5) this.a.getLast();
                if (ep5Var2.c == ep5Var.c && ep5Var2.b == ep5Var.b && ep5Var2.e == ep5Var.e) {
                    return;
                }
                if (this.a.size() >= 10) {
                    this.a.removeFirst();
                }
            } else {
                if (this.a.contains(ep5Var)) {
                    return;
                }
                if (this.a.size() >= 10) {
                    this.a.removeFirst();
                }
            }
            this.a.add(ep5Var);
            this.f = true;
        }
    }
}
