package cn.jiguang.as;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.au.d;
import cn.jiguang.av.c;
import cn.jiguang.av.i;
import cn.jiguang.av.l;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static Bundle a;
    private static long b;
    private static HashMap<Integer, String> i = new HashMap<>();
    private static List<String> j = new ArrayList();
    private Context c;
    private AtomicBoolean d;
    private AtomicBoolean e;
    private final ConcurrentLinkedQueue<Bundle> f;
    private final AtomicInteger g;
    private final Runnable h;

    private a() {
        this.d = new AtomicBoolean(true);
        this.e = new AtomicBoolean(false);
        this.f = new ConcurrentLinkedQueue<>();
        this.g = new AtomicInteger(0);
        this.h = new a$1(this);
        Context contextA = c.a();
        this.c = contextA;
        this.d.set(((Boolean) cn.jiguang.e.b.a(contextA, cn.jiguang.e.a.Y())).booleanValue());
        f.c("ExceptionStatsManager", "default exception_switch=" + this.d.get());
    }

    private void a(List<Bundle> list) {
        JSONObject jSONObjectA;
        if (this.c == null || list == null || list.isEmpty()) {
            return;
        }
        try {
            JSONObject jSONObjectA2 = i.a("e_s.catch");
            if (jSONObjectA2 == null) {
                jSONObjectA2 = new JSONObject();
            }
            for (Bundle bundle : list) {
                if (bundle != null) {
                    JSONArray jSONArrayOptJSONArray = jSONObjectA2.optJSONArray(JThirdPlatFormInterface.KEY_DATA);
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    String string = bundle.getString(JThirdPlatFormInterface.EXCEPTION_TYPE);
                    if (!TextUtils.isEmpty(string) && (!string.equals(WakedResultReceiver.CONTEXT_KEY) || !b(bundle))) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= jSONArrayOptJSONArray.length()) {
                                jSONObjectA = a((JSONObject) null, bundle);
                                break;
                            }
                            JSONObject jSONObject = (JSONObject) jSONArrayOptJSONArray.get(i2);
                            if (jSONObject != null) {
                                String strOptString = jSONObject.optString(JThirdPlatFormInterface.EXCEPTION_TYPE);
                                if (!TextUtils.isEmpty(strOptString) && strOptString.equals(string)) {
                                    if (WakedResultReceiver.CONTEXT_KEY.equals(string) && jSONObject.has(JThirdPlatFormInterface.KEY_EXTRA)) {
                                        String string2 = bundle.getString(JThirdPlatFormInterface.KEY_EXTRA);
                                        String string3 = jSONObject.getString(JThirdPlatFormInterface.KEY_EXTRA);
                                        if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3) && string3.equals(string2)) {
                                            jSONObjectA = a(jSONObject, bundle);
                                        }
                                    } else {
                                        jSONObjectA = a(jSONObject, bundle);
                                    }
                                    jSONArrayOptJSONArray.remove(i2);
                                    break;
                                }
                            }
                            i2++;
                        }
                        jSONArrayOptJSONArray.put(jSONObjectA);
                        jSONObjectA2.put(JThirdPlatFormInterface.KEY_DATA, jSONArrayOptJSONArray);
                    }
                }
            }
            i.a("e_s.catch", jSONObjectA2);
            f.c("ExceptionStatsManager", "saveData success, cache=" + jSONObjectA2);
        } catch (Throwable unused) {
        }
    }

    private static ArrayList<JSONArray> b(JSONArray jSONArray) {
        StringBuilder sb;
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList<JSONArray> arrayList = new ArrayList<>();
                int i2 = 0;
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                        int length = jSONObjectOptJSONObject.toString().getBytes("UTF-8").length;
                        i2 += length;
                        if (i2 > 102400) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            jSONArray2 = new JSONArray();
                            jSONArray2.put(jSONObjectOptJSONObject);
                            i2 = length;
                        } else {
                            jSONArray2.put(jSONObjectOptJSONObject);
                        }
                    }
                }
                if (jSONArray2.length() > 0) {
                    arrayList.add(jSONArray2);
                }
                return arrayList;
            } catch (UnsupportedEncodingException e) {
                e = e;
                sb = new StringBuilder("partition exception:");
                sb.append(e.getMessage());
                f.i("ExceptionStatsManager", sb.toString());
                return null;
            } catch (Throwable th) {
                e = th;
                sb = new StringBuilder("partition throwable:");
                sb.append(e.getMessage());
                f.i("ExceptionStatsManager", sb.toString());
                return null;
            }
        }
        return null;
    }

    private Bundle c(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString(JThirdPlatFormInterface.KEY_EXTRA, bundle.getString(JThirdPlatFormInterface.KEY_EXTRA));
        bundle2.putString(JThirdPlatFormInterface.EXCEPTION_TYPE, bundle.getString(JThirdPlatFormInterface.EXCEPTION_TYPE));
        bundle2.putString(JThirdPlatFormInterface.KEY_CODE, bundle.getString(JThirdPlatFormInterface.KEY_CODE));
        return bundle2;
    }

    private boolean d() {
        return Math.abs(System.currentTimeMillis() - ((Long) cn.jiguang.e.b.a(this.c, cn.jiguang.e.a.an())).longValue()) >= JConstants.HOUR;
    }

    public static /* synthetic */ Context e(a aVar) {
        return aVar.c;
    }

    public static /* synthetic */ boolean f(a aVar) {
        return aVar.d();
    }

    public static /* synthetic */ ConcurrentLinkedQueue c(a aVar) {
        return aVar.f;
    }

    private void c() {
        d.a("FUTURE_TASK", new a$2(this));
    }

    private void d(Bundle bundle) {
        a = c(bundle);
        b = System.currentTimeMillis();
    }

    public static /* synthetic */ AtomicInteger d(a aVar) {
        return aVar.g;
    }

    public /* synthetic */ a(a$1 a_1) {
        this();
    }

    public void b() {
        boolean z = this.d.get();
        f.c("ExceptionStatsManager", "startReport exception_switch=" + z);
        if (z) {
            d.a("DELAY_TASK", new a$3(this));
        }
    }

    public void b(int i2) {
        a(i2 + "", "3");
    }

    public static /* synthetic */ void b(a aVar) {
        aVar.c();
    }

    private boolean b(Bundle bundle) {
        if (a == null) {
            d(bundle);
            return false;
        }
        Bundle bundleC = c(bundle);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (a(a, bundleC) && jCurrentTimeMillis - b < 300) {
            return true;
        }
        d(bundle);
        return false;
    }

    public static /* synthetic */ ArrayList a(JSONArray jSONArray) {
        return b(jSONArray);
    }

    public static /* synthetic */ AtomicBoolean a(a aVar) {
        return aVar.e;
    }

    private JSONObject a(JSONObject jSONObject, Bundle bundle) {
        JSONObject jSONObject2;
        String string;
        if (jSONObject == null) {
            try {
                jSONObject2 = new JSONObject();
            } catch (Throwable unused) {
                return jSONObject;
            }
        } else {
            jSONObject2 = jSONObject;
        }
        try {
            if (TextUtils.isEmpty(bundle.getString(JThirdPlatFormInterface.KEY_CODE))) {
                return jSONObject2;
            }
            String string2 = bundle.getString(JThirdPlatFormInterface.KEY_CODE);
            if (jSONObject2.has("result")) {
                String[] strArrSplit = jSONObject2.optString("result").split("&");
                StringBuilder sb = new StringBuilder();
                boolean z = false;
                for (int i2 = 0; i2 < strArrSplit.length; i2++) {
                    String[] strArrSplit2 = strArrSplit[i2].split("_");
                    String str = strArrSplit2[0];
                    int iIntValue = Integer.valueOf(strArrSplit2[1]).intValue();
                    sb.append(str);
                    sb.append("_");
                    if (string2.equals(str)) {
                        sb.append(iIntValue + 1);
                        z = true;
                    } else {
                        sb.append(iIntValue);
                    }
                    if (i2 != strArrSplit.length - 1) {
                        sb.append("&");
                    }
                }
                if (!z) {
                    sb.append("&");
                    sb.append(string2);
                    sb.append("_1");
                }
                string = sb.toString();
            } else {
                string = string2 + "_1";
            }
            jSONObject2.put("result", string);
            jSONObject2.put(JThirdPlatFormInterface.EXCEPTION_TYPE, bundle.getString(JThirdPlatFormInterface.EXCEPTION_TYPE));
            jSONObject2.put(JThirdPlatFormInterface.KEY_EXTRA, new JSONObject(bundle.getString(JThirdPlatFormInterface.KEY_EXTRA)));
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject2;
        }
    }

    public void a(int i2) {
        a(i2 + "", WakedResultReceiver.WAKE_TYPE_KEY);
    }

    public void a(Bundle bundle) {
        l lVarA;
        Runnable runnable;
        long j2;
        if (this.d.get() && bundle != null && this.f.offer(bundle)) {
            if (this.g.incrementAndGet() >= 50) {
                lVarA = l.a();
                runnable = this.h;
                j2 = 0;
            } else {
                lVarA = l.a();
                runnable = this.h;
                j2 = 500;
            }
            lVarA.a("exception_stats_save", runnable, j2);
        }
    }

    public static /* synthetic */ void a(a aVar, List list) {
        aVar.a((List<Bundle>) list);
    }

    public void a(String str, String str2) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(JThirdPlatFormInterface.KEY_CODE, str);
            bundle.putString(JThirdPlatFormInterface.EXCEPTION_TYPE, str2);
            a(bundle);
        } catch (Throwable unused) {
        }
    }

    public static a a() {
        return a$a.a();
    }

    public void a(boolean z) {
        this.d.set(z);
        f.c("ExceptionStatsManager", "updateSwitchState exception_switch=" + this.d.get() + " origin switchState=" + z);
    }

    private boolean a(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle == null || bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!(obj2 instanceof Bundle) || !a((Bundle) obj, (Bundle) obj2)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }
}
