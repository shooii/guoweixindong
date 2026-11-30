package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.umeng.analytics.pro.bz;
import java.io.BufferedReader;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r {
    private static boolean e = true;
    private Context a;
    private long b;
    private int c;
    private boolean d;

    public r(Context context, boolean z) {
        this.a = context;
        this.d = z;
    }

    private void a(List<UserInfoBean> list, boolean z) {
        aa aaVarB;
        if (!b(z)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (UserInfoBean userInfoBean : list) {
                userInfoBean.f = jCurrentTimeMillis;
                a(userInfoBean, true);
            }
            al.d("uploadCheck failed", new Object[0]);
            return;
        }
        int i = this.c == 1 ? 1 : 2;
        bv bvVar = null;
        if (list != null && list.size() != 0 && (aaVarB = aa.b()) != null) {
            aaVarB.r();
            bv bvVar2 = new bv();
            bvVar2.b = aaVarB.e;
            bvVar2.c = aaVarB.j();
            ArrayList<bu> arrayList = new ArrayList<>();
            Iterator<UserInfoBean> it = list.iterator();
            while (it.hasNext()) {
                bu buVarA = ae.a(it.next());
                if (buVarA != null) {
                    arrayList.add(buVarA);
                }
            }
            bvVar2.d = arrayList;
            HashMap map = new HashMap();
            bvVar2.e = map;
            map.put("A7", "");
            bvVar2.e.put("A6", aa.q());
            bvVar2.e.put("A5", aaVarB.p());
            Map<String, String> map2 = bvVar2.e;
            StringBuilder sb = new StringBuilder();
            sb.append(aaVarB.n());
            map2.put("A2", sb.toString());
            Map<String, String> map3 = bvVar2.e;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aaVarB.n());
            map3.put("A1", sb2.toString());
            bvVar2.e.put("A24", aaVarB.c());
            Map<String, String> map4 = bvVar2.e;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(aaVarB.o());
            map4.put("A17", sb3.toString());
            bvVar2.e.put("A15", aaVarB.t());
            Map<String, String> map5 = bvVar2.e;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(aaVarB.u());
            map5.put("A13", sb4.toString());
            bvVar2.e.put("F08", aaVarB.F);
            bvVar2.e.put("F09", aaVarB.G);
            Map<String, String> mapB = aaVarB.B();
            if (mapB != null && mapB.size() > 0) {
                for (Map$Entry<String, String> map$Entry : mapB.entrySet()) {
                    bvVar2.e.put("C04_" + map$Entry.getKey(), map$Entry.getValue());
                }
            }
            if (i == 1) {
                bvVar2.a = (byte) 1;
            } else if (i != 2) {
                al.e("unknown up type %d ", Integer.valueOf(i));
            } else {
                bvVar2.a = (byte) 2;
            }
            bvVar = bvVar2;
        }
        if (bvVar == null) {
            al.d("[UserInfo] Failed to create UserInfoPackage.", new Object[0]);
            return;
        }
        byte[] bArrA = ae.a((m) bvVar);
        if (bArrA == null) {
            al.d("[UserInfo] Failed to encode data.", new Object[0]);
            return;
        }
        bq bqVarA = ae.a(840, bArrA);
        if (bqVarA == null) {
            al.d("[UserInfo] Request package is null.", new Object[0]);
            return;
        }
        ai.a().a(1001, bqVarA, ac.a().c().q, StrategyBean.a, new r$1(this, list), this.c == 1);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0074 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r1
  0x0074: PHI (r1v2 boolean) = (r1v0 boolean), (r1v3 boolean) binds: [B:25:0x006a, B:36:0x0087] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    private boolean b(boolean z) {
        boolean z2 = true;
        if (!e) {
            return true;
        }
        File file = new File(this.a.getFilesDir(), "bugly_last_us_up_tm");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z) {
            am.a(file, String.valueOf(jCurrentTimeMillis), 1024L, false);
            return true;
        }
        if (file.exists()) {
            BufferedReader bufferedReaderA = ap.a(file);
            if (bufferedReaderA != null) {
                try {
                    long jLongValue = Long.valueOf(bufferedReaderA.readLine().trim()).longValue();
                    if (jCurrentTimeMillis < jLongValue || jCurrentTimeMillis - jLongValue > 86400000 || jCurrentTimeMillis - jLongValue >= 300000) {
                        am.a(file, String.valueOf(jCurrentTimeMillis), 1024L, false);
                    } else {
                        z2 = false;
                    }
                    if (bufferedReaderA != null) {
                    }
                } catch (Throwable th) {
                    try {
                        al.b(th);
                        am.a(file, String.valueOf(jCurrentTimeMillis), 1024L, false);
                    } finally {
                        try {
                            bufferedReaderA.close();
                        } catch (Exception e2) {
                            al.a(e2);
                        }
                    }
                }
            } else if (bufferedReaderA != null) {
            }
        } else {
            am.a(file, String.valueOf(jCurrentTimeMillis), 1024L, false);
        }
        return z2;
    }

    private static void b(List<UserInfoBean> list, List<UserInfoBean> list2) {
        Iterator<UserInfoBean> it = list.iterator();
        while (it.hasNext()) {
            UserInfoBean next = it.next();
            if (next.f != -1) {
                it.remove();
                if (next.e < ap.b()) {
                    list2.add(next);
                }
            }
        }
    }

    public final void b() {
        ak akVarA = ak.a();
        if (akVarA != null) {
            akVarA.a(new r$2(this));
        }
    }

    private static void b(List<UserInfoBean> list) {
        if (list.size() == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size() && i < 50; i++) {
            UserInfoBean userInfoBean = list.get(i);
            sb.append(" or _id = ");
            sb.append(userInfoBean.a);
        }
        String string = sb.toString();
        if (string.length() > 0) {
            string = string.substring(4);
        }
        sb.setLength(0);
        try {
            al.c("[Database] deleted %s data %d", "t_ui", Integer.valueOf(w.a().a("t_ui", string)));
        } catch (Throwable th) {
            if (al.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private static ContentValues b(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            long j = userInfoBean.a;
            if (j > 0) {
                contentValues.put(bz.d, Long.valueOf(j));
            }
            contentValues.put("_tm", Long.valueOf(userInfoBean.e));
            contentValues.put("_ut", Long.valueOf(userInfoBean.f));
            contentValues.put(bz.e, Integer.valueOf(userInfoBean.b));
            contentValues.put("_pc", userInfoBean.c);
            contentValues.put("_dt", ap.a(userInfoBean));
            return contentValues;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public static /* synthetic */ long b(r rVar) {
        return rVar.b;
    }

    public static /* synthetic */ void a(r rVar, boolean z) {
        rVar.a(z);
    }

    public static /* synthetic */ boolean a(r rVar) {
        return rVar.d;
    }

    public final void a(int i, boolean z) {
        ac acVarA = ac.a();
        if (acVarA != null && !acVarA.c().g && i != 1 && i != 3) {
            al.e("UserInfo is disable", new Object[0]);
            return;
        }
        if (i == 1 || i == 3) {
            this.c++;
        }
        aa aaVarA = aa.a(this.a);
        UserInfoBean userInfoBean = new UserInfoBean();
        userInfoBean.b = i;
        userInfoBean.c = aaVarA.e;
        userInfoBean.d = aaVarA.g();
        userInfoBean.e = System.currentTimeMillis();
        userInfoBean.f = -1L;
        userInfoBean.n = aaVarA.p;
        userInfoBean.o = i == 1 ? 1 : 0;
        userInfoBean.l = aaVarA.a();
        userInfoBean.m = aaVarA.z;
        userInfoBean.g = aaVarA.A;
        userInfoBean.h = aaVarA.B;
        userInfoBean.i = aaVarA.C;
        userInfoBean.k = aaVarA.D;
        userInfoBean.r = aaVarA.w();
        userInfoBean.s = aaVarA.B();
        userInfoBean.p = aaVarA.C();
        userInfoBean.q = aaVarA.y;
        ak.a().a(new r$a(this, userInfoBean, z), 0L);
    }

    public final void a(long j) {
        ak.a().a(new r$c(this, j), j);
    }

    public final void a() {
        this.b = ap.b() + 86400000;
        ak.a().a(new r$b(this), (this.b - System.currentTimeMillis()) + 5000);
    }

    private static void a(List<UserInfoBean> list, List<UserInfoBean> list2) {
        int size = list.size() - 20;
        if (size > 0) {
            int i = 0;
            while (i < list.size() - 1) {
                int i2 = i + 1;
                for (int i3 = i2; i3 < list.size(); i3++) {
                    if (list.get(i).e > list.get(i3).e) {
                        UserInfoBean userInfoBean = list.get(i);
                        list.set(i, list.get(i3));
                        list.set(i3, userInfoBean);
                    }
                }
                i = i2;
            }
            for (int i4 = 0; i4 < size; i4++) {
                list2.add(list.get(i4));
            }
        }
    }

    private static int a(List<UserInfoBean> list) {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = 0;
        for (UserInfoBean userInfoBean : list) {
            if (userInfoBean.e > jCurrentTimeMillis - 600000 && ((i = userInfoBean.b) == 1 || i == 4 || i == 3)) {
                i2++;
            }
        }
        return i2;
    }

    public static /* synthetic */ void a(r rVar, UserInfoBean userInfoBean, boolean z) {
        rVar.a(userInfoBean, z);
    }

    private void a(UserInfoBean userInfoBean, boolean z) {
        List<UserInfoBean> listA;
        if (userInfoBean == null) {
            return;
        }
        if (!z && userInfoBean.b != 1 && (listA = a(aa.a(this.a).e)) != null && listA.size() >= 20) {
            al.a("[UserInfo] There are too many user info in local: %d", Integer.valueOf(listA.size()));
            return;
        }
        long jA = w.a().a("t_ui", b(userInfoBean), (v) null);
        if (jA >= 0) {
            al.c("[Database] insert %s success with ID: %d", "t_ui", Long.valueOf(jA));
            userInfoBean.a = jA;
        }
    }

    public static List<UserInfoBean> a(String str) {
        Cursor cursorA;
        String str2;
        try {
            if (ap.b(str)) {
                str2 = null;
            } else {
                str2 = "_pc = '" + str + "'";
            }
            cursorA = w.a().a("t_ui", (String[]) null, str2);
            if (cursorA == null) {
                if (cursorA != null) {
                    cursorA.close();
                }
                return null;
            }
            try {
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = new ArrayList();
                while (cursorA.moveToNext()) {
                    UserInfoBean userInfoBeanA = a(cursorA);
                    if (userInfoBeanA != null) {
                        arrayList.add(userInfoBeanA);
                    } else {
                        try {
                            long j = cursorA.getLong(cursorA.getColumnIndex(bz.d));
                            sb.append(" or _id = ");
                            sb.append(j);
                        } catch (Throwable unused) {
                            al.d("[Database] unknown id.", new Object[0]);
                        }
                    }
                }
                String string = sb.toString();
                if (string.length() > 0) {
                    al.d("[Database] deleted %s error data %d", "t_ui", Integer.valueOf(w.a().a("t_ui", string.substring(4))));
                }
                cursorA.close();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                try {
                    if (!al.a(th)) {
                        th.printStackTrace();
                    }
                    return null;
                } finally {
                    if (cursorA != null) {
                        cursorA.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursorA = null;
        }
    }

    private static UserInfoBean a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j = cursor.getLong(cursor.getColumnIndex(bz.d));
            UserInfoBean userInfoBean = (UserInfoBean) ap.a(blob, UserInfoBean.CREATOR);
            if (userInfoBean == null) {
                return userInfoBean;
            }
            userInfoBean.a = j;
            return userInfoBean;
        } catch (Throwable th) {
            if (!al.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private synchronized void a(boolean z) {
        ai aiVarA;
        ac acVarA;
        if (this.d && (aiVarA = ai.a()) != null && (acVarA = ac.a()) != null && (!acVarA.b() || aiVarA.b(1001))) {
            String str = aa.a(this.a).e;
            ArrayList arrayList = new ArrayList();
            List<UserInfoBean> listA = a(str);
            boolean z2 = true;
            if (listA != null) {
                a(listA, arrayList);
                b(listA, arrayList);
                int iA = a(listA);
                if (iA > 15) {
                    al.d("[UserInfo] Upload user info too many times in 10 min: %d", Integer.valueOf(iA));
                    z2 = false;
                }
            } else {
                listA = new ArrayList<>();
            }
            if (arrayList.size() > 0) {
                b(arrayList);
            }
            if (z2 && listA.size() != 0) {
                al.c("[UserInfo] Upload user info(size: %d)", Integer.valueOf(listA.size()));
                a(listA, z);
                return;
            }
            al.c("[UserInfo] There is no user info in local database.", new Object[0]);
        }
    }

    public static /* synthetic */ void a(UserInfoBean userInfoBean) {
        aa aaVarB;
        if (userInfoBean == null || (aaVarB = aa.b()) == null) {
            return;
        }
        userInfoBean.j = aaVarB.e();
    }
}
