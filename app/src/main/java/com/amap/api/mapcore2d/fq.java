package com.amap.api.mapcore2d;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fq extends fu {
    private int b;
    private String c;

    public fq(int i, String str, fu fuVar) {
        super(fuVar);
        this.b = i;
        this.c = str;
    }

    public int a(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.list().length;
            }
            return 0;
        } catch (Throwable th) {
            Cdo.c(th, "fus", "gfn");
            return 0;
        }
    }

    @Override // com.amap.api.mapcore2d.fu
    public boolean a() {
        return a(this.c) >= this.b;
    }
}
