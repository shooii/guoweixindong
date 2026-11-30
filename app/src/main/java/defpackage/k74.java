package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.Resources$NotFoundException;
import android.content.res.Resources$Theme;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class k74 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static void a(k74$d k74_d, int i, ColorStateList colorStateList, Resources$Theme resources$Theme) {
        synchronized (c) {
            try {
                WeakHashMap weakHashMap = b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(k74_d);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(k74_d, sparseArray);
                }
                sparseArray.append(i, new k74$c(colorStateList, k74_d.a.getConfiguration(), resources$Theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.c == r5.hashCode()) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList b(k74$d k74_d, int i) {
        k74$c k74_c;
        synchronized (c) {
            try {
                SparseArray sparseArray = (SparseArray) b.get(k74_d);
                if (sparseArray != null && sparseArray.size() > 0 && (k74_c = (k74$c) sparseArray.get(i)) != null) {
                    if (k74_c.b.equals(k74_d.a.getConfiguration())) {
                        Resources$Theme resources$Theme = k74_d.b;
                        if (resources$Theme != null || k74_c.c != 0) {
                            if (resources$Theme != null) {
                            }
                        }
                        return k74_c.a;
                    }
                    sparseArray.remove(i);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface c(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i, new TypedValue(), 0, null, null, false, true);
    }

    public static ColorStateList d(Resources resources, int i, Resources$Theme resources$Theme) {
        k74$d k74_d = new k74$d(resources, resources$Theme);
        ColorStateList colorStateListB = b(k74_d, i);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListK = k(resources, i, resources$Theme);
        if (colorStateListK == null) {
            return k74$b.b(resources, i, resources$Theme);
        }
        a(k74_d, i, colorStateListK, resources$Theme);
        return colorStateListK;
    }

    public static Drawable e(Resources resources, int i, Resources$Theme resources$Theme) {
        return k74$a.a(resources, i, resources$Theme);
    }

    public static Drawable f(Resources resources, int i, int i2, Resources$Theme resources$Theme) {
        return k74$a.b(resources, i, i2, resources$Theme);
    }

    public static Typeface g(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface h(Context context, int i, TypedValue typedValue, int i2, k74$e k74_e) {
        if (context.isRestricted()) {
            return null;
        }
        return m(context, i, typedValue, i2, k74_e, null, true, false);
    }

    public static void i(Context context, int i, k74$e k74_e, Handler handler) {
        hw3.g(k74_e);
        if (context.isRestricted()) {
            k74_e.c(-4, handler);
        } else {
            m(context, i, new TypedValue(), 0, k74_e, handler, false, false);
        }
    }

    public static TypedValue j() {
        ThreadLocal threadLocal = a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static ColorStateList k(Resources resources, int i, Resources$Theme resources$Theme) {
        if (l(resources, i)) {
            return null;
        }
        try {
            return tf0.a(resources, resources.getXml(i), resources$Theme);
        } catch (Exception e) {
            Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    public static boolean l(Resources resources, int i) {
        TypedValue typedValueJ = j();
        resources.getValue(i, typedValueJ, true);
        int i2 = typedValueJ.type;
        return i2 >= 28 && i2 <= 31;
    }

    public static Typeface m(Context context, int i, TypedValue typedValue, int i2, k74$e k74_e, Handler handler, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceN = n(context, resources, typedValue, i, i2, k74_e, handler, z, z2);
        if (typefaceN != null || k74_e != null || z2) {
            return typefaceN;
        }
        throw new Resources$NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    public static Typeface n(Context context, Resources resources, TypedValue typedValue, int i, int i2, k74$e k74_e, Handler handler, boolean z, boolean z2) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources$NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (k74_e != null) {
                k74_e.c(-3, handler);
            }
            return null;
        }
        Typeface typefaceF = f55.f(resources, i, string, typedValue.assetCookie, i2);
        if (typefaceF != null) {
            if (k74_e != null) {
                k74_e.d(typefaceF, handler);
            }
            return typefaceF;
        }
        if (z2) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceD = f55.d(context, resources, i, string, typedValue.assetCookie, i2);
                if (k74_e != null) {
                    if (typefaceD != null) {
                        k74_e.d(typefaceD, handler);
                        return typefaceD;
                    }
                    k74_e.c(-3, handler);
                }
                return typefaceD;
            }
            ur1$b ur1_bB = ur1.b(resources.getXml(i), resources);
            if (ur1_bB == null) {
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                if (k74_e != null) {
                    k74_e.c(-3, handler);
                }
                return null;
            }
            try {
                return f55.c(context, ur1_bB, resources, i, string, typedValue.assetCookie, i2, k74_e, handler, z);
            } catch (IOException e) {
                e = e;
                string = string;
                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(string), e);
                if (k74_e != null) {
                    k74_e.c(-3, handler);
                }
                return null;
            } catch (XmlPullParserException e2) {
                e = e2;
                string = string;
                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(string), e);
                if (k74_e != null) {
                    k74_e.c(-3, handler);
                }
                return null;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (XmlPullParserException e4) {
            e = e4;
        }
    }
}
