package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public enum dm$b {
    FIRST_NONDEGRADE(0),
    NEVER_GRADE(1),
    DEGRADE_BYERROR(2),
    DEGRADE_ONLY(3),
    FIX_NONDEGRADE(4),
    FIX_DEGRADE_BYERROR(5),
    FIX_DEGRADE_ONLY(6);

    private int h;

    dm$b(int i2) {
        this.h = i2;
    }

    public final int a() {
        return this.h;
    }

    public final boolean b() {
        int i2 = this.h;
        return i2 == FIRST_NONDEGRADE.h || i2 == NEVER_GRADE.h || i2 == FIX_NONDEGRADE.h;
    }

    public final boolean c() {
        int i2 = this.h;
        return i2 == DEGRADE_BYERROR.h || i2 == DEGRADE_ONLY.h || i2 == FIX_DEGRADE_BYERROR.h || i2 == FIX_DEGRADE_ONLY.h;
    }

    public final boolean d() {
        int i2 = this.h;
        return i2 == DEGRADE_BYERROR.h || i2 == FIX_DEGRADE_BYERROR.h;
    }

    public final boolean e() {
        return this.h == NEVER_GRADE.h;
    }
}
