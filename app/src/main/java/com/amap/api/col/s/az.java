package com.amap.api.col.s;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
abstract class az<T, V> extends b<T, V> {
    public az(Context context, T t) {
        super(context, t);
    }

    public final T c_() {
        return ((a) this).b;
    }

    @Override // com.amap.api.col.s.dm
    public String h() {
        return i.a() + "/weather/weatherInfo?";
    }
}
