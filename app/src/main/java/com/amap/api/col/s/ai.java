package com.amap.api.col.s;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ai {
    private static volatile ai a;
    private HashMap<String, aj> b = new HashMap<>();

    public final ai$c a(ai$b ai_b) {
        ai$c ai_cA;
        if (ai_b == null) {
            return null;
        }
        for (aj ajVar : this.b.values()) {
            if (ajVar != null && (ai_cA = ajVar.a(ai_b)) != null) {
                return ai_cA;
            }
        }
        return null;
    }

    public final boolean b(ai$b ai_b) {
        if (ai_b == null) {
            return false;
        }
        for (aj ajVar : this.b.values()) {
            if (ajVar != null && ajVar.b(ai_b)) {
                return true;
            }
        }
        return false;
    }

    public final synchronized aj a(String str) {
        return this.b.get(str);
    }

    public final synchronized void a(String str, aj ajVar) {
        this.b.put(str, ajVar);
    }

    public static ai a() {
        if (a == null) {
            synchronized (ai.class) {
                try {
                    if (a == null) {
                        a = new ai();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public final void a(ai$b ai_b, Object obj) {
        for (aj ajVar : this.b.values()) {
            if (ajVar != null) {
                ajVar.a(ai_b, obj);
            }
        }
    }

    public final void a(ai$a ai_a) {
        if (ai_a == null) {
            return;
        }
        for (aj ajVar : this.b.values()) {
            if (ajVar != null) {
                ajVar.a(ai_a);
            }
        }
    }

    public final void a(String str, ai$a ai_a) {
        aj ajVar;
        if (str == null || ai_a == null || (ajVar = this.b.get(str)) == null) {
            return;
        }
        ajVar.a(ai_a);
    }
}
