package com.amap.api.services.cloud;

import com.amap.api.col.s.j;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CloudSearch$Sortingrules {
    public static final int DISTANCE = 1;
    public static final int WEIGHT = 0;
    private int a;
    private String b;
    private boolean c;

    public CloudSearch$Sortingrules(String str, boolean z) {
        this.a = 0;
        this.b = str;
        this.c = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CloudSearch$Sortingrules cloudSearch$Sortingrules = (CloudSearch$Sortingrules) obj;
        if (this.c != cloudSearch$Sortingrules.c) {
            return false;
        }
        String str = this.b;
        String str2 = cloudSearch$Sortingrules.b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return this.a == cloudSearch$Sortingrules.a;
    }

    public int hashCode() {
        int i = ((this.c ? 1231 : 1237) + 31) * 31;
        String str = this.b;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.a;
    }

    public String toString() {
        if (j.a(this.b)) {
            int i = this.a;
            if (i == 0) {
                return "_weight:desc";
            }
            return i == 1 ? "_distance:asc" : "";
        }
        boolean z = this.c;
        String str = this.b;
        if (z) {
            return str + ":asc";
        }
        return str + ":desc";
    }

    public CloudSearch$Sortingrules(int i) {
        this.c = true;
        this.a = i;
    }
}
