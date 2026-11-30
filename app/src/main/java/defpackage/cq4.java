package defpackage;

import android.R$attr;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint$Join;
import android.graphics.Paint$Style;
import android.graphics.Rect;
import android.text.Layout$Alignment;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cq4 {
    public int A;
    public int B;
    public int C;
    public int D;
    public StaticLayout E;
    public StaticLayout F;
    public int G;
    public int H;
    public int I;
    public Rect J;
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final TextPaint f;
    public final Paint g;
    public final Paint h;
    public CharSequence i;
    public Layout$Alignment j;
    public Bitmap k;
    public float l;
    public int m;
    public int n;
    public float o;
    public int p;
    public float q;
    public float r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public float x;
    public float y;
    public float z;

    public cq4(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R$attr.lineSpacingExtra, R$attr.lineSpacingMultiplier}, 0, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.d = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float fRound = Math.round((context.getResources().getDisplayMetrics().densityDpi * 2.0f) / 160.0f);
        this.a = fRound;
        this.b = fRound;
        this.c = fRound;
        TextPaint textPaint = new TextPaint();
        this.f = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.g = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint$Style.FILL);
        Paint paint2 = new Paint();
        this.h = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    public static boolean a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != charSequence2) {
            return charSequence != null && charSequence.equals(charSequence2);
        }
        return true;
    }

    public void b(vl0 vl0Var, i70 i70Var, float f, float f2, float f3, Canvas canvas, int i, int i2, int i3, int i4) {
        int i5;
        boolean z = vl0Var.d == null;
        if (!z) {
            i5 = -16777216;
        } else if (TextUtils.isEmpty(vl0Var.a)) {
            return;
        } else {
            i5 = vl0Var.l ? vl0Var.m : i70Var.c;
        }
        if (a(this.i, vl0Var.a) && Objects.equals(this.j, vl0Var.b) && this.k == vl0Var.d && this.l == vl0Var.e && this.m == vl0Var.f && Integer.valueOf(this.n).equals(Integer.valueOf(vl0Var.g)) && this.o == vl0Var.h && Integer.valueOf(this.p).equals(Integer.valueOf(vl0Var.i)) && this.q == vl0Var.j && this.r == vl0Var.k && this.s == i70Var.a && this.t == i70Var.b && this.u == i5 && this.w == i70Var.d && this.v == i70Var.e && Objects.equals(this.f.getTypeface(), i70Var.f) && this.x == f && this.y == f2 && this.z == f3 && this.A == i && this.B == i2 && this.C == i3 && this.D == i4) {
            d(canvas, z);
            return;
        }
        boolean zA = fq.a(vl0Var.a);
        CharSequence charSequenceB = vl0Var.a;
        if (zA) {
            charSequenceB = fq.b(charSequenceB);
        }
        this.i = charSequenceB;
        this.j = vl0Var.b;
        this.k = vl0Var.d;
        this.l = vl0Var.e;
        this.m = vl0Var.f;
        this.n = vl0Var.g;
        this.o = vl0Var.h;
        this.p = vl0Var.i;
        this.q = vl0Var.j;
        this.r = vl0Var.k;
        this.s = i70Var.a;
        this.t = i70Var.b;
        this.u = i5;
        this.w = i70Var.d;
        this.v = i70Var.e;
        this.f.setTypeface(i70Var.f);
        this.x = f;
        this.y = f2;
        this.z = f3;
        this.A = i;
        this.B = i2;
        this.C = i3;
        this.D = i4;
        if (z) {
            fw3.n(this.i);
            g();
        } else {
            fw3.n(this.k);
            f();
        }
        d(canvas, z);
    }

    public final void c(Canvas canvas) {
        canvas.drawBitmap(this.k, (Rect) null, this.J, this.h);
    }

    public final void d(Canvas canvas, boolean z) {
        if (z) {
            e(canvas);
            return;
        }
        fw3.n(this.J);
        fw3.n(this.k);
        c(canvas);
    }

    public final void e(Canvas canvas) {
        Canvas canvas2;
        StaticLayout staticLayout = this.E;
        StaticLayout staticLayout2 = this.F;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.G, this.H);
        if (Color.alpha(this.u) > 0) {
            this.g.setColor(this.u);
            canvas2 = canvas;
            canvas2.drawRect(-this.I, BitmapDescriptorFactory.HUE_RED, staticLayout.getWidth() + this.I, staticLayout.getHeight(), this.g);
        } else {
            canvas2 = canvas;
        }
        int i = this.w;
        if (i == 1) {
            this.f.setStrokeJoin(Paint$Join.ROUND);
            this.f.setStrokeWidth(this.a);
            this.f.setColor(this.v);
            this.f.setStyle(Paint$Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i == 2) {
            TextPaint textPaint = this.f;
            float f = this.b;
            float f2 = this.c;
            textPaint.setShadowLayer(f, f2, f2, this.v);
        } else if (i == 3 || i == 4) {
            boolean z = i == 3;
            int i2 = z ? -1 : this.v;
            int i3 = z ? this.v : -1;
            float f3 = this.b / 2.0f;
            this.f.setColor(this.s);
            this.f.setStyle(Paint$Style.FILL);
            float f4 = -f3;
            this.f.setShadowLayer(this.b, f4, f4, i2);
            staticLayout2.draw(canvas2);
            this.f.setShadowLayer(this.b, f3, f3, i3);
        }
        this.f.setColor(this.s);
        this.f.setStyle(Paint$Style.FILL);
        staticLayout.draw(canvas2);
        this.f.setShadowLayer(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 0);
        canvas2.restoreToCount(iSave);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    public final void f() {
        float f;
        int i;
        float f2;
        Bitmap bitmap = this.k;
        int i2 = this.C;
        int i3 = this.A;
        int i4 = this.D;
        int i5 = this.B;
        float f3 = i2 - i3;
        float f4 = i3 + (this.o * f3);
        float f5 = i4 - i5;
        float f6 = i5 + (this.l * f5);
        int iRound = Math.round(f3 * this.q);
        float f7 = this.r;
        int iRound2 = f7 != -3.4028235E38f ? Math.round(f5 * f7) : Math.round(iRound * (bitmap.getHeight() / bitmap.getWidth()));
        int i6 = this.p;
        if (i6 != 2) {
            if (i6 == 1) {
                f = iRound / 2;
            }
            int iRound3 = Math.round(f4);
            i = this.n;
            if (i == 2) {
                if (i == 1) {
                    f2 = iRound2 / 2;
                }
                int iRound4 = Math.round(f6);
                this.J = new Rect(iRound3, iRound4, iRound + iRound3, iRound2 + iRound4);
            }
            f2 = iRound2;
            f6 -= f2;
            int iRound5 = Math.round(f6);
            this.J = new Rect(iRound3, iRound5, iRound + iRound3, iRound2 + iRound5);
        }
        f = iRound;
        f4 -= f;
        int iRound6 = Math.round(f4);
        i = this.n;
        if (i == 2) {
            if (i == 1) {
                f2 = iRound2 / 2;
            }
            int iRound7 = Math.round(f6);
            this.J = new Rect(iRound6, iRound7, iRound + iRound6, iRound2 + iRound7);
        }
        f2 = iRound2;
        f6 -= f2;
        int iRound8 = Math.round(f6);
        this.J = new Rect(iRound6, iRound8, iRound + iRound6, iRound2 + iRound8);
    }

    public final void g() {
        int iMax;
        int iMin;
        int iRound;
        CharSequence charSequence = this.i;
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(this.i);
        int i = this.C - this.A;
        int i2 = this.D - this.B;
        this.f.setTextSize(this.x);
        int i3 = (int) ((this.x * 0.125f) + 0.5f);
        int i4 = i3 * 2;
        int i5 = i - i4;
        float f = this.q;
        float f2 = -3.4028235E38f;
        if (f != -3.4028235E38f) {
            i5 = (int) (i5 * f);
        }
        int i6 = i5;
        String str = "SubtitlePainter";
        if (i6 <= 0) {
            nn2.h("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
            return;
        }
        if (this.y > BitmapDescriptorFactory.HUE_RED) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) this.y), 0, spannableStringBuilder.length(), 16711680);
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
        if (this.w == 1) {
            ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ForegroundColorSpan.class);
            int length = foregroundColorSpanArr.length;
            int i7 = 0;
            while (i7 < length) {
                spannableStringBuilder2.removeSpan(foregroundColorSpanArr[i7]);
                i7++;
                f2 = f2;
            }
        }
        float f3 = f2;
        if (Color.alpha(this.t) > 0) {
            int i8 = this.w;
            if (i8 == 0 || i8 == 2) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.t), 0, spannableStringBuilder.length(), 16711680);
            } else {
                spannableStringBuilder2.setSpan(new BackgroundColorSpan(this.t), 0, spannableStringBuilder2.length(), 16711680);
            }
        }
        Layout$Alignment layout$Alignment = this.j;
        if (layout$Alignment == null) {
            layout$Alignment = Layout$Alignment.ALIGN_CENTER;
        }
        Layout$Alignment layout$Alignment2 = layout$Alignment;
        StaticLayout staticLayout = new StaticLayout(spannableStringBuilder, this.f, i6, layout$Alignment2, this.d, this.e, true);
        this.E = staticLayout;
        int height = staticLayout.getHeight();
        int lineCount = this.E.getLineCount();
        int iMax2 = 0;
        int i9 = 0;
        while (i9 < lineCount) {
            iMax2 = Math.max((int) Math.ceil(this.E.getLineWidth(i9)), iMax2);
            i9++;
            str = str;
        }
        String str2 = str;
        if (this.q == f3 || iMax2 >= i6) {
            i6 = iMax2;
        }
        int i10 = i6 + i4;
        float f4 = this.o;
        if (f4 != f3) {
            int iRound2 = Math.round(i * f4);
            int i11 = this.A;
            int i12 = iRound2 + i11;
            int i13 = this.p;
            if (i13 == 1) {
                i12 = ((i12 * 2) - i10) / 2;
            } else if (i13 == 2) {
                i12 -= i10;
            }
            iMax = Math.max(i12, i11);
            iMin = Math.min(i10 + iMax, this.C);
        } else {
            iMax = ((i - i10) / 2) + this.A;
            iMin = iMax + i10;
        }
        int i14 = iMin - iMax;
        if (i14 <= 0) {
            nn2.h(str2, "Skipped drawing subtitle cue (invalid horizontal positioning)");
            return;
        }
        float f5 = this.l;
        if (f5 != f3) {
            if (this.m == 0) {
                iRound = Math.round(i2 * f5) + this.B;
                int i15 = this.n;
                if (i15 == 2) {
                    iRound -= height;
                } else if (i15 == 1) {
                    iRound = ((iRound * 2) - height) / 2;
                }
            } else {
                int lineBottom = this.E.getLineBottom(0) - this.E.getLineTop(0);
                float f6 = this.l;
                if (f6 >= BitmapDescriptorFactory.HUE_RED) {
                    iRound = Math.round(f6 * lineBottom) + this.B;
                } else {
                    iRound = Math.round((f6 + 1.0f) * lineBottom) + this.D;
                    iRound -= height;
                }
            }
            int i16 = iRound + height;
            int i17 = this.D;
            if (i16 > i17) {
                iRound = i17 - height;
            } else {
                int i18 = this.B;
                if (iRound < i18) {
                    iRound = i18;
                }
            }
        } else {
            iRound = (this.D - height) - ((int) (i2 * this.z));
        }
        this.E = new StaticLayout(spannableStringBuilder, this.f, i14, layout$Alignment2, this.d, this.e, true);
        this.F = new StaticLayout(spannableStringBuilder2, this.f, i14, layout$Alignment2, this.d, this.e, true);
        this.G = iMax;
        this.H = iRound;
        this.I = i3;
    }
}
