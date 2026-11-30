package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationClientOption$GeoLanguage;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.umeng.analytics.pro.g;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class mp5 {
    public Hashtable a = new Hashtable();
    public long b = 0;
    public boolean c = false;
    public String d = "2.0.201501131131".replace(".", "");
    public String e = null;
    public boolean f = true;
    public long g = 0;
    public String h = null;
    public cp5 i = null;
    public String j = null;
    public long k = 0;
    public boolean l = true;
    public boolean m = true;
    public String n = String.valueOf(AMapLocationClientOption$GeoLanguage.DEFAULT);

    public static void n(String str, Hashtable hashtable) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        hashtable.clear();
        for (String str2 : str.split("#")) {
            if (!TextUtils.isEmpty(str2) && !str2.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR)) {
                hashtable.put(str2, "");
            }
        }
    }

    public static boolean p(String str, yo5 yo5Var) {
        if (TextUtils.isEmpty(str) || !gq5.r(yo5Var) || str.startsWith("#")) {
            return false;
        }
        return str.contains("network");
    }

    public static boolean q(String str, StringBuilder sb) {
        String strSubstring;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(sb) || !str.contains(",access") || sb.indexOf(",access") == -1) {
            return false;
        }
        String[] strArrSplit = str.split(",access");
        if (strArrSplit[0].contains("#")) {
            String str2 = strArrSplit[0];
            strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
        } else {
            strSubstring = strArrSplit[0];
        }
        if (TextUtils.isEmpty(strSubstring)) {
            return false;
        }
        return sb.toString().contains(strSubstring + ",access");
    }

    public static double[] s(double[] dArr, double[] dArr2) {
        double[] dArr3 = new double[3];
        double d = 0.0d;
        double d2 = 0.0d;
        double d3 = 0.0d;
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < dArr.length; i3++) {
            double d4 = dArr[i3];
            d2 += d4 * d4;
            double d5 = dArr2[i3];
            d3 += d5 * d5;
            d += d4 * d5;
            if (d5 == 1.0d) {
                i2++;
                if (d4 == 1.0d) {
                    i++;
                }
            }
        }
        dArr3[0] = d / (Math.sqrt(d2) * Math.sqrt(d3));
        double d6 = i;
        dArr3[1] = (d6 * 1.0d) / ((double) i2);
        dArr3[2] = d6;
        for (int i4 = 0; i4 < 2; i4++) {
            if (dArr3[i4] > 1.0d) {
                dArr3[i4] = 1.0d;
            }
        }
        return dArr3;
    }

    public final yo5 a(Context context, String str, StringBuilder sb, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str) || !wp5.r()) {
            return null;
        }
        String str2 = str + ContainerUtils.FIELD_DELIMITER + this.l + ContainerUtils.FIELD_DELIMITER + this.m + ContainerUtils.FIELD_DELIMITER + this.n;
        if (str2.contains("gps") || !wp5.r() || sb == null) {
            return null;
        }
        if (u()) {
            v();
            return null;
        }
        if (z && !this.c) {
            try {
                String strE = e(str2, sb, context);
                v();
                h(context, strE, z2);
            } catch (Throwable unused) {
            }
        }
        if (this.a.isEmpty()) {
            return null;
        }
        return c(str2, sb, z2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    public final yo5 b(dp5 dp5Var, boolean z, yo5 yo5Var, kp5 kp5Var, StringBuilder sb, String str, Context context, boolean z2) {
        cp5 cp5Var;
        boolean z3;
        long jG;
        String str2;
        String str3 = str;
        if (!o(yo5Var, z2)) {
            return null;
        }
        try {
            cp5 cp5VarB = dp5Var.B();
            boolean z4 = true;
            boolean z5 = false;
            boolean z6 = !(cp5VarB == null && this.i == null) && ((cp5Var = this.i) == null || !cp5Var.equals(cp5VarB));
            if (yo5Var != null) {
                int size = kp5Var.q().size();
                if (yo5Var.getAccuracy() <= 299.0f || size <= 5) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            } else {
                z3 = false;
            }
            if (yo5Var != null && (str2 = this.h) != null && !z3 && !z6) {
                boolean zT = gq5.t(str2, sb.toString());
                if (this.g == 0 || gq5.B() - this.g >= 3000) {
                    z4 = false;
                }
                if ((zT || z4) && gq5.r(yo5Var)) {
                    yo5Var.D("mem");
                    yo5Var.setLocationType(2);
                    return yo5Var;
                }
                z5 = zT;
            }
            if (z5) {
                this.g = 0L;
            } else {
                this.g = gq5.B();
            }
            String str4 = this.j;
            if (str4 == null || str3.equals(str4)) {
                if (this.j == null) {
                    jG = gq5.g();
                    this.k = jG;
                    this.j = str3;
                } else {
                    this.k = gq5.g();
                }
            } else if (gq5.g() - this.k < 3000) {
                str3 = this.j;
            } else {
                jG = gq5.g();
                this.k = jG;
                this.j = str3;
            }
            yo5 yo5VarA = (z3 || z) ? null : a(context, str3, sb, false, false);
            if ((!z && !gq5.r(yo5VarA)) || z3 || z) {
                return null;
            }
            this.g = 0L;
            yo5VarA.setLocationType(4);
            return yo5VarA;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [android.location.Location, yo5] */
    public final yo5 c(String str, StringBuilder sb, boolean z) {
        mp5$a mp5_aD;
        try {
            if (str.contains("cgiwifi") || str.contains("wifi")) {
                mp5_aD = d(sb, str);
            } else {
                mp5_aD = (str.contains("cgi") && this.a.containsKey(str) && ((ArrayList) this.a.get(str)).size() > 0) ? (mp5$a) ((ArrayList) this.a.get(str)).get(0) : null;
            }
            if (mp5_aD != null && gq5.r(mp5_aD.a())) {
                ?? A = mp5_aD.a();
                A.D("mem");
                A.J(mp5_aD.d());
                if (!z && !wp5.f(A.getTime())) {
                    Hashtable hashtable = this.a;
                    if (hashtable != null && hashtable.containsKey(str)) {
                        ((ArrayList) this.a.get(str)).remove(mp5_aD);
                    }
                }
                if (gq5.r(A)) {
                    this.g = 0L;
                }
                A.setLocationType(4);
                return A;
            }
        } catch (Throwable th) {
            xp5.h(th, "Cache", "get1");
        }
        return null;
    }

    public final mp5$a d(StringBuilder sb, String str) {
        mp5$a mp5_a;
        char c;
        mp5$a mp5_a2;
        mp5$a mp5_a3 = null;
        if (this.a.isEmpty() || TextUtils.isEmpty(sb)) {
            return null;
        }
        if (!this.a.containsKey(str)) {
            return null;
        }
        Hashtable hashtable = new Hashtable();
        Hashtable hashtable2 = new Hashtable();
        Hashtable hashtable3 = new Hashtable();
        ArrayList arrayList = (ArrayList) this.a.get(str);
        char c2 = 1;
        int size = arrayList.size() - 1;
        while (true) {
            if (size >= 0) {
                mp5$a mp5_a4 = (mp5$a) arrayList.get(size);
                if (!TextUtils.isEmpty(mp5_a4.d())) {
                    if (q(mp5_a4.d(), sb)) {
                        if (!gq5.t(mp5_a4.d(), sb.toString())) {
                            c = c2;
                        }
                        mp5_a2 = mp5_a4;
                        break;
                    }
                    c = 0;
                    n(mp5_a4.d(), hashtable);
                    n(sb.toString(), hashtable2);
                    hashtable3.clear();
                    Iterator it = hashtable.keySet().iterator();
                    while (it.hasNext()) {
                        hashtable3.put((String) it.next(), "");
                    }
                    Iterator it2 = hashtable2.keySet().iterator();
                    while (it2.hasNext()) {
                        hashtable3.put((String) it2.next(), "");
                    }
                    Set setKeySet = hashtable3.keySet();
                    double[] dArr = new double[setKeySet.size()];
                    double[] dArr2 = new double[setKeySet.size()];
                    Iterator it3 = setKeySet.iterator();
                    int i = 0;
                    while (it3 != null && it3.hasNext()) {
                        mp5$a mp5_a5 = mp5_a3;
                        String str2 = (String) it3.next();
                        double d = 0.0d;
                        dArr[i] = hashtable.containsKey(str2) ? 1.0d : 0.0d;
                        if (hashtable2.containsKey(str2)) {
                            d = 1.0d;
                        }
                        dArr2[i] = d;
                        i++;
                        mp5_a3 = mp5_a5;
                    }
                    mp5_a = mp5_a3;
                    setKeySet.clear();
                    double[] dArrS = s(dArr, dArr2);
                    if (dArrS[0] < 0.800000011920929d) {
                        mp5_a2 = mp5_a4;
                        if (dArrS[c2] >= Math.min(wp5.u(), 0.618d) || (c != 0 && dArrS[0] >= Math.min(wp5.u(), 0.618d))) {
                            break;
                        }
                    } else {
                        mp5_a2 = mp5_a4;
                        break;
                    }
                } else {
                    mp5_a = mp5_a3;
                }
                size--;
                mp5_a3 = mp5_a;
                c2 = 1;
            }
            hashtable.clear();
            hashtable2.clear();
            hashtable3.clear();
            return mp5_a3;
        }
        mp5_a3 = mp5_a2;
        hashtable.clear();
        hashtable2.clear();
        hashtable3.clear();
        return mp5_a3;
    }

    public final String e(String str, StringBuilder sb, Context context) {
        String strSubstring;
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            this.e = gq5.e0(context);
            if (str.contains(ContainerUtils.FIELD_DELIMITER)) {
                str = str.substring(0, str.indexOf(ContainerUtils.FIELD_DELIMITER));
            }
            String strSubstring2 = str.substring(str.lastIndexOf("#") + 1);
            if (strSubstring2.equals("cgi")) {
                jSONObject.put("cgi", str.substring(0, str.length() - 12));
            } else if (!TextUtils.isEmpty(sb) && sb.indexOf(",access") != -1) {
                jSONObject.put("cgi", str.substring(0, str.length() - (strSubstring2.length() + 9)));
                String[] strArrSplit = sb.toString().split(",access");
                if (strArrSplit[0].contains("#")) {
                    String str2 = strArrSplit[0];
                    strSubstring = str2.substring(str2.lastIndexOf("#") + 1);
                } else {
                    strSubstring = strArrSplit[0];
                }
                jSONObject.put("mmac", strSubstring);
            }
            return xq5.f(lp5.e(jSONObject.toString().getBytes("UTF-8"), this.e));
        } catch (Throwable unused) {
            return null;
        }
    }

    public final void f() {
        this.g = 0L;
        this.h = null;
    }

    public final void g(Context context) {
        if (this.c) {
            return;
        }
        try {
            v();
            h(context, null, false);
        } catch (Throwable th) {
            xp5.h(th, "Cache", "loadDB");
        }
        this.c = true;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0241 A[EDGE_INSN: B:116:0x0241->B:82:0x0241 BREAK  A[LOOP:0: B:39:0x00b4->B:84:0x0251], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0251 A[LOOP:0: B:39:0x00b4->B:84:0x0251, LOOP_END] */
    public final void h(Context context, String str, boolean z) {
        Cursor cursorQuery;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        StringBuilder sb;
        mp5 mp5Var = this;
        Context context2 = context;
        if (!wp5.r() || context2 == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            int i = 0;
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = context2.openOrCreateDatabase("hmdb", 0, null);
            try {
                if (!gq5.o(sQLiteDatabaseOpenOrCreateDatabase, "hist")) {
                    if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                        return;
                    }
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                if (z) {
                    long jG = gq5.g() - 172800000;
                    sb2.append("time >");
                    sb2.append(jG);
                    if (str != null) {
                        sb2.append(" and feature = '");
                        sb2.append(str.concat("'"));
                    }
                } else {
                    long jG2 = gq5.g() - wp5.o();
                    sb2.append("time >");
                    sb2.append(jG2);
                    if (str != null) {
                        sb2.append(" and feature = '");
                        sb2.append(str.concat("'"));
                    }
                }
                cursorQuery = sQLiteDatabaseOpenOrCreateDatabase.query("hist" + mp5Var.d, new String[]{"feature", " nb", "loc"}, sb2.toString(), null, null, null, "time ASC", null);
                try {
                    StringBuilder sb3 = new StringBuilder();
                    if (mp5Var.e == null) {
                        mp5Var.e = gq5.e0(context2);
                    }
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        while (true) {
                            if (cursorQuery.getString(i).startsWith("{")) {
                                jSONObject = new JSONObject(cursorQuery.getString(i));
                                sb3.delete(i, sb3.length());
                                if (!TextUtils.isEmpty(cursorQuery.getString(1))) {
                                    sb3.append(cursorQuery.getString(1));
                                } else if (gq5.u(jSONObject, "mmac")) {
                                    sb3.append("#");
                                    sb3.append(jSONObject.getString("mmac"));
                                    sb3.append(",access");
                                }
                                jSONObject2 = new JSONObject(cursorQuery.getString(2));
                                if (gq5.u(jSONObject2, g.y)) {
                                    jSONObject2.put(g.y, "new");
                                }
                            } else {
                                JSONObject jSONObject3 = new JSONObject(new String(lp5.h(xq5.g(cursorQuery.getString(i)), mp5Var.e), "UTF-8"));
                                sb3.delete(0, sb3.length());
                                if (!TextUtils.isEmpty(cursorQuery.getString(1))) {
                                    sb3.append(new String(lp5.h(xq5.g(cursorQuery.getString(1)), mp5Var.e), "UTF-8"));
                                } else if (gq5.u(jSONObject3, "mmac")) {
                                    sb3.append("#");
                                    sb3.append(jSONObject3.getString("mmac"));
                                    sb3.append(",access");
                                }
                                JSONObject jSONObject4 = new JSONObject(new String(lp5.h(xq5.g(cursorQuery.getString(2)), mp5Var.e), "UTF-8"));
                                if (gq5.u(jSONObject4, g.y)) {
                                    jSONObject4.put(g.y, "new");
                                }
                                jSONObject = jSONObject3;
                                jSONObject2 = jSONObject4;
                            }
                            yo5 yo5Var = new yo5("");
                            yo5Var.x(jSONObject2);
                            if (gq5.u(jSONObject, "mmac") && gq5.u(jSONObject, "cgi")) {
                                String str2 = (jSONObject.getString("cgi") + "#") + "network#";
                                if (jSONObject.getString("cgi").contains("#")) {
                                    sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("cgiwifi");
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(str2);
                                    sb.append("wifi");
                                }
                            } else {
                                if (gq5.u(jSONObject, "cgi")) {
                                    String str3 = (jSONObject.getString("cgi") + "#") + "network#";
                                    if (jSONObject.getString("cgi").contains("#")) {
                                        sb = new StringBuilder();
                                        sb.append(str3);
                                        sb.append("cgi");
                                    }
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    mp5Var = this;
                                    context2 = context;
                                    sb2 = sb2;
                                    i = 0;
                                }
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                    break;
                                }
                                mp5Var = this;
                                context2 = context;
                                sb2 = sb2;
                                i = 0;
                            }
                            mp5Var.m(sb.toString(), sb3, yo5Var, context2, false);
                            if (!cursorQuery.moveToNext()) {
                                break;
                                break;
                            }
                            mp5Var = this;
                            context2 = context;
                            sb2 = sb2;
                            i = 0;
                        }
                        sb3.delete(0, sb3.length());
                        sb2.delete(0, sb2.length());
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                        sQLiteDatabaseOpenOrCreateDatabase.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    sQLiteDatabase = sQLiteDatabaseOpenOrCreateDatabase;
                    try {
                        xp5.h(th, "DB", "fetchHist p2");
                    } finally {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                            sQLiteDatabase.close();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                cursorQuery = null;
            }
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
        }
    }

    public final void i(AMapLocationClientOption aMapLocationClientOption) {
        this.m = aMapLocationClientOption.isNeedAddress();
        this.l = aMapLocationClientOption.isOffset();
        this.f = aMapLocationClientOption.isLocationCacheEnable();
        this.n = String.valueOf(aMapLocationClientOption.getGeoLanguage());
    }

    public final void j(cp5 cp5Var) {
        this.i = cp5Var;
    }

    public final void k(String str) {
        this.h = str;
    }

    public final void l(String str, AMapLocation aMapLocation, StringBuilder sb, Context context) {
        if (context == null) {
            return;
        }
        if (this.e == null) {
            this.e = gq5.e0(context);
        }
        String strE = e(str, sb, context);
        StringBuilder sb2 = new StringBuilder();
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            sb2.append("CREATE TABLE IF NOT EXISTS hist");
            sb2.append(this.d);
            sb2.append(" (feature VARCHAR PRIMARY KEY, nb VARCHAR, loc VARCHAR, time VARCHAR);");
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString());
            sb2.delete(0, sb2.length());
            sb2.append("REPLACE INTO ");
            sb2.append("hist");
            sb2.append(this.d);
            sb2.append(" VALUES (?, ?, ?, ?)");
            Object[] objArr = new Object[4];
            objArr[0] = strE;
            byte[] bArrE = lp5.e(sb.toString().getBytes("UTF-8"), this.e);
            objArr[1] = bArrE;
            objArr[2] = lp5.e(aMapLocation.toStr().getBytes("UTF-8"), this.e);
            objArr[3] = Long.valueOf(aMapLocation.getTime());
            for (int i = 1; i < 3; i++) {
                objArr[i] = xq5.f((byte[]) objArr[i]);
            }
            sQLiteDatabaseOpenOrCreateDatabase.execSQL(sb2.toString(), objArr);
            sb2.delete(0, sb2.length());
            sb2.delete(0, sb2.length());
            if (sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                sQLiteDatabaseOpenOrCreateDatabase.close();
            }
        } catch (Throwable th) {
            try {
                xp5.h(th, "DB", "updateHist");
            } finally {
                sb2.delete(0, sb2.length());
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
            }
        }
    }

    public final void m(String str, StringBuilder sb, yo5 yo5Var, Context context, boolean z) {
        try {
            if (gq5.r(yo5Var)) {
                String str2 = str + ContainerUtils.FIELD_DELIMITER + yo5Var.isOffset() + ContainerUtils.FIELD_DELIMITER + yo5Var.L() + ContainerUtils.FIELD_DELIMITER + yo5Var.M();
                if (p(str2, yo5Var) && !yo5Var.C().equals("mem") && !yo5Var.C().equals("file") && !yo5Var.C().equals("wifioff") && !"-3".equals(yo5Var.A())) {
                    if (u()) {
                        v();
                    }
                    JSONObject jSONObjectE = yo5Var.E();
                    if (gq5.u(jSONObjectE, "offpct")) {
                        jSONObjectE.remove("offpct");
                        yo5Var.t(jSONObjectE);
                    }
                    if (str2.contains("wifi")) {
                        if (TextUtils.isEmpty(sb)) {
                            return;
                        }
                        if (yo5Var.getAccuracy() >= 300.0f) {
                            int i = 0;
                            for (String str3 : sb.toString().split("#")) {
                                if (str3.contains(",")) {
                                    i++;
                                }
                            }
                            if (i >= 8) {
                                return;
                            }
                        } else if (yo5Var.getAccuracy() <= 3.0f) {
                            return;
                        }
                        if (str2.contains("cgiwifi") && !TextUtils.isEmpty(yo5Var.G())) {
                            String strReplace = str2.replace("cgiwifi", "cgi");
                            yo5 yo5VarI = yo5Var.I();
                            if (gq5.r(yo5VarI)) {
                                m(strReplace, new StringBuilder(), yo5VarI, context, true);
                            }
                        }
                    } else if (str2.contains("cgi")) {
                        if (sb != null) {
                            if (sb.indexOf(",") != -1) {
                                return;
                            }
                        }
                        if ("4".equals(yo5Var.A())) {
                            return;
                        }
                    }
                    yo5 yo5VarC = c(str2, sb, false);
                    if (gq5.r(yo5VarC) && yo5VarC.toStr().equals(yo5Var.toStr(3))) {
                        return;
                    }
                    this.b = gq5.B();
                    mp5$a mp5_a = new mp5$a();
                    mp5_a.b(yo5Var);
                    mp5_a.c(TextUtils.isEmpty(sb) ? null : sb.toString());
                    if (this.a.containsKey(str2)) {
                        ((ArrayList) this.a.get(str2)).add(mp5_a);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(mp5_a);
                        this.a.put(str2, arrayList);
                    }
                    if (z) {
                        try {
                            l(str2, yo5Var, sb, context);
                        } catch (Throwable th) {
                            xp5.h(th, "Cache", "add");
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            xp5.h(th2, "Cache", "add");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o(yo5 yo5Var, boolean z) {
        if (r(z)) {
            return yo5Var == 0 || wp5.f(yo5Var.getTime()) || z;
        }
        return false;
    }

    public final boolean r(boolean z) {
        if (wp5.r() || z) {
            return this.f || wp5.t() || z;
        }
        return false;
    }

    public final void t(Context context) {
        try {
            v();
            w(context);
            this.c = false;
            this.h = null;
            this.k = 0L;
        } catch (Throwable th) {
            xp5.h(th, "Cache", "destroy part");
        }
    }

    public final boolean u() {
        long jB = gq5.B();
        long j = this.b;
        long j2 = jB - j;
        if (j == 0) {
            return false;
        }
        return this.a.size() > 360 || j2 > 172800000;
    }

    public final void v() {
        this.b = 0L;
        if (!this.a.isEmpty()) {
            this.a.clear();
        }
        this.c = false;
    }

    public final void w(Context context) {
        if (context == null) {
            return;
        }
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = null;
        try {
            sQLiteDatabaseOpenOrCreateDatabase = context.openOrCreateDatabase("hmdb", 0, null);
            if (!gq5.o(sQLiteDatabaseOpenOrCreateDatabase, "hist")) {
                if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    return;
                }
                sQLiteDatabaseOpenOrCreateDatabase.close();
                return;
            }
            try {
                sQLiteDatabaseOpenOrCreateDatabase.delete("hist" + this.d, "time<?", new String[]{String.valueOf(gq5.g() - 172800000)});
            } catch (Throwable th) {
                xp5.h(th, "DB", "clearHist");
                String message = th.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    message.contains("no such table");
                }
            }
            if (sQLiteDatabaseOpenOrCreateDatabase == null || !sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
            }
        } catch (Throwable th2) {
            try {
                xp5.h(th2, "DB", "clearHist p2");
            } finally {
                if (sQLiteDatabaseOpenOrCreateDatabase != null && sQLiteDatabaseOpenOrCreateDatabase.isOpen()) {
                    sQLiteDatabaseOpenOrCreateDatabase.close();
                }
            }
        }
    }
}
