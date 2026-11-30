package com.amap.api.col.s;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
final class ak extends aj {
    private double a;

    public ak(String... strArr) {
        super(strArr);
        this.a = 0.0d;
    }

    @Override // com.amap.api.col.s.aj
    public final boolean a(LinkedHashMap<ai$b, Object> linkedHashMap, ai$b ai_b) {
        String str;
        if (linkedHashMap != null && ai_b != null) {
            if (ai_b.b == null) {
                return super.a(linkedHashMap, ai_b);
            }
            for (ai$b ai_b2 : linkedHashMap.keySet()) {
                if (ai_b2 != null && (str = ai_b2.a) != null && str.equals(ai_b.a)) {
                    Object obj = ai_b2.b;
                    if ((obj instanceof ak$a) && ((ak$a) obj).a(ai_b.b)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.amap.api.col.s.aj
    public final Object b(LinkedHashMap<ai$b, Object> linkedHashMap, ai$b ai_b) {
        String str;
        if (linkedHashMap != null && ai_b != null) {
            if (ai_b.b == null) {
                return super.b(linkedHashMap, ai_b);
            }
            for (ai$b ai_b2 : linkedHashMap.keySet()) {
                if (ai_b2 != null && (str = ai_b2.a) != null && str.equals(ai_b.a)) {
                    Object obj = ai_b2.b;
                    if ((obj instanceof ak$a) && ((ak$a) obj).a(ai_b.b)) {
                        return linkedHashMap.get(ai_b2);
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    @Override // com.amap.api.col.s.aj
    public final Object c(LinkedHashMap<ai$b, Object> linkedHashMap, ai$b ai_b) {
        String str;
        if (linkedHashMap != null && ai_b != null) {
            if (ai_b.b == null) {
                return super.c(linkedHashMap, ai_b);
            }
            for (ai$b ai_b2 : linkedHashMap.keySet()) {
                if (ai_b2 != null && (str = ai_b2.a) != null && str.equals(ai_b.a)) {
                    Object obj = ai_b2.b;
                    if ((obj instanceof ak$a) && ((ak$a) obj).a(ai_b.b)) {
                        if (ai_b2 != null) {
                            return linkedHashMap.remove(ai_b2);
                        }
                    }
                }
            }
            ai_b2 = null;
            if (ai_b2 != null) {
                return linkedHashMap.remove(ai_b2);
            }
        }
        return null;
    }

    public final double a() {
        return this.a;
    }

    @Override // com.amap.api.col.s.aj
    public final void a(ai$a ai_a) {
        super.a(ai_a);
        if (ai_a != null) {
            this.a = ai_a.d();
        }
    }
}
