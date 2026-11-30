package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ab$l extends ab$a {
    private ab$l() {
        super((byte) 0);
    }

    @Override // com.tencent.bugly.proguard.ab$a
    public final String a() {
        String strA = ap.a("ro.miui.ui.version.name");
        if (ap.b(strA) || strA.equals("fail")) {
            return null;
        }
        return "XiaoMi/MIUI/".concat(strA);
    }

    public /* synthetic */ ab$l(byte b) {
        this();
    }
}
