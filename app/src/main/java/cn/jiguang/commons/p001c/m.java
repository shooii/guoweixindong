package cn.jiguang.commons.p001c;

import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m {
    private final Map a = new ConcurrentHashMap();
    private final Map c = new ConcurrentHashMap();
    private final Map d = new ConcurrentHashMap();
    private final List e = new CopyOnWriteArrayList();
    private final List f = new CopyOnWriteArrayList();
    private final List g = new CopyOnWriteArrayList();

    public m() {
        c();
    }

    private void c() {
        Map map = this.a;
        Boolean bool = Boolean.FALSE;
        map.put("gps_enabled", bool);
        this.a.put("wifi_enabled", bool);
        this.a.put("cell_enabled", bool);
        this.c.put("gps_interval", 800000L);
        this.c.put("wifi_interval", 800000L);
        this.c.put("cell_interval", 800000L);
        this.c.put("report_interval", Long.valueOf(JConstants.HOUR));
        this.c.put("gps_update_interval", 240000L);
        this.d.put("wifi_count", 20);
        this.d.put("wifi_min_level", -90);
        this.d.put("new_wifi_percent", 30);
        this.d.put("gps_update_distance", 800);
    }

    public long a(String str) {
        Long l = (Long) this.c.get(str);
        if (l != null) {
            return l.longValue();
        }
        if ("gps_interval".equals(str) || "wifi_interval".equals(str) || "cell_interval".equals(str)) {
            return 800000L;
        }
        if ("report_interval".equals(str)) {
            return JConstants.HOUR;
        }
        return "gps_update_interval".equals(str) ? 240000L : 0L;
    }

    public boolean d(String str) {
        Boolean bool = (Boolean) this.a.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.e.contains(str.trim());
    }

    public boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f.contains(str.trim());
    }

    public void g(String str) {
        this.e.clear();
        if (str == null || str.isEmpty()) {
            return;
        }
        for (String str2 : str.split(",")) {
            if (!TextUtils.isEmpty(str2)) {
                this.e.add(str2);
            }
        }
    }

    public void h(String str) {
        this.f.clear();
        if (str == null || str.isEmpty()) {
            return;
        }
        for (String str2 : str.split(",")) {
            if (!TextUtils.isEmpty(str2)) {
                this.f.add(str2);
            }
        }
    }

    public String toString() {
        return "LocationConfig{featureFlags=" + this.a + ", intervals=" + this.c + ", thresholds=" + this.d + ", packageBlacklist=" + this.e + ", serviceBlacklist=" + this.f + '}';
    }

    public List a() {
        return Collections.unmodifiableList(this.g);
    }

    public void a(String str, int i) {
        this.d.put(str, Integer.valueOf(i));
    }

    public void a(String str, long j) {
        if (j > 0) {
            this.c.put(str, Long.valueOf(j));
        }
    }

    public void a(String str, boolean z) {
        this.a.put(str, Boolean.valueOf(z));
    }

    public void a(List list) {
        this.g.clear();
        if (list != null) {
            this.g.addAll(list);
        }
    }

    public int c(String str) {
        Integer num = (Integer) this.d.get(str);
        if (num != null) {
            return num.intValue();
        }
        if ("wifi_min_level".equals(str)) {
            return -90;
        }
        if ("wifi_count".equals(str)) {
            return 20;
        }
        if ("new_wifi_percent".equals(str)) {
            return 30;
        }
        return "gps_update_distance".equals(str) ? 800 : 0;
    }
}
