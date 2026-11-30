package defpackage;

import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class b42$b extends i0 {
    @Override // defpackage.js
    public os a(sp3 sp3Var, gs2 gs2Var) {
        int iE = sp3Var.e();
        CharSequence charSequenceB = sp3Var.b();
        if (sp3Var.d() < 4 && charSequenceB.charAt(iE) == '<') {
            for (int i = 1; i <= 7; i++) {
                if (i != 7 || !(gs2Var.b().e() instanceof ip3)) {
                    Pattern pattern = b42.i()[i][0];
                    Pattern pattern2 = b42.i()[i][1];
                    if (pattern.matcher(charSequenceB.subSequence(iE, charSequenceB.length())).find()) {
                        return os.d(new b42(pattern2, null)).b(sp3Var.getIndex());
                    }
                }
            }
        }
        return os.c();
    }
}
