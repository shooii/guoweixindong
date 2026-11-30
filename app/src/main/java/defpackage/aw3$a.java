package defpackage;

import android.text.PrecomputedText$Params;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class aw3$a {
    public final TextPaint a;
    public final TextDirectionHeuristic b;
    public final int c;
    public final int d;
    public final PrecomputedText$Params e;

    public aw3$a(PrecomputedText$Params precomputedText$Params) {
        this.a = precomputedText$Params.getTextPaint();
        this.b = precomputedText$Params.getTextDirection();
        this.c = precomputedText$Params.getBreakStrategy();
        this.d = precomputedText$Params.getHyphenationFrequency();
        this.e = precomputedText$Params;
    }

    public boolean a(aw3$a aw3_a) {
        if (this.c != aw3_a.b() || this.d != aw3_a.c() || this.a.getTextSize() != aw3_a.e().getTextSize() || this.a.getTextScaleX() != aw3_a.e().getTextScaleX() || this.a.getTextSkewX() != aw3_a.e().getTextSkewX() || this.a.getLetterSpacing() != aw3_a.e().getLetterSpacing() || !TextUtils.equals(this.a.getFontFeatureSettings(), aw3_a.e().getFontFeatureSettings()) || this.a.getFlags() != aw3_a.e().getFlags() || !this.a.getTextLocales().equals(aw3_a.e().getTextLocales())) {
            return false;
        }
        if (this.a.getTypeface() == null) {
            return aw3_a.e().getTypeface() == null;
        }
        return this.a.getTypeface().equals(aw3_a.e().getTypeface());
    }

    public int b() {
        return this.c;
    }

    public int c() {
        return this.d;
    }

    public TextDirectionHeuristic d() {
        return this.b;
    }

    public TextPaint e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aw3$a)) {
            return false;
        }
        aw3$a aw3_a = (aw3$a) obj;
        return a(aw3_a) && this.b == aw3_a.d();
    }

    public int hashCode() {
        return di3.b(Float.valueOf(this.a.getTextSize()), Float.valueOf(this.a.getTextScaleX()), Float.valueOf(this.a.getTextSkewX()), Float.valueOf(this.a.getLetterSpacing()), Integer.valueOf(this.a.getFlags()), this.a.getTextLocales(), this.a.getTypeface(), Boolean.valueOf(this.a.isElegantTextHeight()), this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        sb.append("textSize=" + this.a.getTextSize());
        sb.append(", textScaleX=" + this.a.getTextScaleX());
        sb.append(", textSkewX=" + this.a.getTextSkewX());
        sb.append(", letterSpacing=" + this.a.getLetterSpacing());
        sb.append(", elegantTextHeight=" + this.a.isElegantTextHeight());
        sb.append(", textLocale=" + this.a.getTextLocales());
        sb.append(", typeface=" + this.a.getTypeface());
        sb.append(", variationSettings=" + this.a.getFontVariationSettings());
        sb.append(", textDir=" + this.b);
        sb.append(", breakStrategy=" + this.c);
        sb.append(", hyphenationFrequency=" + this.d);
        sb.append("}");
        return sb.toString();
    }
}
