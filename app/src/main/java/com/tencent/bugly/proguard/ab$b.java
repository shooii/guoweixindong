package com.tencent.bugly.proguard;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ab$b extends ab$a {
    private ab$b() {
        super((byte) 0);
    }

    @Override // com.tencent.bugly.proguard.ab$a
    public final String a() {
        String strA = ap.a("ro.gn.gnromvernumber");
        if (ap.b(strA) || strA.equals("fail")) {
            return null;
        }
        return "amigo/" + strA + "/" + ap.a("ro.build.display.id");
    }

    public /* synthetic */ ab$b(byte b) {
        this();
    }
}
