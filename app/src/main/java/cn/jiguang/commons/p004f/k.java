package cn.jiguang.commons.p004f;

import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.w.a;
import com.amap.api.services.core.AMapException;
import defpackage.wt3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k {
    private final HashMap a;
    private final HashMap c;

    private k() {
        this.a = new HashMap();
        this.c = new HashMap();
        c();
        d();
    }

    private void c() {
        a(1502, 2000, AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE, 1000);
        a(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, 2001, 3001, 1001);
        a(AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR, 2001, 3001, 1001);
        a(1104, 2001, 3001, 1001);
        a(1112, 2001, 3001, 1001);
        a(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT, 2001, 3001, 1001);
        a(1110, 2001, 3001, 1001);
        a(1108, 2001, 3001, 1001);
        a(1109, 2001, 3001, 1001);
        a(1013, 3003);
        a(1014, wt3.ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED);
        a(1015, 3007);
        a(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS, 3008);
        a(1017, 3005, wt3.ERROR_CODE_IO_NO_PERMISSION);
        a(AMapException.CODE_AMAP_USERKEY_PLAT_NOMATCH, wt3.ERROR_CODE_IO_FILE_NOT_FOUND, 3006);
        a(1010, 2009, 3009, AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
        a(1505, 2003, 3010, 1012);
        a(1608, AMapException.CODE_AMAP_INVALID_USER_IP, 2010, 3011);
        a(1601, wt3.ERROR_CODE_IO_BAD_HTTP_STATUS, 3012, AMapException.CODE_AMAP_INVALID_USER_DOMAIN);
        a(1501, AMapException.CODE_AMAP_INVALID_USER_SCODE, 2011, 3013);
        a(wt3.ERROR_CODE_IO_BAD_HTTP_STATUS, wt3.ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED, 3014, 1003);
        a(1012, 2008, 3015);
        a(wt3.ERROR_CODE_IO_FILE_NOT_FOUND, 3016, 1010, 2012);
        a(AMapException.CODE_AMAP_CLIENT_USERID_ILLEGAL, 3017, 2013);
        a(2400, 1014);
    }

    private void d() {
        try {
            ac acVarA = ac.a();
            i iVarD = i.d();
            String strA = acVarA.a("user_disable_config", "");
            String strA2 = acVarA.a("user_enable_config", "");
            if (TextUtils.isEmpty(strA) && TextUtils.isEmpty(strA2)) {
                a.a("UserConfigManager", "restoreUserConfigFromSp: no saved config, init default");
                i.d().e();
                return;
            }
            if (!strA.isEmpty()) {
                try {
                    JSONArray jSONArray = new JSONArray(strA);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        int i2 = jSONArray.getInt(i);
                        iVarD.e(Integer.valueOf(i2));
                        iVarD.a(Integer.valueOf(i2));
                    }
                } catch (JSONException e) {
                    a.c("UserConfigManager", "convertStringToList disable failed: " + e.getMessage());
                }
            }
            if (!strA2.isEmpty()) {
                try {
                    JSONArray jSONArray2 = new JSONArray(strA2);
                    for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                        int i4 = jSONArray2.getInt(i3);
                        iVarD.d(Integer.valueOf(i4));
                        iVarD.c(Integer.valueOf(i4));
                    }
                } catch (JSONException e2) {
                    a.c("UserConfigManager", "convertStringToList enable failed: " + e2.getMessage());
                }
            }
            a.a("UserConfigManager", "restoreUserConfigFromSp completed - enable: " + iVarD.c() + ", disable: " + iVarD.a());
        } catch (Throwable th) {
            a.c("UserConfigManager", "restoreUserConfigFromSp failed: " + th.getMessage());
        }
    }

    private void e() {
        try {
            ac acVarA = ac.a();
            HashSet hashSetA = i.d().a();
            HashSet hashSetC = i.d().c();
            if (!hashSetA.isEmpty()) {
                acVarA.c("user_disable_config", a(hashSetA));
            }
            if (!hashSetC.isEmpty()) {
                acVarA.c("user_enable_config", a(hashSetC));
            }
            a.a("UserConfigManager", "update a- disable=" + hashSetA);
            a.a("UserConfigManager", "update a- enable=" + hashSetC);
        } catch (Throwable th) {
            a.c("UserConfigManager", "saveUserConfigToSp failed: " + th.getMessage());
        }
    }

    public boolean a(int i) {
        try {
            HashSet<Integer> hashSet = (HashSet) this.a.get(Integer.valueOf(i));
            if (hashSet == null || hashSet.isEmpty()) {
                return true;
            }
            Boolean bool = (Boolean) this.c.get(Integer.valueOf(i));
            if (bool != null) {
                return bool.booleanValue();
            }
            HashSet hashSetC = i.d().c();
            i iVarD = i.d();
            boolean z = iVarD.e;
            boolean z2 = iVarD.f;
            boolean z3 = iVarD.g;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            for (Integer num : hashSet) {
                if (num.intValue() >= 1000 && num.intValue() <= 1999) {
                    z4 = true;
                } else if (num.intValue() >= 2000 && num.intValue() <= 2999) {
                    z5 = true;
                } else if (num.intValue() >= 3000 && num.intValue() <= 3999) {
                    z6 = true;
                }
                if (hashSetC.contains(num)) {
                    z7 = true;
                }
            }
            boolean z8 = (z4 && z) || (z5 && z2) || (z6 && z3);
            int i2 = (z4 ? 1 : 0) + (z5 ? 1 : 0) + (z6 ? 1 : 0);
            if (i == 2400) {
                if (!z8) {
                    z7 = true;
                }
                this.c.put(Integer.valueOf(i), Boolean.valueOf(z7));
                return z7;
            }
            if (i2 == 1) {
                if (z6) {
                    if (z || z2) {
                        this.c.put(Integer.valueOf(i), Boolean.TRUE);
                        return true;
                    }
                } else if (z5) {
                    if (z || z3) {
                        this.c.put(Integer.valueOf(i), Boolean.TRUE);
                        return true;
                    }
                } else if (z4 && (z2 || z3)) {
                    this.c.put(Integer.valueOf(i), Boolean.TRUE);
                    return true;
                }
                if (z7) {
                    this.c.put(Integer.valueOf(i), Boolean.TRUE);
                    return true;
                }
            } else if (i2 == 2) {
                if (z5 && z6) {
                    if (z) {
                        this.c.put(Integer.valueOf(i), Boolean.TRUE);
                        return true;
                    }
                } else if (z4 && z6) {
                    if (z2) {
                        this.c.put(Integer.valueOf(i), Boolean.TRUE);
                        return true;
                    }
                } else if (z4 && z5 && z3) {
                    this.c.put(Integer.valueOf(i), Boolean.TRUE);
                    return true;
                }
                if (z7) {
                    this.c.put(Integer.valueOf(i), Boolean.TRUE);
                    return true;
                }
            }
            if (z7) {
                this.c.put(Integer.valueOf(i), Boolean.TRUE);
                return true;
            }
            HashMap map = this.c;
            if (!z8) {
                map.put(Integer.valueOf(i), Boolean.TRUE);
                return true;
            }
            map.put(Integer.valueOf(i), Boolean.FALSE);
            a.a("UserConfigManager", "scd:" + i + " disabled,typeCount=" + i2 + " hasP=" + z4 + " hasO=" + z5 + " hasV=" + z6 + " jpush=" + z + " joper=" + z2 + " jver=" + z3 + " ip=" + z8 + " ec=" + z7 + " mapped=" + hashSet + " enableSet=" + hashSetC);
            return false;
        } catch (Throwable th) {
            a.c("UserConfigManager", "check fail id=" + i + " e=" + th.getMessage());
            this.c.put(Integer.valueOf(i), Boolean.TRUE);
            return true;
        }
    }

    public /* synthetic */ k(k$a k_a) {
        this();
    }

    public synchronized void d(Bundle bundle) {
        String str;
        if (bundle != null) {
            try {
                if (bundle.size() != 0) {
                    if (bundle.containsKey("DISABLE_DATA") || bundle.containsKey("ENABLE_DATA")) {
                        ArrayList arrayListA = a(bundle);
                        ArrayList arrayListC = c(bundle);
                        a.a("UserConfigManager", "updateUserConfig input - disable: " + arrayListA + ", enable: " + arrayListC);
                        this.c.clear();
                        if (a(arrayListA, arrayListC)) {
                            e();
                            str = "updateUserConfig completed with changes";
                        } else {
                            str = "updateUserConfig completed without changes";
                        }
                        a.a("UserConfigManager", str);
                    }
                    return;
                }
            } catch (Throwable th) {
                a.c("UserConfigManager", "updateUserConfig failed: " + th.getMessage());
            }
        }
        a.a("UserConfigManager", "updateUserConfig: bundle is null or empty");
    }

    private ArrayList c(Bundle bundle) {
        ArrayList arrayList = (ArrayList) bundle.getSerializable("ENABLE_DATA");
        return arrayList != null ? arrayList : new ArrayList();
    }

    private String a(HashSet hashSet) {
        if (hashSet != null && !hashSet.isEmpty()) {
            try {
                JSONArray jSONArray = new JSONArray();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    jSONArray.put((Integer) it.next());
                }
                return jSONArray.toString();
            } catch (Throwable th) {
                a.c("UserConfigManager", "convertListToString failed: " + th.getMessage());
            }
        }
        return "[]";
    }

    private ArrayList a(Bundle bundle) {
        ArrayList arrayList = (ArrayList) bundle.getSerializable("DISABLE_DATA");
        return arrayList != null ? arrayList : new ArrayList();
    }

    private void a(int i, int... iArr) {
        HashSet hashSet = new HashSet();
        for (int i2 : iArr) {
            hashSet.add(Integer.valueOf(i2));
        }
        this.a.put(Integer.valueOf(i), hashSet);
    }

    public static k a() {
        return k$b.a();
    }

    private boolean a(ArrayList arrayList, ArrayList arrayList2) {
        boolean z;
        i iVarD = i.d();
        int i = 0;
        if (arrayList.isEmpty()) {
            z = false;
        } else {
            int size = arrayList.size();
            z = false;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                Integer num = (Integer) obj;
                if (iVarD.a(num.intValue())) {
                    boolean zE = iVarD.e(num);
                    boolean zA = iVarD.a(num);
                    if (zE || zA) {
                        z = true;
                    }
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                Integer num2 = (Integer) obj2;
                if (iVarD.a(num2.intValue())) {
                    boolean zD = iVarD.d(num2);
                    boolean zC = iVarD.c(num2);
                    if (zD || zC) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }
}
