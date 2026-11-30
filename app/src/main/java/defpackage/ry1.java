package defpackage;

import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.Shader$TileMode;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ry1 {
    public static ry1$a a(ry1$a ry1_a, int i, int i2, boolean z, int i3) {
        if (ry1_a != null) {
            return ry1_a;
        }
        return z ? new ry1$a(i, i3, i2) : new ry1$a(i, i2);
    }

    public static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources$Theme resources$Theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayQ = e55.q(resources, resources$Theme, attributeSet, u24.z);
        float fJ = e55.j(typedArrayQ, xmlPullParser, "startX", u24.I, BitmapDescriptorFactory.HUE_RED);
        float fJ2 = e55.j(typedArrayQ, xmlPullParser, "startY", u24.J, BitmapDescriptorFactory.HUE_RED);
        float fJ3 = e55.j(typedArrayQ, xmlPullParser, "endX", u24.K, BitmapDescriptorFactory.HUE_RED);
        float fJ4 = e55.j(typedArrayQ, xmlPullParser, "endY", u24.L, BitmapDescriptorFactory.HUE_RED);
        float fJ5 = e55.j(typedArrayQ, xmlPullParser, "centerX", u24.D, BitmapDescriptorFactory.HUE_RED);
        float fJ6 = e55.j(typedArrayQ, xmlPullParser, "centerY", u24.E, BitmapDescriptorFactory.HUE_RED);
        int iK = e55.k(typedArrayQ, xmlPullParser, "type", u24.C, 0);
        int iF = e55.f(typedArrayQ, xmlPullParser, "startColor", u24.A, 0);
        boolean zP = e55.p(xmlPullParser, "centerColor");
        int iF2 = e55.f(typedArrayQ, xmlPullParser, "centerColor", u24.H, 0);
        int iF3 = e55.f(typedArrayQ, xmlPullParser, "endColor", u24.B, 0);
        int iK2 = e55.k(typedArrayQ, xmlPullParser, "tileMode", u24.G, 0);
        float fJ7 = e55.j(typedArrayQ, xmlPullParser, "gradientRadius", u24.F, BitmapDescriptorFactory.HUE_RED);
        typedArrayQ.recycle();
        ry1$a ry1_aA = a(c(resources, xmlPullParser, attributeSet, resources$Theme), iF, iF3, zP, iF2);
        if (iK != 1) {
            return iK != 2 ? new LinearGradient(fJ, fJ2, fJ3, fJ4, ry1_aA.a, ry1_aA.b, d(iK2)) : new SweepGradient(fJ5, fJ6, ry1_aA.a, ry1_aA.b);
        }
        if (fJ7 > BitmapDescriptorFactory.HUE_RED) {
            return new RadialGradient(fJ5, fJ6, fJ7, ry1_aA.a, ry1_aA.b, d(iK2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    public static ry1$a c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources$Theme resources$Theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayQ = e55.q(resources, resources$Theme, attributeSet, u24.M);
                boolean zHasValue = typedArrayQ.hasValue(u24.N);
                boolean zHasValue2 = typedArrayQ.hasValue(u24.O);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayQ.getColor(u24.N, 0);
                float f = typedArrayQ.getFloat(u24.O, BitmapDescriptorFactory.HUE_RED);
                typedArrayQ.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f));
            }
        }
        if (arrayList2.size() > 0) {
            return new ry1$a(arrayList2, arrayList);
        }
        return null;
    }

    public static Shader$TileMode d(int i) {
        if (i != 1) {
            return i != 2 ? Shader$TileMode.CLAMP : Shader$TileMode.MIRROR;
        }
        return Shader$TileMode.REPEAT;
    }
}
