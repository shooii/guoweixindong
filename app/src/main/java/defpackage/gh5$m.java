package defpackage;

import android.view.WindowInsets$Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gh5$m {
    public static int a(int i) {
        int iStatusBars;
        int i2 = 0;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i & i3) != 0) {
                if (i3 == 1) {
                    iStatusBars = WindowInsets$Type.statusBars();
                } else if (i3 == 2) {
                    iStatusBars = WindowInsets$Type.navigationBars();
                } else if (i3 == 4) {
                    iStatusBars = WindowInsets$Type.captionBar();
                } else if (i3 == 8) {
                    iStatusBars = WindowInsets$Type.ime();
                } else if (i3 == 16) {
                    iStatusBars = WindowInsets$Type.systemGestures();
                } else if (i3 == 32) {
                    iStatusBars = WindowInsets$Type.mandatorySystemGestures();
                } else if (i3 == 64) {
                    iStatusBars = WindowInsets$Type.tappableElement();
                } else if (i3 == 128) {
                    iStatusBars = WindowInsets$Type.displayCutout();
                }
                i2 |= iStatusBars;
            }
        }
        return i2;
    }
}
