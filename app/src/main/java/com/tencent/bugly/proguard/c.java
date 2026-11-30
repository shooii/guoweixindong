package com.tencent.bugly.proguard;

import defpackage.xm5;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class c {
    protected HashMap<String, HashMap<String, byte[]>> a = new HashMap<>();
    protected HashMap<String, Object> b = new HashMap<>();
    private HashMap<String, Object> e = new HashMap<>();
    protected String c = "GBK";
    k d = new k();

    private static void a(ArrayList<String> arrayList, Object obj) {
        while (true) {
            if (obj.getClass().isArray()) {
                if (!obj.getClass().getComponentType().toString().equals("byte")) {
                    xm5.a("only byte[] is supported");
                    return;
                } else if (Array.getLength(obj) <= 0) {
                    arrayList.add("Array");
                    arrayList.add("?");
                    return;
                } else {
                    arrayList.add("java.util.List");
                    obj = Array.get(obj, 0);
                }
            } else {
                if (obj instanceof Array) {
                    xm5.a("can not support Array, please use List");
                    return;
                }
                if (obj instanceof List) {
                    arrayList.add("java.util.List");
                    List list = (List) obj;
                    if (list.size() <= 0) {
                        arrayList.add("?");
                        return;
                    }
                    obj = list.get(0);
                } else {
                    if (!(obj instanceof Map)) {
                        arrayList.add(obj.getClass().getName());
                        return;
                    }
                    arrayList.add("java.util.Map");
                    Map map = (Map) obj;
                    if (map.size() <= 0) {
                        arrayList.add("?");
                        arrayList.add("?");
                        return;
                    } else {
                        Object next = map.keySet().iterator().next();
                        obj = map.get(next);
                        arrayList.add(next.getClass().getName());
                    }
                }
            }
        }
    }

    public <T> void a(String str, T t) {
        if (str == null) {
            xm5.a("put key can not is null");
            return;
        }
        if (t != null) {
            if (!(t instanceof Set)) {
                l lVar = new l();
                lVar.a(this.c);
                lVar.a(t, 0);
                byte[] bArrA = n.a(lVar.a);
                HashMap<String, byte[]> map = new HashMap<>(1);
                ArrayList arrayList = new ArrayList(1);
                a((ArrayList<String>) arrayList, t);
                map.put(a.a(arrayList), bArrA);
                this.e.remove(str);
                this.a.put(str, map);
                return;
            }
            xm5.a("can not support Set");
            return;
        }
        xm5.a("put value can not is null");
    }

    public void a(String str) {
        this.c = str;
    }

    public byte[] a() {
        l lVar = new l(0);
        lVar.a(this.c);
        lVar.a((Map) this.a, 0);
        return n.a(lVar.a);
    }

    public void a(byte[] bArr) {
        this.d.a(bArr);
        this.d.a(this.c);
        HashMap map = new HashMap(1);
        HashMap map2 = new HashMap(1);
        map2.put("", new byte[0]);
        map.put("", map2);
        this.a = this.d.a((Map) map, 0, false);
    }
}
