package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ab$k extends ab$a {
    private ab$k() {
        super((byte) 0);
    }

    @Override // com.tencent.bugly.proguard.ab$a
    public final String a() {
        String strA = ap.a("ro.vivo.os.build.display.id");
        if (ap.b(strA) || strA.equals("fail")) {
            return null;
        }
        return "vivo/FUNTOUCH/".concat(strA);
    }

    public /* synthetic */ ab$k(byte b) {
        this();
    }
}
