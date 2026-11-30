package defpackage;

import android.text.Layout$Alignment;
import android.text.StaticLayout;
import android.text.StaticLayout$Builder;
import android.text.TextPaint;
import android.util.Log;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pc$c {
    public static StaticLayout a(CharSequence charSequence, Layout$Alignment layout$Alignment, int i, int i2, TextView textView, TextPaint textPaint, pc$f pc_f) {
        StaticLayout$Builder staticLayout$BuilderObtain = StaticLayout$Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i);
        StaticLayout$Builder hyphenationFrequency = staticLayout$BuilderObtain.setAlignment(layout$Alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
        if (i2 == -1) {
            i2 = Integer.MAX_VALUE;
        }
        hyphenationFrequency.setMaxLines(i2);
        try {
            pc_f.a(staticLayout$BuilderObtain, textView);
        } catch (ClassCastException unused) {
            Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
        }
        return staticLayout$BuilderObtain.build();
    }
}
