package defpackage;

import android.text.StaticLayout$Builder;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pc$e extends pc$d {
    @Override // defpackage.pc$f
    public void a(StaticLayout$Builder staticLayout$Builder, TextView textView) {
        staticLayout$Builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // defpackage.pc$f
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
