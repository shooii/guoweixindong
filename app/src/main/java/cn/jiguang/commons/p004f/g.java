package cn.jiguang.commons.p004f;

import android.util.SparseArray;
import com.amap.api.services.core.AMapException;
import defpackage.wt3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class g {
    public static final SparseArray a = d();
    private static final SparseArray c = a();
    public static final Map d = f();
    public static final Map f = g();
    public static final List g = e();
    private static Set e = h();

    private static SparseArray a() {
        SparseArray sparseArray = new SparseArray(4);
        sparseArray.put(1, new ArrayList(30));
        sparseArray.put(2, new ArrayList(5));
        sparseArray.put(3, new ArrayList(25));
        sparseArray.put(4, new ArrayList(30));
        int i = 0;
        while (true) {
            SparseArray sparseArray2 = a;
            if (i >= sparseArray2.size()) {
                return sparseArray;
            }
            ((List) sparseArray.get(((Integer) sparseArray2.valueAt(i)).intValue())).add(Integer.valueOf(sparseArray2.keyAt(i)));
            i++;
        }
    }

    public static int c(int i) {
        return ((Integer) a.get(i, 0)).intValue();
    }

    private static SparseArray d() {
        SparseArray sparseArray = new SparseArray(80);
        sparseArray.put(1001, 1);
        sparseArray.put(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS, 1);
        sparseArray.put(1013, 1);
        sparseArray.put(1015, 1);
        sparseArray.put(1002, 1);
        sparseArray.put(1014, 1);
        sparseArray.put(AMapException.CODE_AMAP_INVALID_USER_DOMAIN, 1);
        sparseArray.put(2001, 1);
        sparseArray.put(1017, 1);
        sparseArray.put(1026, 1);
        sparseArray.put(1020, 1);
        sparseArray.put(1036, 1);
        sparseArray.put(AMapException.CODE_AMAP_USERKEY_PLAT_NOMATCH, 1);
        sparseArray.put(1019, 1);
        sparseArray.put(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR, 1);
        sparseArray.put(AMapException.CODE_AMAP_CLIENT_INVALID_PARAMETER, 1);
        sparseArray.put(1030, 1);
        sparseArray.put(1031, 1);
        sparseArray.put(1032, 1);
        sparseArray.put(1029, 1);
        sparseArray.put(2500, 1);
        sparseArray.put(1027, 1);
        sparseArray.put(wt3.ERROR_CODE_IO_BAD_HTTP_STATUS, 1);
        sparseArray.put(wt3.ERROR_CODE_IO_FILE_NOT_FOUND, 1);
        sparseArray.put(1012, 1);
        sparseArray.put(1022, 1);
        sparseArray.put(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT, 1);
        sparseArray.put(1040, 1);
        sparseArray.put(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, 2);
        sparseArray.put(1110, 2);
        sparseArray.put(1010, 3);
        sparseArray.put(1605, 3);
        sparseArray.put(1608, 3);
        sparseArray.put(1601, 3);
        sparseArray.put(1610, 3);
        sparseArray.put(1508, 3);
        sparseArray.put(1611, 3);
        sparseArray.put(1602, 3);
        sparseArray.put(1604, 3);
        sparseArray.put(1603, 3);
        sparseArray.put(1606, 3);
        sparseArray.put(1609, 3);
        sparseArray.put(1607, 3);
        sparseArray.put(AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING, 3);
        sparseArray.put(1503, 3);
        sparseArray.put(1507, 3);
        sparseArray.put(1506, 3);
        sparseArray.put(1509, 3);
        sparseArray.put(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT, 3);
        sparseArray.put(1615, 3);
        sparseArray.put(2800, 4);
        sparseArray.put(1502, 4);
        sparseArray.put(1505, 4);
        sparseArray.put(1501, 4);
        sparseArray.put(1504, 4);
        sparseArray.put(1114, 4);
        sparseArray.put(1108, 4);
        sparseArray.put(AMapException.CODE_AMAP_CLIENT_USERID_ILLEGAL, 4);
        sparseArray.put(1109, 4);
        sparseArray.put(AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR, 4);
        sparseArray.put(2801, 4);
        sparseArray.put(1035, 4);
        sparseArray.put(1037, 4);
        sparseArray.put(1105, 4);
        sparseArray.put(1039, 4);
        sparseArray.put(1113, 4);
        sparseArray.put(1034, 4);
        sparseArray.put(1033, 4);
        sparseArray.put(AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS, 4);
        sparseArray.put(1038, 4);
        sparseArray.put(1612, 4);
        sparseArray.put(1614, 4);
        sparseArray.put(1613, 4);
        sparseArray.put(AMapException.CODE_AMAP_NEARBY_INVALID_USERID, 4);
        sparseArray.put(2300, 4);
        sparseArray.put(3100, 4);
        sparseArray.put(3101, 4);
        return sparseArray;
    }

    private static List e() {
        return Arrays.asList(Integer.valueOf(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR), Integer.valueOf(AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR), Integer.valueOf(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT), 1104, 1112);
    }

    private static Map f() {
        HashMap map = new HashMap();
        map.put("JAppList", Integer.valueOf(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR));
        map.put("JAppListFile", 1110);
        map.put("JAppSDK", Integer.valueOf(AMapException.CODE_AMAP_ENGINE_RETURN_TIMEOUT));
        map.put("JAppMovement", Integer.valueOf(AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR));
        map.put("JAppRunning", Integer.valueOf(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT));
        map.put("JAppProbe", 1106);
        map.put("JAppActive", 1104);
        map.put("JAppActiveFile", 1112);
        map.put("JDeviceIdMap", Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE));
        map.put("JArp", 1600);
        map.put("JDeviceMac", 2700);
        map.put("JLocation", 1500);
        map.put("JLocationv2", 1500);
        map.put("JDevice", 1000);
        map.put("JBattery", Integer.valueOf(AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS));
        map.put("JDeviceIds", Integer.valueOf(AMapException.CODE_AMAP_INVALID_USER_SCODE));
        map.put("JDeviceIp", 2800);
        map.put("JDeviceScreen", 2900);
        map.put("JAppPermission", 1300);
        map.put("JBluetooth", 2400);
        return map;
    }

    private static Map g() {
        HashMap map = new HashMap();
        map.put("JLocationv2", 30000L);
        return map;
    }

    private static Set h() {
        HashSet hashSet = new HashSet(20);
        hashSet.addAll(d.values());
        return hashSet;
    }

    public static int c() {
        return a.size();
    }

    public static List a(int i) {
        List list = (List) c.get(i);
        return list != null ? list : new ArrayList();
    }

    public static boolean d(int i) {
        return a.indexOfKey(i) >= 0 || e.contains(Integer.valueOf(i));
    }
}
