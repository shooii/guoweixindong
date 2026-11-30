package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint$Style;
import android.text.TextPaint;
import androidx.emoji2.text.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j55 extends g71 {
    public static Paint f;

    public j55(f71 f71Var) {
        super(f71Var);
    }

    public static Paint c() {
        if (f == null) {
            TextPaint textPaint = new TextPaint();
            f = textPaint;
            textPaint.setColor(c.b().c());
            f.setStyle(Paint$Style.FILL);
        }
        return f;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f2, int i3, int i4, int i5, Paint paint) {
        Canvas canvas2;
        float f3;
        if (c.b().i()) {
            canvas2 = canvas;
            f3 = f2;
            canvas2.drawRect(f3, i3, f2 + b(), i5, c());
        } else {
            canvas2 = canvas;
            f3 = f2;
        }
        a().a(canvas2, f3, i4, paint);
    }
}
