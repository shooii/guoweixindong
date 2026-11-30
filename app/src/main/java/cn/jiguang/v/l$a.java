package cn.jiguang.v;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$a {
    private static final Map<String, l$a$d> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("awake", new l$a$a(null));
        map.put("banned", new l$a$b(null));
        map.put("dy", new l$a$c(null));
        map.put("sis", new l$a$g(null));
        map.put("sentry", new l$a$f(null));
        map.put("limit", new l$a$e(null));
    }

    public static l$a$d a(String str) {
        return a.get(str);
    }
}
