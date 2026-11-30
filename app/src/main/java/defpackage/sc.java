package defpackage;

import android.R$attr;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.bluetrum.devicemanager.cmd.Command;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sc {
    public static final Class[] b = {Context.class, AttributeSet.class};
    public static final int[] c = {R$attr.onClick};
    public static final int[] d = {R$attr.accessibilityHeading};
    public static final int[] e = {R$attr.accessibilityPaneTitle};
    public static final int[] f = {R$attr.screenReaderFocusable};
    public static final String[] g = {"android.widget.", "android.view.", "android.webkit."};
    public static final sh4 h = new sh4();
    public final Object[] a = new Object[2];

    public static Context u(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a34.m3, 0, 0);
        int resourceId = z ? typedArrayObtainStyledAttributes.getResourceId(a34.n3, 0) : 0;
        if (z2 && resourceId == 0) {
            resourceId = typedArrayObtainStyledAttributes.getResourceId(a34.o3, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        return (resourceId == 0 || ((context instanceof ok0) && ((ok0) context).c() == resourceId)) ? context : new ok0(context, resourceId);
    }

    public final void b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && va5.J(view)) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new sc$a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public eb c(Context context, AttributeSet attributeSet) {
        return new eb(context, attributeSet);
    }

    public gb d(Context context, AttributeSet attributeSet) {
        return new gb(context, attributeSet);
    }

    public ib e(Context context, AttributeSet attributeSet) {
        return new ib(context, attributeSet);
    }

    public jb f(Context context, AttributeSet attributeSet) {
        return new jb(context, attributeSet);
    }

    public vb g(Context context, AttributeSet attributeSet) {
        return new vb(context, attributeSet);
    }

    public zb h(Context context, AttributeSet attributeSet) {
        return new zb(context, attributeSet);
    }

    public bc i(Context context, AttributeSet attributeSet) {
        return new bc(context, attributeSet);
    }

    public cc j(Context context, AttributeSet attributeSet) {
        return new cc(context, attributeSet);
    }

    public fc k(Context context, AttributeSet attributeSet) {
        return new fc(context, attributeSet);
    }

    public gc l(Context context, AttributeSet attributeSet) {
        return new gc(context, attributeSet);
    }

    public jc m(Context context, AttributeSet attributeSet) {
        return new jc(context, attributeSet);
    }

    public lc n(Context context, AttributeSet attributeSet) {
        return new lc(context, attributeSet);
    }

    public oc o(Context context, AttributeSet attributeSet) {
        return new oc(context, attributeSet);
    }

    public qc p(Context context, AttributeSet attributeSet) {
        return new qc(context, attributeSet);
    }

    public View q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final View r(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View viewL;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = u(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = qz4.b(context2);
        }
        str.getClass();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    b2 = 0;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    b2 = 1;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    b2 = 2;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    b2 = 3;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    b2 = 4;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    b2 = 5;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    b2 = 6;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    b2 = 7;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    b2 = 8;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    b2 = 9;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    b2 = 10;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    b2 = Command.INFO_AUTO_ANSWER;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    b2 = 12;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    b2 = Command.INFO_IS_TWS;
                }
                break;
        }
        switch (b2) {
            case 0:
                viewL = l(context2, attributeSet);
                v(viewL, str);
                break;
            case 1:
                viewL = f(context2, attributeSet);
                v(viewL, str);
                break;
            case 2:
                viewL = j(context2, attributeSet);
                v(viewL, str);
                break;
            case 3:
                viewL = o(context2, attributeSet);
                v(viewL, str);
                break;
            case 4:
                viewL = h(context2, attributeSet);
                v(viewL, str);
                break;
            case 5:
                viewL = m(context2, attributeSet);
                v(viewL, str);
                break;
            case 6:
                viewL = n(context2, attributeSet);
                v(viewL, str);
                break;
            case 7:
                viewL = k(context2, attributeSet);
                v(viewL, str);
                break;
            case 8:
                viewL = p(context2, attributeSet);
                v(viewL, str);
                break;
            case 9:
                viewL = i(context2, attributeSet);
                v(viewL, str);
                break;
            case 10:
                viewL = c(context2, attributeSet);
                v(viewL, str);
                break;
            case 11:
                viewL = e(context2, attributeSet);
                v(viewL, str);
                break;
            case 12:
                viewL = g(context2, attributeSet);
                v(viewL, str);
                break;
            case 13:
                viewL = d(context2, attributeSet);
                v(viewL, str);
                break;
            default:
                viewL = q(context2, str, attributeSet);
                break;
        }
        if (viewL == null && context != context2) {
            viewL = t(context2, str, attributeSet);
        }
        if (viewL != null) {
            b(viewL, attributeSet);
            a(context2, viewL, attributeSet);
        }
        return viewL;
    }

    public final View s(Context context, String str, String str2) {
        String str3;
        sh4 sh4Var = h;
        Constructor constructor = (Constructor) sh4Var.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(b);
            sh4Var.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.a);
    }

    public final View t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return s(context, str, null);
            }
            int i = 0;
            while (true) {
                String[] strArr = g;
                if (i >= strArr.length) {
                    return null;
                }
                View viewS = s(context, str, strArr[i]);
                if (viewS != null) {
                    return viewS;
                }
                i++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    public final void v(View view, String str) {
        if (view != null) {
            return;
        }
        rc.a(getClass().getName(), " asked to inflate view for <", str, ">, but returned null");
    }

    public final void a(Context context, View view, AttributeSet attributeSet) {
    }
}
