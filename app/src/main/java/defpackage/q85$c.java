package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.graphics.Paint$Cap;
import android.graphics.Paint$Join;
import android.util.AttributeSet;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q85$c extends q85$f {
    public int[] e;
    public og0 f;
    public float g;
    public og0 h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public Paint$Cap n;
    public Paint$Join o;
    public float p;

    public q85$c(q85$c q85_c) {
        super(q85_c);
        this.g = BitmapDescriptorFactory.HUE_RED;
        this.i = 1.0f;
        this.j = 1.0f;
        this.k = BitmapDescriptorFactory.HUE_RED;
        this.l = 1.0f;
        this.m = BitmapDescriptorFactory.HUE_RED;
        this.n = Paint$Cap.BUTT;
        this.o = Paint$Join.MITER;
        this.p = 4.0f;
        this.e = q85_c.e;
        this.f = q85_c.f;
        this.g = q85_c.g;
        this.i = q85_c.i;
        this.h = q85_c.h;
        this.c = q85_c.c;
        this.j = q85_c.j;
        this.k = q85_c.k;
        this.l = q85_c.l;
        this.m = q85_c.m;
        this.n = q85_c.n;
        this.o = q85_c.o;
        this.p = q85_c.p;
    }

    @Override // defpackage.q85$e
    public boolean a() {
        return this.h.i() || this.f.i();
    }

    @Override // defpackage.q85$e
    public boolean b(int[] iArr) {
        return this.f.j(iArr) | this.h.j(iArr);
    }

    public final Paint$Cap e(int i, Paint$Cap paint$Cap) {
        if (i == 0) {
            return Paint$Cap.BUTT;
        }
        if (i != 1) {
            return i != 2 ? paint$Cap : Paint$Cap.SQUARE;
        }
        return Paint$Cap.ROUND;
    }

    public final Paint$Join f(int i, Paint$Join paint$Join) {
        if (i == 0) {
            return Paint$Join.MITER;
        }
        if (i != 1) {
            return i != 2 ? paint$Join : Paint$Join.BEVEL;
        }
        return Paint$Join.ROUND;
    }

    public void g(Resources resources, AttributeSet attributeSet, Resources$Theme resources$Theme, XmlPullParser xmlPullParser) {
        TypedArray typedArrayQ = e55.q(resources, resources$Theme, attributeSet, u9.c);
        h(typedArrayQ, xmlPullParser, resources$Theme);
        typedArrayQ.recycle();
    }

    public float getFillAlpha() {
        return this.j;
    }

    public int getFillColor() {
        return this.h.e();
    }

    public float getStrokeAlpha() {
        return this.i;
    }

    public int getStrokeColor() {
        return this.f.e();
    }

    public float getStrokeWidth() {
        return this.g;
    }

    public float getTrimPathEnd() {
        return this.l;
    }

    public float getTrimPathOffset() {
        return this.m;
    }

    public float getTrimPathStart() {
        return this.k;
    }

    public final void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources$Theme resources$Theme) {
        this.e = null;
        if (e55.p(xmlPullParser, "pathData")) {
            String string = typedArray.getString(0);
            if (string != null) {
                this.b = string;
            }
            String string2 = typedArray.getString(2);
            if (string2 != null) {
                this.a = aq3.d(string2);
            }
            this.h = e55.i(typedArray, xmlPullParser, resources$Theme, "fillColor", 1, 0);
            this.j = e55.j(typedArray, xmlPullParser, "fillAlpha", 12, this.j);
            this.n = e(e55.k(typedArray, xmlPullParser, "strokeLineCap", 8, -1), this.n);
            this.o = f(e55.k(typedArray, xmlPullParser, "strokeLineJoin", 9, -1), this.o);
            this.p = e55.j(typedArray, xmlPullParser, "strokeMiterLimit", 10, this.p);
            this.f = e55.i(typedArray, xmlPullParser, resources$Theme, "strokeColor", 3, 0);
            this.i = e55.j(typedArray, xmlPullParser, "strokeAlpha", 11, this.i);
            this.g = e55.j(typedArray, xmlPullParser, "strokeWidth", 4, this.g);
            this.l = e55.j(typedArray, xmlPullParser, "trimPathEnd", 6, this.l);
            this.m = e55.j(typedArray, xmlPullParser, "trimPathOffset", 7, this.m);
            this.k = e55.j(typedArray, xmlPullParser, "trimPathStart", 5, this.k);
            this.c = e55.k(typedArray, xmlPullParser, "fillType", 13, this.c);
        }
    }

    public void setFillAlpha(float f) {
        this.j = f;
    }

    public void setFillColor(int i) {
        this.h.k(i);
    }

    public void setStrokeAlpha(float f) {
        this.i = f;
    }

    public void setStrokeColor(int i) {
        this.f.k(i);
    }

    public void setStrokeWidth(float f) {
        this.g = f;
    }

    public void setTrimPathEnd(float f) {
        this.l = f;
    }

    public void setTrimPathOffset(float f) {
        this.m = f;
    }

    public void setTrimPathStart(float f) {
        this.k = f;
    }

    public q85$c() {
        this.g = BitmapDescriptorFactory.HUE_RED;
        this.i = 1.0f;
        this.j = 1.0f;
        this.k = BitmapDescriptorFactory.HUE_RED;
        this.l = 1.0f;
        this.m = BitmapDescriptorFactory.HUE_RED;
        this.n = Paint$Cap.BUTT;
        this.o = Paint$Join.MITER;
        this.p = 4.0f;
    }
}
