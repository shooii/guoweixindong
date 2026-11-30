package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build$VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.bluetrum.utils.BluetoothUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class tf0 {
    public static final ThreadLocal a = new ThreadLocal();

    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, Resources$Theme resources$Theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return b(resources, xmlPullParser, attributeSetAsAttributeSet, resources$Theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static ColorStateList b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources$Theme resources$Theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return e(resources, xmlPullParser, attributeSet, resources$Theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    public static TypedValue c() {
        ThreadLocal threadLocal = a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static ColorStateList d(Resources resources, int i, Resources$Theme resources$Theme) {
        try {
            return a(resources, resources.getXml(i), resources$Theme);
        } catch (Exception e) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
            return null;
        }
    }

    public static ColorStateList e(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources$Theme resources$Theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        int i = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrA = new int[20];
        int i2 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayH = h(resources, resources$Theme, attributeSet, u24.a);
                int resourceId = typedArrayH.getResourceId(u24.b, -1);
                if (resourceId == -1 || f(resources, resourceId)) {
                    color = typedArrayH.getColor(u24.b, -65281);
                } else {
                    try {
                        color = a(resources, resources.getXml(resourceId), resources$Theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayH.getColor(u24.b, -65281);
                    }
                }
                float f = 1.0f;
                if (typedArrayH.hasValue(u24.c)) {
                    f = typedArrayH.getFloat(u24.c, 1.0f);
                } else if (typedArrayH.hasValue(u24.e)) {
                    f = typedArrayH.getFloat(u24.e, 1.0f);
                }
                float f2 = (Build$VERSION.SDK_INT < 31 || !typedArrayH.hasValue(u24.d)) ? typedArrayH.getFloat(u24.f, -1.0f) : typedArrayH.getFloat(u24.d, -1.0f);
                typedArrayH.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i3 = 0;
                for (int i4 = 0; i4 < attributeCount; i4++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i4);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != f04.a && attributeNameResource != f04.b) {
                        int i5 = i3 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i4, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i3] = attributeNameResource;
                        i3 = i5;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i3);
                iArrA = zy1.a(iArrA, i2, g(color, f, f2));
                iArr = (int[][]) zy1.b(iArr, i2, iArrTrimStateSet);
                i2++;
            }
            i = 1;
        }
        int[] iArr3 = new int[i2];
        int[][] iArr4 = new int[i2][];
        System.arraycopy(iArrA, 0, iArr3, 0, i2);
        System.arraycopy(iArr, 0, iArr4, 0, i2);
        return new ColorStateList(iArr4, iArr3);
    }

    public static boolean f(Resources resources, int i) {
        TypedValue typedValueC = c();
        resources.getValue(i, typedValueC, true);
        int i2 = typedValueC.type;
        return i2 >= 28 && i2 <= 31;
    }

    public static int g(int i, float f, float f2) {
        boolean z = f2 >= BitmapDescriptorFactory.HUE_RED && f2 <= 100.0f;
        if (f == 1.0f && !z) {
            return i;
        }
        int iA = zs2.a((int) ((Color.alpha(i) * f) + 0.5f), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        if (z) {
            ly lyVarC = ly.c(i);
            i = ly.m(lyVarC.j(), lyVarC.i(), f2);
        }
        return (i & 16777215) | (iA << 24);
    }

    public static TypedArray h(Resources resources, Resources$Theme resources$Theme, AttributeSet attributeSet, int[] iArr) {
        return resources$Theme == null ? resources.obtainAttributes(attributeSet, iArr) : resources$Theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }
}
