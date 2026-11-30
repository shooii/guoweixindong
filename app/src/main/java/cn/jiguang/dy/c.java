package cn.jiguang.dy;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.u.f;
import cn.jiguang.u.g;
import cn.jiguang.u.j;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private Boolean a;
    private Boolean b;
    private Boolean c;
    private SharedPreferences d;
    private boolean e;

    private c() {
        this.c = Boolean.TRUE;
        try {
            this.c = FileLocker.fileLock;
        } catch (Throwable unused) {
            cn.jiguang.t.b.e("PluginAnalytics", "FileLocker not exist");
        }
    }

    private void a(Context context, cn.jiguang.r.b bVar, int i) {
        if (context == null) {
            return;
        }
        try {
            if (i == 0 && bVar == null) {
                cn.jiguang.t.b.e("PluginAnalytics", "save event info is null");
                return;
            }
            if (i == 1) {
                if (this.e) {
                    cn.jiguang.t.b.b("PluginAnalytics", "first need not report");
                    return;
                } else {
                    if (c(context)) {
                        g(context);
                        return;
                    }
                    return;
                }
            }
            synchronized (this.c) {
                try {
                    List<cn.jiguang.r.b> listH = h(context);
                    if (listH == null) {
                        listH = new ArrayList<>();
                    }
                    cn.jiguang.t.b.b("PluginAnalytics", "will save event info:" + bVar.e());
                    if (listH.contains(bVar)) {
                        cn.jiguang.r.b bVar2 = listH.get(listH.indexOf(bVar));
                        bVar2.a(bVar);
                        cn.jiguang.t.b.b("PluginAnalytics", "just update,need not add:" + bVar2.e());
                    } else {
                        listH.add(bVar);
                    }
                    if (listH.size() >= 200) {
                        listH.remove(0);
                    }
                    a(context, listH);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.t.b.e("PluginAnalytics", "saveAction failed:" + th2.getMessage());
        }
    }

    private boolean d(Context context) {
        c(context, g.b(context));
        boolean z = f(context).getBoolean("plugin_report_switch", false);
        if (z) {
            return z;
        }
        Boolean bool = this.a;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(f(context).getBoolean("need_report", false));
        this.a = boolValueOf;
        return boolValueOf.booleanValue();
    }

    private boolean e(Context context) {
        boolean z = f(context).getBoolean("plugin_multi_switch", false);
        if (z) {
            return z;
        }
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(f(context).getBoolean("multi_process", false));
        this.b = boolValueOf;
        return boolValueOf.booleanValue();
    }

    private SharedPreferences f(Context context) {
        SharedPreferences sharedPreferences = this.d;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("cn.jiguang.prefs", 0);
        this.d = sharedPreferences2;
        return sharedPreferences2;
    }

    private void g(Context context) {
        String str;
        String str2;
        try {
            cn.jiguang.t.b.b("PluginAnalytics", "[reportNow]:" + System.currentTimeMillis());
            File file = new File(cn.jiguang.u.c.a(context), "dy_analysis");
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    for (File file2 : fileArrListFiles) {
                        try {
                            if (!file2.getName().endsWith(".tmp")) {
                                cn.jiguang.t.b.b("PluginAnalytics", "read event from file:" + file2.getAbsolutePath());
                                String strA = cn.jiguang.u.c.a(file2);
                                if (!TextUtils.isEmpty(strA)) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("itime", System.currentTimeMillis());
                                    jSONObject.put("type", "sdk_stat");
                                    jSONObject.put("events", new JSONArray(strA));
                                    f.a(context, JConstants.SDK_TYPE, 14, null, null, jSONObject.toString());
                                    cn.jiguang.u.c.a(file2, "");
                                }
                            }
                        } catch (Throwable th) {
                            cn.jiguang.t.b.b("PluginAnalytics", "report file failed:" + th.getMessage());
                        }
                    }
                    synchronized (this.c) {
                        try {
                            for (File file3 : fileArrListFiles) {
                                try {
                                    String name = file3.getName();
                                    if (name.endsWith(".tmp")) {
                                        file3.renameTo(new File(file3.getParentFile(), name.substring(0, name.length() - 4)));
                                    }
                                } catch (Throwable th2) {
                                    cn.jiguang.t.b.b("PluginAnalytics", "report file failed:" + th2.getMessage());
                                }
                            }
                            b(context);
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    return;
                }
                str = "PluginAnalytics";
                str2 = "not found child event file to report";
            } else {
                str = "PluginAnalytics";
                str2 = "no event file to report";
            }
            cn.jiguang.t.b.b(str, str2);
        } catch (Throwable th4) {
            cn.jiguang.t.b.g("PluginAnalytics", "report analysis error:" + th4.getMessage());
        }
    }

    private List<cn.jiguang.r.b> h(Context context) {
        ArrayList arrayList = null;
        try {
            cn.jiguang.t.b.b("PluginAnalytics", "loadObjects start");
            String strA = cn.jiguang.u.c.a(context, (!c(context) || this.e) ? i(context) : i(context) + ".tmp");
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                try {
                    JSONArray jSONArray = new JSONArray(strA);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                        cn.jiguang.r.b bVar = new cn.jiguang.r.b();
                        bVar.a(jSONObject);
                        arrayList2.add(bVar);
                    }
                } catch (Throwable th) {
                    th = th;
                    arrayList = arrayList2;
                }
            } catch (Throwable unused) {
                cn.jiguang.u.c.a(context, i(context), "");
            }
            return arrayList2;
        } catch (Throwable th2) {
            th = th2;
        }
        cn.jiguang.t.b.e("PluginAnalytics", "[loadObjects] failed:" + th.getMessage());
        cn.jiguang.u.c.a(context, i(context), "");
        return arrayList;
    }

    private String i(Context context) {
        String strD = j.d(g.a(context));
        if (TextUtils.isEmpty(strD)) {
            return "dy_analysis" + File.separator + Process.myPid();
        }
        return "dy_analysis" + File.separator + strD;
    }

    public void b(Context context, boolean z) {
        cn.jiguang.t.b.b("PluginAnalytics", "[setMultiProcessOpen] enable:" + z);
        this.b = Boolean.valueOf(z);
        f(context).edit().putBoolean("multi_process", z).apply();
    }

    public boolean c(Context context) {
        long j = f(context).getLong("plugin_report_time_", 0L);
        boolean z = j <= 0 || System.currentTimeMillis() > f(context).getLong("plugin_report_interval_", JConstants.DAY) + j;
        if (!z) {
            cn.jiguang.t.b.b("PluginAnalytics", "no need report, last is " + cn.jiguang.u.b.a(j));
        }
        return z;
    }

    public /* synthetic */ c(c$1 c_1) {
        this();
    }

    public void b(Context context) {
        f(context).edit().putLong("plugin_report_time_", System.currentTimeMillis()).apply();
    }

    private boolean c(Context context, boolean z) {
        boolean z2 = f(context).getBoolean("first_" + z, true);
        if (z2) {
            this.e = true;
            f(context).edit().putBoolean("first_" + z, false).apply();
        }
        return z2;
    }

    public void a(Context context) {
        try {
            cn.jiguang.t.b.b("PluginAnalytics", "will [report]");
            if (d(context)) {
                a(context, null, 1);
            } else {
                cn.jiguang.t.b.b("PluginAnalytics", "need not report");
            }
        } catch (Throwable th) {
            cn.jiguang.t.b.b("PluginAnalytics", "[report] failed:" + th.getMessage());
        }
    }

    public void a(Context context, int i, int i2, cn.jiguang.r.a aVar, int i3, String str) {
        String str2;
        int i4;
        try {
            if (d(context)) {
                String strA = cn.jiguang.q.a.a(i, 4);
                if (TextUtils.isEmpty(strA)) {
                    i4 = Integer.MAX_VALUE;
                } else {
                    try {
                        i4 = Integer.parseInt(strA);
                    } catch (Throwable unused) {
                        i4 = Integer.MAX_VALUE;
                    }
                }
                if (i2 > i4 || aVar.k / 1000 != 1) {
                    if (aVar != null) {
                        cn.jiguang.r.b bVar = new cn.jiguang.r.b(context, aVar, i, i2);
                        if (bVar.b() && !e(context)) {
                            str2 = "need not save event in sub process:" + bVar.f();
                        }
                        if (i3 == 0) {
                            bVar.c();
                        } else if (i3 == 1) {
                            bVar.d();
                        } else if (i3 == 2) {
                            bVar.a(str);
                        }
                        a(context, bVar, 0);
                        return;
                    }
                    return;
                }
                str2 = "no plugin ,need not save event";
            } else {
                str2 = "need not save event";
            }
            cn.jiguang.t.b.b("PluginAnalytics", str2);
        } catch (Throwable th) {
            cn.jiguang.t.b.b("PluginAnalytics", "onEvent:" + th.getMessage());
        }
    }

    public static c a() {
        return c$a.a();
    }

    private void a(Context context, List<cn.jiguang.r.b> list) {
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < list.size(); i++) {
                jSONArray.put(new JSONObject(list.get(i).e()));
            }
            cn.jiguang.u.c.a(context, (!c(context) || this.e) ? i(context) : i(context) + ".tmp", jSONArray.toString());
            cn.jiguang.t.b.b("PluginAnalytics", "saveObjects finished");
        } catch (Throwable th) {
            cn.jiguang.t.b.e("PluginAnalytics", "[saveObjects] failed:" + th.getMessage());
        }
    }

    public void a(Context context, boolean z) {
        cn.jiguang.t.b.b("PluginAnalytics", "[setNeedReport] enable:" + z);
        this.a = Boolean.valueOf(z);
        f(context).edit().putBoolean("need_report", z).apply();
    }
}
