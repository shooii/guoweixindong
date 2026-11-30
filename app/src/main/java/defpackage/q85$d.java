package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.util.AttributeSet;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q85$d extends q85$e {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public final Matrix j;
    public int k;
    public int[] l;
    public String m;

    public q85$d(q85$d q85_d, nd ndVar) {
        q85$f q85_b;
        super(null);
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = BitmapDescriptorFactory.HUE_RED;
        this.d = BitmapDescriptorFactory.HUE_RED;
        this.e = BitmapDescriptorFactory.HUE_RED;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = BitmapDescriptorFactory.HUE_RED;
        this.i = BitmapDescriptorFactory.HUE_RED;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.m = null;
        this.c = q85_d.c;
        this.d = q85_d.d;
        this.e = q85_d.e;
        this.f = q85_d.f;
        this.g = q85_d.g;
        this.h = q85_d.h;
        this.i = q85_d.i;
        this.l = q85_d.l;
        String str = q85_d.m;
        this.m = str;
        this.k = q85_d.k;
        if (str != null) {
            ndVar.put(str, this);
        }
        matrix.set(q85_d.j);
        ArrayList arrayList = q85_d.b;
        for (int i = 0; i < arrayList.size(); i++) {
            Object obj = arrayList.get(i);
            if (obj instanceof q85$d) {
                this.b.add(new q85$d((q85$d) obj, ndVar));
            } else {
                if (obj instanceof q85$c) {
                    q85_b = new q85$c((q85$c) obj);
                } else {
                    if (!(obj instanceof q85$b)) {
                        uk5.a("Unknown object in the tree!");
                        throw null;
                    }
                    q85_b = new q85$b((q85$b) obj);
                }
                this.b.add(q85_b);
                Object obj2 = q85_b.b;
                if (obj2 != null) {
                    ndVar.put(obj2, q85_b);
                }
            }
        }
    }

    @Override // defpackage.q85$e
    public boolean a() {
        for (int i = 0; i < this.b.size(); i++) {
            if (((q85$e) this.b.get(i)).a()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.q85$e
    public boolean b(int[] iArr) {
        boolean zB = false;
        for (int i = 0; i < this.b.size(); i++) {
            zB |= ((q85$e) this.b.get(i)).b(iArr);
        }
        return zB;
    }

    public void c(Resources resources, AttributeSet attributeSet, Resources$Theme resources$Theme, XmlPullParser xmlPullParser) {
        TypedArray typedArrayQ = e55.q(resources, resources$Theme, attributeSet, u9.b);
        e(typedArrayQ, xmlPullParser);
        typedArrayQ.recycle();
    }

    public final void d() {
        this.j.reset();
        this.j.postTranslate(-this.d, -this.e);
        this.j.postScale(this.f, this.g);
        this.j.postRotate(this.c, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        this.j.postTranslate(this.h + this.d, this.i + this.e);
    }

    public final void e(TypedArray typedArray, XmlPullParser xmlPullParser) {
        this.l = null;
        this.c = e55.j(typedArray, xmlPullParser, "rotation", 5, this.c);
        this.d = typedArray.getFloat(1, this.d);
        this.e = typedArray.getFloat(2, this.e);
        this.f = e55.j(typedArray, xmlPullParser, "scaleX", 3, this.f);
        this.g = e55.j(typedArray, xmlPullParser, "scaleY", 4, this.g);
        this.h = e55.j(typedArray, xmlPullParser, "translateX", 6, this.h);
        this.i = e55.j(typedArray, xmlPullParser, "translateY", 7, this.i);
        String string = typedArray.getString(0);
        if (string != null) {
            this.m = string;
        }
        d();
    }

    public String getGroupName() {
        return this.m;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.h;
    }

    public float getTranslateY() {
        return this.i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            d();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            d();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            d();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            d();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            d();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.h) {
            this.h = f;
            d();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.i) {
            this.i = f;
            d();
        }
    }

    public q85$d() {
        super(null);
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = BitmapDescriptorFactory.HUE_RED;
        this.d = BitmapDescriptorFactory.HUE_RED;
        this.e = BitmapDescriptorFactory.HUE_RED;
        this.f = 1.0f;
        this.g = 1.0f;
        this.h = BitmapDescriptorFactory.HUE_RED;
        this.i = BitmapDescriptorFactory.HUE_RED;
        this.j = new Matrix();
        this.m = null;
    }
}
