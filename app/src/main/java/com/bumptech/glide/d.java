package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    public final Map a;

    public d(d$a d_a) {
        this.a = Collections.unmodifiableMap(new HashMap(d$a.a(d_a)));
    }

    public boolean a(Class cls) {
        return this.a.containsKey(cls);
    }
}
