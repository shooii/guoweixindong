package defpackage;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager$CaptionStyle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i70 {
    public static final i70 g = new i70(-1, -16777216, 0, 0, -1, null);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final Typeface f;

    public i70(int i, int i2, int i3, int i4, int i5, Typeface typeface) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = typeface;
    }

    public static i70 a(CaptioningManager$CaptionStyle captioningManager$CaptionStyle) {
        return new i70(captioningManager$CaptionStyle.hasForegroundColor() ? captioningManager$CaptionStyle.foregroundColor : g.a, captioningManager$CaptionStyle.hasBackgroundColor() ? captioningManager$CaptionStyle.backgroundColor : g.b, captioningManager$CaptionStyle.hasWindowColor() ? captioningManager$CaptionStyle.windowColor : g.c, captioningManager$CaptionStyle.hasEdgeType() ? captioningManager$CaptionStyle.edgeType : g.d, captioningManager$CaptionStyle.hasEdgeColor() ? captioningManager$CaptionStyle.edgeColor : g.e, captioningManager$CaptionStyle.getTypeface());
    }
}
