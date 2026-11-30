package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PorterDuff$Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$ConstantState;
import android.util.AttributeSet;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q85 extends p85 {
    public static final PorterDuff$Mode k = PorterDuff$Mode.SRC_IN;
    public q85$h b;
    public PorterDuffColorFilter c;
    public ColorFilter d;
    public boolean e;
    public boolean f;
    public Drawable$ConstantState g;
    public final float[] h;
    public final Matrix i;
    public final Rect j;

    public q85(q85$h q85_h) {
        this.f = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.b = q85_h;
        this.c = i(this.c, q85_h.c, q85_h.d);
    }

    public static int a(int i, float f) {
        return (i & 16777215) | (((int) (Color.alpha(i) * f)) << 24);
    }

    public static q85 b(Resources resources, int i, Resources$Theme resources$Theme) {
        q85 q85Var = new q85();
        q85Var.a = k74.e(resources, i, resources$Theme);
        q85Var.g = new q85$i(q85Var.a.getConstantState());
        return q85Var;
    }

    public static PorterDuff$Mode f(int i, PorterDuff$Mode porterDuff$Mode) {
        if (i == 3) {
            return PorterDuff$Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff$Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff$Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff$Mode.MULTIPLY;
            case 15:
                return PorterDuff$Mode.SCREEN;
            case 16:
                return PorterDuff$Mode.ADD;
            default:
                return porterDuff$Mode;
        }
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void applyTheme(Resources$Theme resources$Theme) {
        super.applyTheme(resources$Theme);
    }

    public Object c(String str) {
        return this.b.b.p.get(str);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.a;
        if (drawable == null) {
            return false;
        }
        n31.b(drawable);
        return false;
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void clearColorFilter() {
        super.clearColorFilter();
    }

    public final void d(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources$Theme resources$Theme) throws XmlPullParserException, IOException {
        q85$h q85_h = this.b;
        q85$g q85_g = q85_h.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(q85_g.h);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z = true;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                q85$d q85_d = (q85$d) arrayDeque.peek();
                if ("path".equals(name)) {
                    q85$c q85_c = new q85$c();
                    q85_c.g(resources, attributeSet, resources$Theme, xmlPullParser);
                    q85_d.b.add(q85_c);
                    if (q85_c.getPathName() != null) {
                        q85_g.p.put(q85_c.getPathName(), q85_c);
                    }
                    q85_h.a = q85_c.d | q85_h.a;
                    z = false;
                } else if ("clip-path".equals(name)) {
                    q85$b q85_b = new q85$b();
                    q85_b.e(resources, attributeSet, resources$Theme, xmlPullParser);
                    q85_d.b.add(q85_b);
                    if (q85_b.getPathName() != null) {
                        q85_g.p.put(q85_b.getPathName(), q85_b);
                    }
                    q85_h.a = q85_b.d | q85_h.a;
                } else if ("group".equals(name)) {
                    q85$d q85_d2 = new q85$d();
                    q85_d2.c(resources, attributeSet, resources$Theme, xmlPullParser);
                    q85_d.b.add(q85_d2);
                    arrayDeque.push(q85_d2);
                    if (q85_d2.getGroupName() != null) {
                        q85_g.p.put(q85_d2.getGroupName(), q85_d2);
                    }
                    q85_h.a = q85_d2.k | q85_h.a;
                }
            } else if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                arrayDeque.pop();
            }
            eventType = xmlPullParser.next();
        }
        if (z) {
            throw new XmlPullParserException("no path defined");
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.j);
        if (this.j.width() <= 0 || this.j.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.d;
        if (colorFilter == null) {
            colorFilter = this.c;
        }
        canvas.getMatrix(this.i);
        this.i.getValues(this.h);
        float fAbs = Math.abs(this.h[0]);
        float fAbs2 = Math.abs(this.h[4]);
        float fAbs3 = Math.abs(this.h[1]);
        float fAbs4 = Math.abs(this.h[3]);
        if (fAbs3 != BitmapDescriptorFactory.HUE_RED || fAbs4 != BitmapDescriptorFactory.HUE_RED) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (this.j.width() * fAbs);
        int iHeight = (int) (this.j.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.j;
        canvas.translate(rect.left, rect.top);
        if (e()) {
            canvas.translate(this.j.width(), BitmapDescriptorFactory.HUE_RED);
            canvas.scale(-1.0f, 1.0f);
        }
        this.j.offsetTo(0, 0);
        this.b.c(iMin, iMin2);
        boolean z = this.f;
        q85$h q85_h = this.b;
        if (!z) {
            q85_h.j(iMin, iMin2);
        } else if (!q85_h.b()) {
            this.b.j(iMin, iMin2);
            this.b.i();
        }
        this.b.d(canvas, colorFilter, this.j);
        canvas.restoreToCount(iSave);
    }

    public final boolean e() {
        return isAutoMirrored() && n31.e(this) == 1;
    }

    public void g(boolean z) {
        this.f = z;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.a;
        return drawable != null ? n31.c(drawable) : this.b.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.b.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.a;
        return drawable != null ? n31.d(drawable) : this.d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable$ConstantState getConstantState() {
        if (this.a != null) {
            return new q85$i(this.a.getConstantState());
        }
        this.b.a = getChangingConfigurations();
        return this.b;
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Drawable getCurrent() {
        return super.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.b.b.j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.a;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.b.b.i;
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumHeight() {
        return super.getMinimumHeight();
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getMinimumWidth() {
        return super.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean getPadding(Rect rect) {
        return super.getPadding(rect);
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int[] getState() {
        return super.getState();
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ Region getTransparentRegion() {
        return super.getTransparentRegion();
    }

    public final void h(TypedArray typedArray, XmlPullParser xmlPullParser, Resources$Theme resources$Theme) throws XmlPullParserException {
        q85$h q85_h = this.b;
        q85$g q85_g = q85_h.b;
        q85_h.d = f(e55.k(typedArray, xmlPullParser, "tintMode", 6, -1), PorterDuff$Mode.SRC_IN);
        ColorStateList colorStateListG = e55.g(typedArray, xmlPullParser, resources$Theme, "tint", 1);
        if (colorStateListG != null) {
            q85_h.c = colorStateListG;
        }
        q85_h.e = e55.e(typedArray, xmlPullParser, "autoMirrored", 5, q85_h.e);
        q85_g.k = e55.j(typedArray, xmlPullParser, "viewportWidth", 7, q85_g.k);
        float fJ = e55.j(typedArray, xmlPullParser, "viewportHeight", 8, q85_g.l);
        q85_g.l = fJ;
        if (q85_g.k <= BitmapDescriptorFactory.HUE_RED) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (fJ <= BitmapDescriptorFactory.HUE_RED) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        q85_g.i = typedArray.getDimension(3, q85_g.i);
        float dimension = typedArray.getDimension(2, q85_g.j);
        q85_g.j = dimension;
        if (q85_g.i <= BitmapDescriptorFactory.HUE_RED) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= BitmapDescriptorFactory.HUE_RED) {
            throw new XmlPullParserException(typedArray.getPositionDescription() + "<vector> tag requires height > 0");
        }
        q85_g.setAlpha(e55.j(typedArray, xmlPullParser, "alpha", 4, q85_g.getAlpha()));
        String string = typedArray.getString(0);
        if (string != null) {
            q85_g.n = string;
            q85_g.p.put(string, q85_g);
        }
    }

    public PorterDuffColorFilter i(PorterDuffColorFilter porterDuffColorFilter, ColorStateList colorStateList, PorterDuff$Mode porterDuff$Mode) {
        if (colorStateList == null || porterDuff$Mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), porterDuff$Mode);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources$Theme resources$Theme) throws XmlPullParserException, IOException {
        Drawable drawable = this.a;
        if (drawable != null) {
            n31.f(drawable, resources, xmlPullParser, attributeSet, resources$Theme);
            return;
        }
        q85$h q85_h = this.b;
        q85_h.b = new q85$g();
        TypedArray typedArrayQ = e55.q(resources, resources$Theme, attributeSet, u9.a);
        h(typedArrayQ, xmlPullParser, resources$Theme);
        typedArrayQ.recycle();
        q85_h.a = getChangingConfigurations();
        q85_h.k = true;
        d(resources, xmlPullParser, attributeSet, resources$Theme);
        this.c = i(this.c, q85_h.c, q85_h.d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.a;
        return drawable != null ? n31.g(drawable) : this.b.e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        q85$h q85_h = this.b;
        if (q85_h == null) {
            return false;
        }
        if (q85_h.g()) {
            return true;
        }
        ColorStateList colorStateList = this.b.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void jumpToCurrentState() {
        super.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.e && super.mutate() == this) {
            this.b = new q85$h(this.b);
            this.e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff$Mode porterDuff$Mode;
        Drawable drawable = this.a;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        q85$h q85_h = this.b;
        ColorStateList colorStateList = q85_h.c;
        if (colorStateList == null || (porterDuff$Mode = q85_h.d) == null) {
            z = false;
        } else {
            this.c = i(this.c, colorStateList, porterDuff$Mode);
            invalidateSelf();
            z = true;
        }
        if (!q85_h.g() || !q85_h.h(iArr)) {
            return z;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.b.b.getRootAlpha() != i) {
            this.b.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z) {
        Drawable drawable = this.a;
        if (drawable != null) {
            n31.i(drawable, z);
        } else {
            this.b.e = z;
        }
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setChangingConfigurations(int i) {
        super.setChangingConfigurations(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.d = colorFilter;
            invalidateSelf();
        }
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setFilterBitmap(boolean z) {
        super.setFilterBitmap(z);
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspot(float f, float f2) {
        super.setHotspot(f, f2);
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setHotspotBounds(int i, int i2, int i3, int i4) {
        super.setHotspotBounds(i, i2, i3, i4);
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setState(int[] iArr) {
        return super.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i) {
        Drawable drawable = this.a;
        if (drawable != null) {
            n31.m(drawable, i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.a;
        if (drawable != null) {
            n31.n(drawable, colorStateList);
            return;
        }
        q85$h q85_h = this.b;
        if (q85_h.c != colorStateList) {
            q85_h.c = colorStateList;
            this.c = i(this.c, colorStateList, q85_h.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff$Mode porterDuff$Mode) {
        Drawable drawable = this.a;
        if (drawable != null) {
            n31.o(drawable, porterDuff$Mode);
            return;
        }
        q85$h q85_h = this.b;
        if (q85_h.d != porterDuff$Mode) {
            q85_h.d = porterDuff$Mode;
            this.c = i(this.c, q85_h.c, porterDuff$Mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.a;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // defpackage.p85, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(int i, PorterDuff$Mode porterDuff$Mode) {
        super.setColorFilter(i, porterDuff$Mode);
    }

    public q85() {
        this.f = true;
        this.h = new float[9];
        this.i = new Matrix();
        this.j = new Rect();
        this.b = new q85$h();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
