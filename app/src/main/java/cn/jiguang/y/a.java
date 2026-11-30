package cn.jiguang.y;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.analytics.page.PushSA;
import cn.jiguang.internal.JConstants;
import cn.jiguang.v.l$b;
import com.bluetrum.devicemanager.cmd.Command;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private long a;
    private Map<String, LinkedHashSet<String>> b;

    private a() {
        this.b = new HashMap();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "normal";
        }
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1736429515:
                if (str.equals("scenarios_state")) {
                    b = 0;
                }
                break;
            case -1245458676:
                if (str.equals(PushSA.REPORT_ACTIVE_LAUNCH)) {
                    b = 1;
                }
                break;
            case -1177318867:
                if (str.equals("account")) {
                    b = 2;
                }
                break;
            case -1159353307:
                if (str.equals("scenarios_msg")) {
                    b = 3;
                }
                break;
            case -1091230153:
                if (str.equals("android_awake_target2")) {
                    b = 4;
                }
                break;
            case -1051289244:
                if (str.equals("active_user")) {
                    b = 5;
                }
                break;
            case -1039745817:
                if (str.equals("normal")) {
                    b = 6;
                }
                break;
            case -820729752:
                if (str.equals(PushSA.REPORT_ACTIVE_TERMINATE)) {
                    b = 7;
                }
                break;
            case -693746763:
                if (str.equals("android_awake")) {
                    b = 8;
                }
                break;
            case -295020531:
                if (str.equals("android_notification_state")) {
                    b = 9;
                }
                break;
            case -31313123:
                if (str.equals("android_awake2")) {
                    b = 10;
                }
                break;
            case 96275:
                if (str.equals("aa3")) {
                    b = Command.INFO_AUTO_ANSWER;
                }
                break;
            case 2986591:
                if (str.equals("aat3")) {
                    b = 12;
                }
                break;
            case 93223301:
                if (str.equals("awake")) {
                    b = Command.INFO_IS_TWS;
                }
                break;
            case 856687809:
                if (str.equals("sc_status")) {
                    b = 14;
                }
                break;
            case 907150721:
                if (str.equals("detach_account")) {
                    b = 15;
                }
                break;
            case 1350272347:
                if (str.equals("android_awake_target")) {
                    b = Command.INFO_FW_CHECKSUM;
                }
                break;
            case 1973539834:
                if (str.equals("identify_account")) {
                    b = 17;
                }
                break;
        }
        switch (b) {
            case 0:
                return "scenarios_state";
            case 1:
            case 5:
            case 7:
                return "active_user";
            case 2:
            case 15:
            case 17:
                return "account";
            case 3:
                return "scenarios_msg";
            case 4:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 16:
                return "awake";
            case 6:
                return "normal";
            case 9:
                return "android_notification_state";
            case 14:
                return "sc_status";
            default:
                return !this.b.containsKey(str) ? "normal" : str;
        }
    }

    public Set<String> b(Set<String> set) {
        if (set != null && !set.isEmpty()) {
            Iterator<String> it = set.iterator();
            LinkedHashSet<String> linkedHashSet = null;
            while (it.hasNext()) {
                LinkedHashSet<String> linkedHashSet2 = this.b.get(a(it.next()));
                if (linkedHashSet2 != null && !linkedHashSet2.isEmpty()) {
                    if (linkedHashSet == null) {
                        linkedHashSet = linkedHashSet2;
                    } else {
                        linkedHashSet.retainAll(linkedHashSet2);
                    }
                    if (linkedHashSet.isEmpty()) {
                    }
                }
            }
            return linkedHashSet;
        }
        return this.b.get("normal");
    }

    public /* synthetic */ a(a$1 a_1) {
        this();
    }

    public a b(Context context) {
        try {
            long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.ai())).longValue();
            long j = this.a;
            if (j == 0 || j != jLongValue) {
                this.a = jLongValue;
                String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.ag());
                if (!TextUtils.isEmpty(str)) {
                    a(new JSONObject(str));
                }
            }
        } catch (Throwable unused) {
        }
        return this;
    }

    public static a b() {
        return a$a.a();
    }

    public Integer a() {
        return null;
    }

    public a a(Context context, boolean z) {
        boolean z2;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            b(context);
            long jLongValue = ((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aj())).longValue();
            if (jLongValue < 0) {
                jLongValue = JConstants.HOUR;
            } else if (jLongValue < JConstants.MIN) {
                jLongValue = 60000;
            }
            long j = 604800000;
            if (jLongValue <= 604800000) {
                j = jLongValue;
            }
            SimpleDateFormat simpleDateFormatA = cn.jiguang.av.e.a("yyyy-MM-dd HH:mm:ss");
            cn.jiguang.w.f.c("AddressGroupManager", "lastUpdateTime=" + simpleDateFormatA.format(new Date(this.a)) + " now=" + simpleDateFormatA.format(new Date(jCurrentTimeMillis)) + " expire=" + (j / 1000));
            long j2 = this.a;
            if (j2 == 0 || j2 + j < jCurrentTimeMillis) {
                cn.jiguang.w.f.c("AddressGroupManager", "cache invalid, fetch new urls");
                Map<String, LinkedHashSet<String>> map = this.b;
                boolean z3 = map == null || map.isEmpty();
                if (z3) {
                    cn.jiguang.w.f.c("AddressGroupManager", "cacheInvalid is true");
                    z2 = false;
                } else {
                    z2 = z;
                }
                if (!l$b.a(context, z2, jCurrentTimeMillis, this.a, j, "sis", new a$1(this, context))) {
                    cn.jiguang.w.f.c("AddressGroupManager", "fetch run");
                    f.a(context, z3);
                }
            }
            return this;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("AddressGroupManager", "refresh e" + th);
            return this;
        }
    }

    public String a(Set<String> set) {
        if (set != null) {
            try {
                if (!set.isEmpty()) {
                    Iterator<String> it = set.iterator();
                    String str = null;
                    while (it.hasNext()) {
                        String strA = a(it.next());
                        if (str == null) {
                            str = strA;
                        } else if (!str.equals(strA)) {
                            cn.jiguang.w.f.i("AddressGroupManager", "Report JSONArray belong more than one space, using normal-space");
                            return "normal";
                        }
                    }
                    return str;
                }
            } catch (Throwable unused) {
            }
        }
        return "normal";
    }

    public void a(Context context) {
        f.a(context, false);
    }

    public void a(Context context, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("sis_ips");
        long j = JConstants.HOUR;
        try {
            long j2 = jSONObject.getLong("ttl");
            if (j2 >= 0) {
                j = j2;
            }
        } catch (JSONException unused) {
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ips");
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ah().a(jSONArrayOptJSONArray.toString()), cn.jiguang.e.a.aj().a(Long.valueOf(j * 1000)), cn.jiguang.e.a.ai().a(Long.valueOf(System.currentTimeMillis())), cn.jiguang.e.a.ag().a(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.toString() : "")});
        a(jSONObjectOptJSONObject);
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        try {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if (jSONArrayOptJSONArray != null) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        linkedHashSet.add(jSONArrayOptJSONArray.getString(i));
                    }
                }
                map.put(next, linkedHashSet);
            }
            if (map.isEmpty()) {
                return;
            }
            this.b = map;
        } catch (JSONException unused) {
        }
    }
}
