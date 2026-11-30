package com.amap.api.mapcore2d;

import android.graphics.Canvas;
import android.graphics.Paint$FontMetrics;
import android.graphics.Point;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.TextUtils;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.TextOptions;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bp implements aj {
    private b a;
    private at b;
    private String c;
    private int d;
    private int e;
    private LatLng f;
    private float g;
    private int h;
    private Typeface i;
    private boolean j;
    private float k;
    private int l;
    private int m;
    private Object n;
    private int o;

    public bp(y yVar, TextOptions textOptions, at atVar) {
        this.b = atVar;
        this.c = textOptions.getText();
        this.d = textOptions.getFontSize();
        this.e = textOptions.getFontColor();
        this.f = textOptions.getPosition();
        this.g = textOptions.getRotate();
        this.h = textOptions.getBackgroundColor();
        this.i = textOptions.getTypeface();
        this.j = textOptions.isVisible();
        this.k = textOptions.getZIndex();
        this.l = textOptions.getAlignX();
        this.m = textOptions.getAlignY();
        this.n = textOptions.getObject();
        this.a = (b) yVar;
    }

    @Override // com.amap.api.interfaces.IText
    public void draw(Canvas canvas) {
        int i;
        float f;
        float f2;
        if (TextUtils.isEmpty(this.c) || this.f == null) {
            return;
        }
        TextPaint textPaint = new TextPaint();
        Typeface typeface = this.i;
        if (typeface == null) {
            typeface = Typeface.DEFAULT;
            this.i = typeface;
        }
        textPaint.setTypeface(typeface);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(this.d);
        float fMeasureText = textPaint.measureText(this.c);
        float f3 = this.d;
        textPaint.setColor(this.h);
        LatLng latLng = this.f;
        w wVar = new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d));
        Point point = new Point();
        this.a.d().a(wVar, point);
        canvas.save();
        canvas.rotate(-(this.g % 360.0f), point.x, point.y);
        Paint$FontMetrics fontMetrics = textPaint.getFontMetrics();
        int i2 = this.l;
        if (i2 < 1 || i2 > 3) {
            this.l = 3;
            i2 = 3;
        }
        int i3 = this.m;
        if (i3 < 4 || i3 > 6) {
            this.m = 6;
            i3 = 6;
        }
        int i4 = 0;
        if (i2 != 1) {
            if (i2 == 2) {
                f2 = point.x - fMeasureText;
            } else if (i2 != 3) {
                i = 0;
            } else {
                f2 = point.x - (fMeasureText / 2.0f);
            }
            i = (int) f2;
        } else {
            i = point.x;
        }
        if (i3 != 4) {
            if (i3 == 5) {
                f = point.y - f3;
            } else if (i3 == 6) {
                f = point.y - (f3 / 2.0f);
            }
            i4 = (int) f;
        } else {
            i4 = point.y;
        }
        float f4 = i;
        float f5 = i4 + f3 + 2.0f;
        canvas.drawRect(i - 1, i4 - 1, fMeasureText + 2.0f + f4, f5, textPaint);
        textPaint.setColor(this.e);
        canvas.drawText(this.c, f4, f5 - fontMetrics.bottom, textPaint);
        canvas.restore();
    }

    @Override // com.amap.api.interfaces.IText, com.amap.api.mapcore2d.ac
    public int getAddIndex() {
        return this.o;
    }

    @Override // com.amap.api.interfaces.IText
    public int getAlignX() {
        return this.l;
    }

    @Override // com.amap.api.interfaces.IText
    public int getAlignY() {
        return this.m;
    }

    @Override // com.amap.api.interfaces.IText
    public int getBackgroundColor() {
        return this.h;
    }

    @Override // com.amap.api.interfaces.IText
    public int getFonrColor() {
        return this.e;
    }

    @Override // com.amap.api.interfaces.IText
    public int getFontSize() {
        return this.d;
    }

    @Override // com.amap.api.interfaces.IText
    public Object getObject() {
        return this.n;
    }

    @Override // com.amap.api.interfaces.IText
    public LatLng getPosition() {
        return this.f;
    }

    @Override // com.amap.api.interfaces.IText
    public float getRotate() {
        return this.g;
    }

    @Override // com.amap.api.interfaces.IText
    public String getText() {
        return this.c;
    }

    @Override // com.amap.api.interfaces.IText
    public Typeface getTypeface() {
        return this.i;
    }

    @Override // com.amap.api.interfaces.IText, com.amap.api.mapcore2d.ac
    public float getZIndex() {
        return this.k;
    }

    @Override // com.amap.api.interfaces.IText
    public boolean isVisible() {
        return this.j;
    }

    @Override // com.amap.api.interfaces.IText
    public void remove() {
        at atVar = this.b;
        if (atVar != null) {
            atVar.b(this);
        }
    }

    @Override // com.amap.api.interfaces.IText, com.amap.api.mapcore2d.ac
    public void setAddIndex(int i) {
        this.o = i;
    }

    @Override // com.amap.api.interfaces.IText
    public void setAlign(int i, int i2) {
        this.l = i;
        this.m = i2;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IText
    public void setBackgroundColor(int i) {
        this.h = i;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IText
    public void setFontColor(int i) {
        this.e = i;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IText
    public void setFontSize(int i) {
        this.d = i;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IText
    public void setObject(Object obj) {
        this.n = obj;
    }

    @Override // com.amap.api.interfaces.IText
    public void setPosition(LatLng latLng) {
        this.f = latLng;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IText
    public void setRotate(float f) {
        this.g = f;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IText
    public void setText(String str) {
        this.c = str;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IText
    public void setTypeface(Typeface typeface) {
        this.i = typeface;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IText
    public void setVisible(boolean z) {
        this.j = z;
        this.a.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IText
    public void setZIndex(float f) {
        this.k = f;
        this.b.d();
    }
}
