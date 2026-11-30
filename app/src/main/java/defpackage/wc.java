package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wc extends xh4 {
    public static wx2 c(np3 np3Var) {
        np3Var.r(12);
        int iD = (np3Var.d() + np3Var.h(12)) - 4;
        np3Var.r(44);
        np3Var.s(np3Var.h(12));
        np3Var.r(16);
        ArrayList arrayList = new ArrayList();
        while (true) {
            String strL = null;
            if (np3Var.d() >= iD) {
                break;
            }
            np3Var.r(48);
            int iH = np3Var.h(8);
            np3Var.r(4);
            int iD2 = np3Var.d() + np3Var.h(12);
            String strL2 = null;
            while (np3Var.d() < iD2) {
                int iH2 = np3Var.h(8);
                int iH3 = np3Var.h(8);
                int iD3 = np3Var.d() + iH3;
                if (iH2 == 2) {
                    int iH4 = np3Var.h(16);
                    np3Var.r(8);
                    if (iH4 == 3) {
                        while (np3Var.d() < iD3) {
                            strL = np3Var.l(np3Var.h(8), StandardCharsets.US_ASCII);
                            int iH5 = np3Var.h(8);
                            for (int i = 0; i < iH5; i++) {
                                np3Var.s(np3Var.h(8));
                            }
                        }
                    }
                } else if (iH2 == 21) {
                    strL2 = np3Var.l(iH3, StandardCharsets.US_ASCII);
                }
                np3Var.p(iD3 * 8);
            }
            np3Var.p(iD2 * 8);
            if (strL != null && strL2 != null) {
                arrayList.add(new vc(iH, strL.concat(strL2)));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new wx2(arrayList);
    }

    @Override // defpackage.xh4
    public wx2 b(ey2 ey2Var, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            return c(new np3(byteBuffer.array(), byteBuffer.limit()));
        }
        return null;
    }
}
