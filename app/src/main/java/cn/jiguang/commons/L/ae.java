package cn.jiguang.commons.L;

import android.os.Build$VERSION;
import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import defpackage.wt3;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ae {
    private static TelephonyManager a;

    public static String a(int i) {
        TelephonyManager telephonyManagerA = a("imei", true);
        if (telephonyManagerA == null) {
            return "";
        }
        try {
            String imei = telephonyManagerA.getImei(i);
            if (TextUtils.isEmpty(imei)) {
                cn.jiguang.commons.w.a.f("TelephonyUtils", "imei:empty:slot" + i + ":api26_getImei");
            } else {
                cn.jiguang.commons.w.a.a("TelephonyUtils", "imei:success:slot" + i + ":api26_getImei");
            }
            return imei != null ? imei : "";
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("TelephonyUtils", "imei:err:slot" + i + ":" + e.getMessage());
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    public static String c(int i) {
        StringBuilder sb;
        String message;
        ?? r4;
        String str;
        String str2;
        String str3;
        StringBuilder sb2;
        String str4;
        TelephonyManager telephonyManagerA = a("imsi", true);
        if (telephonyManagerA == 0) {
            return "";
        }
        try {
            try {
                try {
                    if (i == 0) {
                        String subscriberId = telephonyManagerA.getSubscriberId();
                        if (TextUtils.isEmpty(subscriberId)) {
                            str2 = "imsi:empty:slot" + i + ":api22_telephonyManager_getSubscriberId";
                            str3 = subscriberId;
                            cn.jiguang.commons.w.a.f("TelephonyUtils", str2);
                            str = str3;
                        } else {
                            sb2 = new StringBuilder("imsi:success:slot");
                            sb2.append(i);
                            sb2.append(":api22_telephonyManager_getSubscriberId");
                            str4 = subscriberId;
                            cn.jiguang.commons.w.a.a("TelephonyUtils", sb2.toString());
                            str = str4;
                        }
                    } else {
                        Object objA = x.a(telephonyManagerA, "getSubscriberId", new Object[]{Integer.valueOf(i)}, new Class[]{Integer.TYPE});
                        String str5 = objA instanceof String ? (String) objA : "";
                        if (TextUtils.isEmpty(str5)) {
                            str2 = "imsi:empty:slot" + i + ":api22_telephonyManager_getSubscriberId_slot";
                            str3 = "";
                            cn.jiguang.commons.w.a.f("TelephonyUtils", str2);
                            str = str3;
                        } else {
                            sb2 = new StringBuilder("imsi:success:slot");
                            sb2.append(i);
                            sb2.append(":api22_telephonyManager_getSubscriberId_slot");
                            str4 = str5;
                            cn.jiguang.commons.w.a.a("TelephonyUtils", sb2.toString());
                            str = str4;
                        }
                    }
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.c("TelephonyUtils", "imsi:err:slot" + i + ":" + e.getMessage());
                    return "";
                }
            } catch (SecurityException e2) {
                e = e2;
                telephonyManagerA = "";
                sb = new StringBuilder("imsi:telephonyManager:security:err:slot");
                sb.append(i);
                sb.append(":");
                message = e.getMessage();
                r4 = telephonyManagerA;
                sb.append(message);
                cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
                str = r4;
            } catch (Exception e3) {
                e = e3;
                telephonyManagerA = "";
                sb = new StringBuilder("imsi:telephonyManager:err:slot");
                sb.append(i);
                sb.append(":");
                message = e.getMessage();
                r4 = telephonyManagerA;
                sb.append(message);
                cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
                str = r4;
            }
        } catch (SecurityException e4) {
            e = e4;
            sb = new StringBuilder("imsi:telephonyManager:security:err:slot");
            sb.append(i);
            sb.append(":");
            message = e.getMessage();
            r4 = telephonyManagerA;
            sb.append(message);
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            str = r4;
        } catch (Exception e5) {
            e = e5;
            sb = new StringBuilder("imsi:telephonyManager:err:slot");
            sb.append(i);
            sb.append(":");
            message = e.getMessage();
            r4 = telephonyManagerA;
            sb.append(message);
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            str = r4;
        }
        if (TextUtils.isEmpty(str)) {
            cn.jiguang.commons.w.a.f("TelephonyUtils", "imsi:final:empty:slot" + i);
            return "";
        }
        cn.jiguang.commons.w.a.a("TelephonyUtils", "imsi:final:success:slot" + i + ":length:" + str.trim().length());
        return str;
    }

    private static String d(int i) {
        switch (i) {
            case 1:
            case 2:
            case 16:
                return "2G";
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return "3G";
            case 13:
            case 18:
                return "4G";
            case 19:
            default:
                return "Unknown";
            case 20:
                return "5G";
        }
    }

    private static String e(int i) {
        switch (i) {
            case 0:
                return "UNKNOWN";
            case 1:
            case 2:
            case 16:
                return "GSM";
            case 3:
            case 8:
            case 9:
            case 10:
            case 15:
            case 17:
                return "WCDMA";
            case 4:
            case 5:
            case 6:
            case 7:
            case 12:
            case 14:
                return "CDMA";
            case 11:
                return "IDEN";
            case 13:
            case 18:
                return "LTE";
            case 19:
            default:
                return "UNKNOWN_" + i;
            case 20:
                return "5G";
        }
    }

    public static String f() {
        try {
            String strD = d();
            if (a(strD)) {
                return strD;
            }
            cn.jiguang.commons.w.a.a("TelephonyUtils", "meid:invalid");
            return "";
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TelephonyUtils", "meid:err:" + e.getMessage());
            return "";
        }
    }

    public static String g() {
        StringBuilder sb;
        try {
            TelephonyManager telephonyManagerN = n();
            if (telephonyManagerN == null) {
                cn.jiguang.commons.w.a.f("TelephonyUtils", "tm:null");
                return "Unknown";
            }
            if (u.n()) {
                return d(telephonyManagerN.getNetworkType());
            }
            cn.jiguang.commons.w.a.f("TelephonyUtils", "perm:denied:read_phone");
            return "Unknown";
        } catch (SecurityException e) {
            e = e;
            sb = new StringBuilder("net:err:security:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            return "Unknown";
        } catch (Exception e2) {
            e = e2;
            sb = new StringBuilder("net:err:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            return "Unknown";
        }
    }

    public static List h() {
        StringBuilder sb;
        TelephonyManager telephonyManagerA;
        try {
            if (Build$VERSION.SDK_INT < 31 && (telephonyManagerA = a("ncell", false)) != null) {
                return (List) x.a(telephonyManagerA, "getNeighboringCellInfo", null, null);
            }
            return null;
        } catch (SecurityException e) {
            e = e;
            sb = new StringBuilder("ncell:err:security:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            return null;
        } catch (Exception e2) {
            e = e2;
            sb = new StringBuilder("ncell:err:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            return null;
        }
    }

    public static String i() {
        try {
            TelephonyManager telephonyManagerN = n();
            if (telephonyManagerN == null) {
                cn.jiguang.commons.w.a.f("TelephonyUtils", "tm:null");
                return "";
            }
            String networkOperator = telephonyManagerN.getNetworkOperator();
            return networkOperator != null ? networkOperator : "";
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TelephonyUtils", "op:err:" + e.getMessage());
            return "";
        }
    }

    public static String j() {
        try {
            TelephonyManager telephonyManagerN = n();
            if (telephonyManagerN == null) {
                cn.jiguang.commons.w.a.f("TelephonyUtils", "tm:null");
                return "";
            }
            String networkOperatorName = telephonyManagerN.getNetworkOperatorName();
            return networkOperatorName != null ? networkOperatorName : "";
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TelephonyUtils", "op:name:err:" + e.getMessage());
            return "";
        }
    }

    public static String k() {
        StringBuilder sb;
        try {
            TelephonyManager telephonyManagerN = n();
            if (telephonyManagerN == null) {
                cn.jiguang.commons.w.a.f("TelephonyUtils", "tm:null");
                return "";
            }
            if (!u.n()) {
                cn.jiguang.commons.w.a.f("TelephonyUtils", "perm:denied:read_phone");
                return "";
            }
            int networkType = telephonyManagerN.getNetworkType();
            cn.jiguang.commons.w.a.a("TelephonyUtils", "radio:type:" + networkType);
            return e(networkType);
        } catch (SecurityException e) {
            e = e;
            sb = new StringBuilder("radio:err:security:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            return "";
        } catch (Exception e2) {
            e = e2;
            sb = new StringBuilder("radio:err:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            return "";
        }
    }

    public static JSONArray l() {
        JSONArray jSONArray = new JSONArray();
        try {
            boolean zA = cn.jiguang.commons.p005g.l.a().a(wt3.ERROR_CODE_IO_BAD_HTTP_STATUS);
            boolean zA2 = cn.jiguang.commons.p005g.l.a().a(wt3.ERROR_CODE_IO_FILE_NOT_FOUND);
            if (zA || zA2) {
                int iM = m();
                if (iM <= 0) {
                    cn.jiguang.commons.w.a.f("TelephonyUtils", "sl count <= 0 ");
                    return jSONArray;
                }
                for (int i = 0; i < iM; i++) {
                    JSONObject jSONObject = new JSONObject();
                    String strA = zA ? a(i) : "";
                    String strC = zA2 ? c(i) : "";
                    if (!TextUtils.isEmpty(strA) || !TextUtils.isEmpty(strC)) {
                        jSONObject.put("imei", strA);
                        jSONObject.put("imsi", strC);
                        jSONArray.put(jSONObject);
                    }
                }
            }
            return jSONArray;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TelephonyUtils", "siminfo:err:" + e.getMessage());
            return jSONArray;
        }
    }

    public static int m() {
        int iIntValue;
        try {
            TelephonyManager telephonyManagerA = a("", false);
            if (telephonyManagerA == null) {
                return 0;
            }
            try {
                Object objA = x.a(telephonyManagerA, "getPhoneCount", null, null);
                iIntValue = objA instanceof Integer ? ((Integer) objA).intValue() : 0;
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("TelephonyUtils", "sim:slot:reflection:err:" + e.getMessage());
            }
            if (iIntValue > 0) {
                cn.jiguang.commons.w.a.a("TelephonyUtils", "sim:slot:reflection:" + iIntValue);
                return iIntValue;
            }
            try {
                Object objA2 = x.a(telephonyManagerA, "getSimCount", null, null);
                iIntValue = objA2 instanceof Integer ? ((Integer) objA2).intValue() : 0;
            } catch (Exception e2) {
                cn.jiguang.commons.w.a.f("TelephonyUtils", "sim:slot:simcount:err:" + e2.getMessage());
            }
            if (iIntValue <= 0) {
                cn.jiguang.commons.w.a.a("TelephonyUtils", "sim:slot:default:1");
                return 1;
            }
            cn.jiguang.commons.w.a.a("TelephonyUtils", "sim:slot:simcount:" + iIntValue);
            return iIntValue;
        } catch (Exception e3) {
            cn.jiguang.commons.w.a.f("TelephonyUtils", "sim:slot:err:" + e3.getMessage());
            return 0;
        }
    }

    public static TelephonyManager n() {
        try {
            TelephonyManager telephonyManager = a;
            if (telephonyManager != null) {
                return telephonyManager;
            }
            TelephonyManager telephonyManager2 = (TelephonyManager) h.a().getSystemService("phone");
            a = telephonyManager2;
            return telephonyManager2;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("TelephonyUtils", "tm:err:init:" + e.getMessage());
            return null;
        }
    }

    public static String d() {
        return a(0);
    }

    public static String e() {
        return c(0);
    }

    private static TelephonyManager a(String str, boolean z) {
        String str2;
        TelephonyManager telephonyManagerN = n();
        if (telephonyManagerN == null) {
            str2 = "tm:null";
        } else if (z) {
            str2 = str + ":restricted:api29+";
        } else {
            if (u.n()) {
                return telephonyManagerN;
            }
            str2 = "perm:denied:read_phone";
        }
        cn.jiguang.commons.w.a.f("TelephonyUtils", str2);
        return null;
    }

    private static TelephonyManager a() {
        cn.jiguang.commons.A.a aVarF;
        int i;
        TelephonyManager telephonyManagerN = n();
        if (telephonyManagerN == null) {
            cn.jiguang.commons.w.a.f("TelephonyUtils", "tm:null");
            aVarF = cn.jiguang.commons.A.a.f();
            i = 3020;
        } else {
            if (u.k()) {
                return telephonyManagerN;
            }
            cn.jiguang.commons.w.a.f("TelephonyUtils", "perm:denied:location");
            aVarF = cn.jiguang.commons.A.a.f();
            i = 3018;
        }
        aVarF.f(Integer.valueOf(i));
        return null;
    }

    private static boolean a(String str) {
        return !TextUtils.isEmpty(str) && str.trim().length() == 14;
    }

    public static List c() {
        StringBuilder sb;
        try {
            TelephonyManager telephonyManagerA = a();
            if (telephonyManagerA == null) {
                return null;
            }
            List<CellInfo> allCellInfo = telephonyManagerA.getAllCellInfo();
            StringBuilder sb2 = new StringBuilder("cell:count:");
            sb2.append(allCellInfo != null ? allCellInfo.size() : 0);
            cn.jiguang.commons.w.a.a("TelephonyUtils", sb2.toString());
            return allCellInfo;
        } catch (SecurityException e) {
            e = e;
            sb = new StringBuilder("cell:err:security:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            cn.jiguang.commons.A.a.f().f((Object) 3002);
            return null;
        } catch (Exception e2) {
            e = e2;
            sb = new StringBuilder("cell:err:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("TelephonyUtils", sb.toString());
            cn.jiguang.commons.A.a.f().f((Object) 3002);
            return null;
        }
    }
}
