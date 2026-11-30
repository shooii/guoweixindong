package com.umeng.analytics;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final enum Gender$3 extends Gender {
    public Gender$3(String str, int i, int i2) {
        super(str, i, i2, null);
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.format(Locale.US, "Unknown:%d", Integer.valueOf(this.value));
    }
}
