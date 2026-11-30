package androidx.room;

import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.lifecycle.l;
import defpackage.cb4;
import defpackage.ci;
import defpackage.cs4;
import defpackage.gs4;
import defpackage.uc2;
import defpackage.v84;
import defpackage.vc2;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    public static final String[] o = {"UPDATE", "DELETE", "INSERT"};
    public final String[] b;
    public Map c;
    public final v84 e;
    public volatile gs4 h;
    public final c$b i;
    public final uc2 j;
    public d l;
    public ci d = null;
    public AtomicBoolean f = new AtomicBoolean(false);
    public volatile boolean g = false;
    public final cb4 k = new cb4();
    public final Object m = new Object();
    public Runnable n = new c$a(this);
    public final HashMap a = new HashMap();

    public c(v84 v84Var, Map map, Map map2, String... strArr) {
        this.e = v84Var;
        this.i = new c$b(strArr.length);
        this.c = map2;
        this.j = new uc2(v84Var);
        int length = strArr.length;
        this.b = new String[length];
        for (int i = 0; i < length; i++) {
            String str = strArr[i];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.a.put(lowerCase, Integer.valueOf(i));
            String str2 = (String) map.get(strArr[i]);
            String[] strArr2 = this.b;
            if (str2 != null) {
                strArr2[i] = str2.toLowerCase(locale);
            } else {
                strArr2[i] = lowerCase;
            }
        }
        for (Map$Entry map$Entry : map.entrySet()) {
            String str3 = (String) map$Entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) map$Entry.getKey()).toLowerCase(locale2);
                HashMap map3 = this.a;
                map3.put(lowerCase3, (Integer) map3.get(lowerCase2));
            }
        }
    }

    public static void c(StringBuilder sb, String str, String str2) {
        sb.append("`");
        sb.append("room_table_modification_trigger_");
        sb.append(str);
        sb.append("_");
        sb.append(str2);
        sb.append("`");
    }

    public static void d(cs4 cs4Var) {
        if (cs4Var.P()) {
            cs4Var.x();
        } else {
            cs4Var.n();
        }
    }

    public void a(c$c c_c) {
        c$d c_d;
        String[] strArrL = l(c_c.a);
        int[] iArr = new int[strArrL.length];
        int length = strArrL.length;
        for (int i = 0; i < length; i++) {
            Integer num = (Integer) this.a.get(strArrL[i].toLowerCase(Locale.US));
            if (num == null) {
                yt.a("There is no table with name ", strArrL[i]);
                return;
            }
            iArr[i] = num.intValue();
        }
        c$d c_d2 = new c$d(c_c, iArr, strArrL);
        synchronized (this.k) {
            c_d = (c$d) this.k.h(c_c, c_d2);
        }
        if (c_d == null && this.i.b(iArr)) {
            r();
        }
    }

    public void b(c$c c_c) {
        a(new c$e(this, c_c));
    }

    public l e(String[] strArr, boolean z, Callable callable) {
        return this.j.a(t(strArr), z, callable);
    }

    public boolean f() {
        if (!this.e.isOpen()) {
            return false;
        }
        if (!this.g) {
            this.e.getOpenHelper().getWritableDatabase();
        }
        if (this.g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public void g(cs4 cs4Var) {
        synchronized (this) {
            try {
                if (this.g) {
                    Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
                    return;
                }
                cs4Var.t("PRAGMA temp_store = MEMORY;");
                cs4Var.t("PRAGMA recursive_triggers='ON';");
                cs4Var.t("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                s(cs4Var);
                this.h = cs4Var.F("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                this.g = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void h(String... strArr) {
        synchronized (this.k) {
            try {
                for (Map$Entry map$Entry : this.k) {
                    if (!((c$c) map$Entry.getKey()).a()) {
                        ((c$d) map$Entry.getValue()).b(strArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i() {
        synchronized (this) {
            this.g = false;
            this.i.d();
        }
    }

    public void j() {
        if (this.f.compareAndSet(false, true)) {
            ci ciVar = this.d;
            if (ciVar != null) {
                ciVar.e();
            }
            this.e.getQueryExecutor().execute(this.n);
        }
    }

    public void k(c$c c_c) {
        c$d c_d;
        synchronized (this.k) {
            c_d = (c$d) this.k.i(c_c);
        }
        if (c_d == null || !this.i.c(c_d.a)) {
            return;
        }
        r();
    }

    public final String[] l(String[] strArr) {
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (this.c.containsKey(lowerCase)) {
                hashSet.addAll((Collection) this.c.get(lowerCase));
            } else {
                hashSet.add(str);
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public void m(ci ciVar) {
        this.d = ciVar;
        ciVar.h(new vc2(this));
    }

    public void n(Context context, String str, Intent intent) {
        this.l = new d(context, str, intent, this, this.e.getQueryExecutor());
    }

    public final void o(cs4 cs4Var, int i) {
        cs4Var.t("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i + ", 0)");
        String str = this.b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : o) {
            sb.setLength(0);
            sb.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            c(sb, str, str2);
            sb.append(" AFTER ");
            sb.append(str2);
            sb.append(" ON `");
            sb.append(str);
            sb.append("` BEGIN UPDATE ");
            sb.append("room_table_modification_log");
            sb.append(" SET ");
            sb.append("invalidated");
            sb.append(" = 1");
            sb.append(" WHERE ");
            sb.append("table_id");
            sb.append(" = ");
            sb.append(i);
            sb.append(" AND ");
            sb.append("invalidated");
            sb.append(" = 0");
            sb.append("; END");
            cs4Var.t(sb.toString());
        }
    }

    public void p() {
        d dVar = this.l;
        if (dVar != null) {
            dVar.a();
            this.l = null;
        }
    }

    public final void q(cs4 cs4Var, int i) {
        String str = this.b[i];
        StringBuilder sb = new StringBuilder();
        for (String str2 : o) {
            sb.setLength(0);
            sb.append("DROP TRIGGER IF EXISTS ");
            c(sb, str, str2);
            cs4Var.t(sb.toString());
        }
    }

    public void r() {
        if (this.e.isOpen()) {
            s(this.e.getOpenHelper().getWritableDatabase());
        }
    }

    public void s(cs4 cs4Var) {
        if (cs4Var.O()) {
            return;
        }
        try {
            Lock closeLock = this.e.getCloseLock();
            closeLock.lock();
            try {
                synchronized (this.m) {
                    try {
                        int[] iArrA = this.i.a();
                        if (iArrA != null) {
                            int length = iArrA.length;
                            d(cs4Var);
                            for (int i = 0; i < length; i++) {
                                try {
                                    int i2 = iArrA[i];
                                    if (i2 == 1) {
                                        o(cs4Var, i);
                                    } else if (i2 == 2) {
                                        q(cs4Var, i);
                                    }
                                } catch (Throwable th) {
                                    cs4Var.y();
                                    throw th;
                                }
                            }
                            cs4Var.w();
                            cs4Var.y();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                closeLock.unlock();
            } catch (Throwable th3) {
                closeLock.unlock();
                throw th3;
            }
        } catch (SQLiteException | IllegalStateException e) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
        }
    }

    public final String[] t(String[] strArr) {
        String[] strArrL = l(strArr);
        for (String str : strArrL) {
            if (!this.a.containsKey(str.toLowerCase(Locale.US))) {
                xm5.a("There is no table with name ".concat(str));
                return null;
            }
        }
        return strArrL;
    }
}
