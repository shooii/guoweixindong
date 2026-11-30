package defpackage;

import android.R$id;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f2$a {
    public static final f2$a P;
    public static final f2$a Q;
    public static final f2$a R;
    public static final f2$a S;
    public static final f2$a T;
    public static final f2$a U;
    public static final f2$a V;
    public final Object a;
    public final int b;
    public final Class c;
    public final i2 d;
    public static final f2$a e = new f2$a(1, null);
    public static final f2$a f = new f2$a(2, null);
    public static final f2$a g = new f2$a(4, null);
    public static final f2$a h = new f2$a(8, null);
    public static final f2$a i = new f2$a(16, null);
    public static final f2$a j = new f2$a(32, null);
    public static final f2$a k = new f2$a(64, null);
    public static final f2$a l = new f2$a(128, null);
    public static final f2$a m = new f2$a(256, (CharSequence) null, i2$b.class);
    public static final f2$a n = new f2$a(512, (CharSequence) null, i2$b.class);
    public static final f2$a o = new f2$a(DataUtil.SIZE_1K, (CharSequence) null, i2$c.class);
    public static final f2$a p = new f2$a(2048, (CharSequence) null, i2$c.class);
    public static final f2$a q = new f2$a(4096, null);
    public static final f2$a r = new f2$a(8192, null);
    public static final f2$a s = new f2$a(16384, null);
    public static final f2$a t = new f2$a(32768, null);
    public static final f2$a u = new f2$a(DataUtil.SIZE_64K, null);
    public static final f2$a v = new f2$a(131072, (CharSequence) null, i2$g.class);
    public static final f2$a w = new f2$a(262144, null);
    public static final f2$a x = new f2$a(524288, null);
    public static final f2$a y = new f2$a(1048576, null);
    public static final f2$a z = new f2$a(2097152, (CharSequence) null, i2$h.class);
    public static final f2$a A = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_SHOW_ON_SCREEN, R$id.accessibilityActionShowOnScreen, null, null, null);
    public static final f2$a B = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_TO_POSITION, R$id.accessibilityActionScrollToPosition, null, null, i2$e.class);
    public static final f2$a C = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_UP, R$id.accessibilityActionScrollUp, null, null, null);
    public static final f2$a D = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_LEFT, R$id.accessibilityActionScrollLeft, null, null, null);
    public static final f2$a E = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_DOWN, R$id.accessibilityActionScrollDown, null, null, null);
    public static final f2$a F = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_SCROLL_RIGHT, R$id.accessibilityActionScrollRight, null, null, null);
    public static final f2$a G = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_PAGE_UP, R$id.accessibilityActionPageUp, null, null, null);
    public static final f2$a H = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_PAGE_DOWN, R$id.accessibilityActionPageDown, null, null, null);
    public static final f2$a I = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_PAGE_LEFT, R$id.accessibilityActionPageLeft, null, null, null);
    public static final f2$a J = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_PAGE_RIGHT, R$id.accessibilityActionPageRight, null, null, null);
    public static final f2$a K = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_CONTEXT_CLICK, R$id.accessibilityActionContextClick, null, null, null);
    public static final f2$a L = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_SET_PROGRESS, R$id.accessibilityActionSetProgress, null, null, i2$f.class);
    public static final f2$a M = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_MOVE_WINDOW, R$id.accessibilityActionMoveWindow, null, null, i2$d.class);
    public static final f2$a N = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_SHOW_TOOLTIP, R$id.accessibilityActionShowTooltip, null, null, null);
    public static final f2$a O = new f2$a(AccessibilityNodeInfo$AccessibilityAction.ACTION_HIDE_TOOLTIP, R$id.accessibilityActionHideTooltip, null, null, null);

    static {
        int i2 = Build$VERSION.SDK_INT;
        P = new f2$a(i2 >= 30 ? z1.a() : null, R$id.accessibilityActionPressAndHold, null, null, null);
        Q = new f2$a(i2 >= 30 ? a2.a() : null, R$id.accessibilityActionImeEnter, null, null, null);
        R = new f2$a(i2 >= 32 ? b2.a() : null, R$id.accessibilityActionDragStart, null, null, null);
        S = new f2$a(i2 >= 32 ? c2.a() : null, R$id.accessibilityActionDragDrop, null, null, null);
        T = new f2$a(i2 >= 32 ? d2.a() : null, R$id.accessibilityActionDragCancel, null, null, null);
        U = new f2$a(i2 >= 33 ? e2.a() : null, R$id.accessibilityActionShowTextSuggestions, null, null, null);
        V = new f2$a(i2 >= 34 ? f2$d.a() : null, R$id.accessibilityActionScrollInDirection, null, null, null);
    }

    public f2$a(Object obj, int i2, CharSequence charSequence, i2 i2Var, Class cls) {
        this.b = i2;
        this.d = i2Var;
        if (obj == null) {
            this.a = new AccessibilityNodeInfo$AccessibilityAction(i2, charSequence);
        } else {
            this.a = obj;
        }
        this.c = cls;
    }

    public f2$a a(CharSequence charSequence, i2 i2Var) {
        return new f2$a(null, this.b, charSequence, i2Var, this.c);
    }

    public int b() {
        return ((AccessibilityNodeInfo$AccessibilityAction) this.a).getId();
    }

    public CharSequence c() {
        return ((AccessibilityNodeInfo$AccessibilityAction) this.a).getLabel();
    }

    public boolean d(View view, Bundle bundle) {
        if (this.d == null) {
            return false;
        }
        Class cls = this.c;
        if (cls != null) {
            try {
                ch5.a(cls.getDeclaredConstructor(null).newInstance(null));
                throw null;
            } catch (Exception e2) {
                Class cls2 = this.c;
                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: ".concat(cls2 == null ? "null" : cls2.getName()), e2);
            }
        }
        return this.d.a(view, null);
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof f2$a)) {
            return false;
        }
        Object obj2 = this.a;
        Object obj3 = ((f2$a) obj).a;
        if (obj2 == null) {
            return obj3 == null;
        }
        return obj2.equals(obj3);
    }

    public int hashCode() {
        Object obj = this.a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
        String strF = f2.f(this.b);
        if (strF.equals("ACTION_UNKNOWN") && c() != null) {
            strF = c().toString();
        }
        sb.append(strF);
        return sb.toString();
    }

    public f2$a(int i2, CharSequence charSequence, i2 i2Var) {
        this(null, i2, charSequence, i2Var, null);
    }

    public f2$a(Object obj) {
        this(obj, 0, null, null, null);
    }

    public f2$a(int i2, CharSequence charSequence, Class cls) {
        this(null, i2, charSequence, null, cls);
    }

    public f2$a(int i2, CharSequence charSequence) {
        this(null, i2, charSequence, null, null);
    }
}
