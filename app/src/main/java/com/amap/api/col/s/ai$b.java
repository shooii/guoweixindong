package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ai$b {
    String a;
    Object b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ai$b.class == obj.getClass()) {
            ai$b ai_b = (ai$b) obj;
            String str = this.a;
            String str2 = ai_b.a;
            if (str == null) {
                return str2 == null && this.b == ai_b.b;
            }
            if (str.equals(str2) && this.b == ai_b.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        Object obj = this.b;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }
}
