package com.amap.api.col.s;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ed extends eh {
    private int a;
    private String b;

    public ed(String str, eh ehVar) {
        super(ehVar);
        this.a = 30;
        this.b = str;
    }

    private static int a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            cs.c(th, "fus", "gfn");
            return 0;
        }
    }

    @Override // com.amap.api.col.s.eh
    public final boolean a() {
        return a(this.b) >= this.a;
    }
}
