package com.umeng.analytics.pro;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cr implements cp {
    private Set<Integer> a;

    public cr(Set<Integer> set) {
        this.a = set;
    }

    @Override // com.umeng.analytics.pro.cp
    public boolean a() {
        Set<Integer> set = this.a;
        if (set == null || set.isEmpty()) {
            return true;
        }
        return !this.a.contains(Integer.valueOf(da.b()));
    }

    @Override // com.umeng.analytics.pro.cp
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.cp
    public long c() {
        return 0L;
    }
}
