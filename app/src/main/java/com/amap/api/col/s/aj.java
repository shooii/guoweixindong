package com.amap.api.col.s;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class aj {
    private boolean a = true;
    private long b = 86400;
    private int c = 10;
    private long d = 0;
    private final LinkedHashMap<ai$b, Object> e = new LinkedHashMap<>();
    private final Object f = new Object();
    private final LinkedHashMap<ai$b, Object> g = new LinkedHashMap<>();
    private final Object h = new Object();
    private ArrayList<String> i = new ArrayList<>();

    public aj(String... strArr) {
        a(strArr);
    }

    public final ai$c a(ai$b ai_b) {
        if (!this.a || ai_b == null || !b(ai_b)) {
            return null;
        }
        b();
        synchronized (this.f) {
            try {
                if (a(this.e, ai_b)) {
                    return new ai$c(b(this.e, ai_b), true);
                }
                synchronized (this.h) {
                    if (a(this.g, ai_b)) {
                        while (!a(this.e, ai_b) && a(this.g, ai_b)) {
                            try {
                                this.h.wait(1000L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        }
                    } else {
                        this.g.put(ai_b, null);
                    }
                }
                return new ai$c(b(this.e, ai_b), false);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(ai$b ai_b) {
        if (ai_b != null && ai_b.a != null) {
            ArrayList<String> arrayList = this.i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                String str = arrayList.get(i);
                i++;
                String str2 = str;
                if (str2 != null && ai_b.a.contains(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Object c(LinkedHashMap<ai$b, Object> linkedHashMap, ai$b ai_b) {
        if (linkedHashMap == null || ai_b == null) {
            return null;
        }
        return linkedHashMap.remove(ai_b);
    }

    private void b(ai$b ai_b, Object obj) {
        synchronized (this.f) {
            a();
            b();
            this.e.put(ai_b, obj);
        }
    }

    private void b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((jCurrentTimeMillis - this.d) / 1000 > this.b) {
            this.e.clear();
            this.d = jCurrentTimeMillis;
        }
    }

    public Object b(LinkedHashMap<ai$b, Object> linkedHashMap, ai$b ai_b) {
        if (linkedHashMap == null || ai_b == null) {
            return null;
        }
        return linkedHashMap.get(ai_b);
    }

    public boolean a(LinkedHashMap<ai$b, Object> linkedHashMap, ai$b ai_b) {
        if (linkedHashMap == null || ai_b == null) {
            return false;
        }
        return linkedHashMap.containsKey(ai_b);
    }

    private void a(String... strArr) {
        this.d = System.currentTimeMillis();
        this.e.clear();
        this.i.clear();
        for (String str : strArr) {
            if (str != null) {
                this.i.add(str);
            }
        }
    }

    public final void a(ai$b ai_b, Object obj) {
        if (this.a && ai_b != null && b(ai_b)) {
            b(ai_b, obj);
            synchronized (this.h) {
                c(this.g, ai_b);
                this.h.notify();
            }
        }
    }

    private void a() {
        int size = this.e.size();
        if (size <= 0 || size < this.c) {
            return;
        }
        for (ai$b ai_b : this.e.keySet()) {
            if (ai_b != null) {
                c(this.e, ai_b);
            }
        }
        ai_b = null;
        c(this.e, ai_b);
    }

    public void a(ai$a ai_a) {
        if (ai_a != null) {
            this.a = ai_a.a();
            this.b = ai_a.b();
            this.c = ai_a.c();
        }
    }
}
