package com.tencent.bugly.proguard;

import com.huawei.hms.framework.common.BundleUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ab$m extends ab$a {
    private ab$m() {
        super((byte) 0);
    }

    @Override // com.tencent.bugly.proguard.ab$a
    public final String a() {
        String strA = ap.a("ro.build.nubia.rom.name");
        if (ap.b(strA) || strA.equals("fail")) {
            return null;
        }
        return "Zte/NUBIA/" + strA + BundleUtil.UNDERLINE_TAG + ap.a("ro.build.nubia.rom.code");
    }

    public /* synthetic */ ab$m(byte b) {
        this();
    }
}
