package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.umeng.analytics.pro.bz;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ag {
    private final SimpleDateFormat a;
    private final ad b;

    private ag() {
        this.a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:SSS", Locale.US);
        this.b = new ad();
    }

    public static List<ag$b> a() {
        Cursor cursorA = w.a().a("t_sla", new String[]{bz.d, "_tm", "_dt"}, (String) null, "_tm", "30");
        if (cursorA == null) {
            return null;
        }
        if (cursorA.getCount() <= 0) {
            cursorA.close();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            try {
                ag$b ag_b = new ag$b();
                ag_b.a = cursorA.getString(cursorA.getColumnIndex(bz.d));
                ag_b.b = cursorA.getLong(cursorA.getColumnIndex("_tm"));
                ag_b.c = cursorA.getString(cursorA.getColumnIndex("_dt"));
                al.c(ag_b.toString(), new Object[0]);
                arrayList.add(ag_b);
            } catch (Throwable th) {
                try {
                    al.b(th);
                    return arrayList;
                } finally {
                    cursorA.close();
                }
            }
        }
        cursorA.close();
        return arrayList;
    }

    private ag$b b(ag$c ag_c) {
        if (ag_c == null || TextUtils.isEmpty(ag_c.b)) {
            al.d("sla convert event is null", new Object[0]);
            return null;
        }
        aa aaVarB = aa.b();
        if (aaVarB == null) {
            al.d("sla convert failed because ComInfoManager is null", new Object[0]);
            return null;
        }
        StringBuilder sb = new StringBuilder("&app_version=");
        sb.append(aaVarB.p);
        sb.append("&app_name=");
        sb.append(aaVarB.r);
        sb.append("&app_bundle_id=");
        sb.append(aaVarB.d);
        sb.append("&client_type=android&user_id=");
        sb.append(aaVarB.g());
        sb.append("&sdk_version=");
        sb.append(aaVarB.i);
        sb.append("&event_code=");
        sb.append(ag_c.b);
        sb.append("&event_result=");
        sb.append(ag_c.d ? 1 : 0);
        sb.append("&event_time=");
        sb.append(this.a.format(new Date(ag_c.c)));
        sb.append("&event_cost=");
        sb.append(ag_c.e);
        sb.append("&device_id=");
        sb.append(aaVarB.j());
        sb.append("&debug=");
        sb.append(aaVarB.E ? 1 : 0);
        sb.append("&param_0=");
        sb.append(ag_c.f);
        sb.append("&param_1=");
        sb.append(ag_c.a);
        sb.append("&param_2=");
        sb.append(aaVarB.N ? "rqd" : "ext");
        sb.append("&param_4=");
        sb.append(aaVarB.f());
        String string = sb.toString();
        if (!TextUtils.isEmpty(ag_c.g)) {
            string = string + "&param_3=" + ag_c.g;
        }
        al.c("sla convert eventId:%s eventType:%s, eventTime:%s success:%s cost:%s from:%s uploadMsg:", ag_c.a, ag_c.b, Long.valueOf(ag_c.c), Boolean.valueOf(ag_c.d), Long.valueOf(ag_c.e), ag_c.f, ag_c.g);
        String str = ag_c.a + "-" + ag_c.b;
        ag$b ag_b = new ag$b();
        ag_b.a = str;
        ag_b.b = ag_c.c;
        ag_b.c = string;
        return ag_b;
    }

    public static void c(List<ag$b> list) {
        if (list == null || list.isEmpty()) {
            al.c("sla batch report data is empty", new Object[0]);
            return;
        }
        al.c("sla batch report list size:%s", Integer.valueOf(list.size()));
        if (list.size() > 30) {
            list = list.subList(0, 29);
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ag$b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().c);
        }
        Pair<Integer, String> pairA = ad.a(arrayList);
        al.c("sla batch report result, rspCode:%s rspMsg:%s", pairA.first, pairA.second);
        if (((Integer) pairA.first).intValue() == 200) {
            d(list);
        }
    }

    public static void d(List<ag$b> list) {
        if (list == null || list.isEmpty()) {
            al.c("sla batch delete list is null", new Object[0]);
            return;
        }
        al.c("sla batch delete list size:%s", Integer.valueOf(list.size()));
        try {
            String str = "_id in (" + a(",", list) + ")";
            al.c("sla batch delete where:%s", str);
            w.a().a("t_sla", str);
        } catch (Throwable th) {
            al.b(th);
        }
    }

    private static void e(List<ag$b> list) {
        for (ag$b ag_b : list) {
            al.c("sla save id:%s time:%s msg:%s", ag_b.a, Long.valueOf(ag_b.b), ag_b.c);
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(bz.d, ag_b.a);
                contentValues.put("_tm", Long.valueOf(ag_b.b));
                contentValues.put("_dt", ag_b.c);
                w.a().a("t_sla", contentValues, (v) null);
            } catch (Throwable th) {
                al.b(th);
            }
        }
    }

    public /* synthetic */ ag(byte b) {
        this();
    }

    private static String a(String str, Iterable<ag$b> iterable) {
        Iterator<ag$b> it = iterable.iterator();
        if (!it.hasNext()) {
            return "";
        }
        StringBuilder sb = new StringBuilder("'");
        sb.append(it.next().a);
        sb.append("'");
        while (it.hasNext()) {
            sb.append(str);
            sb.append("'");
            sb.append(it.next().a);
            sb.append("'");
        }
        return sb.toString();
    }

    public final void a(List<ag$c> list) {
        if (list != null && !list.isEmpty()) {
            al.c("sla batch report event size:%s", Integer.valueOf(list.size()));
            ArrayList arrayList = new ArrayList();
            Iterator<ag$c> it = list.iterator();
            while (it.hasNext()) {
                ag$b ag_bB = b(it.next());
                if (ag_bB != null) {
                    arrayList.add(ag_bB);
                }
            }
            e(arrayList);
            b(arrayList);
            return;
        }
        al.d("sla batch report event is null", new Object[0]);
    }

    public final void a(ag$c ag_c) {
        if (TextUtils.isEmpty(ag_c.b)) {
            al.d("sla report event is null", new Object[0]);
        } else {
            al.c("sla report single event", new Object[0]);
            a(Collections.singletonList(ag_c));
        }
    }

    public final void b(List<ag$b> list) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ak.a().a(new ag$1(this, list));
        } else {
            c(list);
        }
    }
}
