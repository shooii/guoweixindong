package com.tencent.bugly.proguard;

import android.os.FileObserver;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ay$1 extends FileObserver {
    final /* synthetic */ ay a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay$1(ay ayVar, String str) {
        super(str, 8);
        this.a = ayVar;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (str == null) {
            return;
        }
        String strConcat = "/data/anr/".concat(str);
        al.d("watching file %s", strConcat);
        if (strConcat.contains("trace")) {
            this.a.d.a(new ay$1$1(this, strConcat));
        } else {
            al.d("not anr file %s", strConcat);
        }
    }
}
