package defpackage;

import android.R$id;
import android.graphics.Rect;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo$CollectionInfo;
import android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f2 {
    public final AccessibilityNodeInfo a;
    public int b = -1;
    public int c = -1;

    public f2(Object obj) {
        this.a = (AccessibilityNodeInfo) obj;
    }

    public static f2 b0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new f2(accessibilityNodeInfo);
    }

    public static f2 c0(Object obj) {
        if (obj != null) {
            return new f2(obj);
        }
        return null;
    }

    public static String f(int i) {
        if (i == 1) {
            return "ACTION_FOCUS";
        }
        if (i == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case DataUtil.SIZE_1K /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case DataUtil.SIZE_64K /* 65536 */:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R$id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R$id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i) {
                    case R$id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R$id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R$id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R$id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R$id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R$id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R$id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R$id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i) {
                            case R$id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R$id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R$id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R$id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R$id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R$id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R$id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i) {
                                    case R$id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R$id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R$id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R$id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    public static ClickableSpan[] l(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public boolean A() {
        return this.a.isChecked();
    }

    public boolean B() {
        return this.a.isClickable();
    }

    public boolean C() {
        return this.a.isContextClickable();
    }

    public boolean D() {
        return this.a.isEnabled();
    }

    public boolean E() {
        return this.a.isFocusable();
    }

    public boolean F() {
        return this.a.isFocused();
    }

    public boolean G() {
        return g(67108864);
    }

    public boolean H() {
        return this.a.isImportantForAccessibility();
    }

    public boolean I() {
        return this.a.isLongClickable();
    }

    public boolean J() {
        return this.a.isPassword();
    }

    public boolean K() {
        return this.a.isScrollable();
    }

    public boolean L() {
        return this.a.isSelected();
    }

    public boolean M() {
        return Build$VERSION.SDK_INT >= 33 ? f2$c.h(this.a) : g(8388608);
    }

    public boolean N() {
        return this.a.isVisibleToUser();
    }

    public boolean O(int i, Bundle bundle) {
        return this.a.performAction(i, bundle);
    }

    public boolean P(f2$a f2_a) {
        return this.a.removeAction((AccessibilityNodeInfo$AccessibilityAction) f2_a.a);
    }

    public void Q(CharSequence charSequence) {
        this.a.setClassName(charSequence);
    }

    public void R(boolean z) {
        this.a.setClickable(z);
    }

    public void S(Object obj) {
        this.a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo$CollectionInfo) ((f2$e) obj).a);
    }

    public void T(Object obj) {
        this.a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo$CollectionItemInfo) ((f2$f) obj).a);
    }

    public void U(boolean z) {
        this.a.setHeading(z);
    }

    public void V(CharSequence charSequence) {
        this.a.setPaneTitle(charSequence);
    }

    public void W(CharSequence charSequence) {
        this.a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public void X(boolean z) {
        this.a.setScreenReaderFocusable(z);
    }

    public void Y(boolean z) {
        this.a.setScrollable(z);
    }

    public void Z(CharSequence charSequence) {
        int i = Build$VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        if (i >= 30) {
            f2$b.c(accessibilityNodeInfo, charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public void a(int i) {
        this.a.addAction(i);
    }

    public AccessibilityNodeInfo a0() {
        return this.a;
    }

    public void b(f2$a f2_a) {
        this.a.addAction((AccessibilityNodeInfo$AccessibilityAction) f2_a.a);
    }

    public final List d(String str) {
        ArrayList<Integer> integerArrayList = this.a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public List e() {
        List<AccessibilityNodeInfo$AccessibilityAction> actionList = this.a.getActionList();
        if (actionList == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new f2$a(actionList.get(i)));
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f2)) {
            return false;
        }
        f2 f2Var = (f2) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        AccessibilityNodeInfo accessibilityNodeInfo2 = f2Var.a;
        if (accessibilityNodeInfo == null) {
            if (accessibilityNodeInfo2 != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(accessibilityNodeInfo2)) {
            return false;
        }
        return this.c == f2Var.c && this.b == f2Var.b;
    }

    public final boolean g(int i) {
        Bundle bundleP = p();
        return bundleP != null && (bundleP.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i) == i;
    }

    public void h(Rect rect) {
        this.a.getBoundsInParent(rect);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public void i(Rect rect) {
        this.a.getBoundsInScreen(rect);
    }

    public void j(Rect rect) {
        int i = Build$VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        if (i >= 34) {
            f2$d.b(accessibilityNodeInfo, rect);
            return;
        }
        Rect rect2 = (Rect) accessibilityNodeInfo.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public CharSequence k() {
        return this.a.getClassName();
    }

    public CharSequence m() {
        int i = Build$VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        return i >= 34 ? f2$d.c(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public CharSequence n() {
        return this.a.getContentDescription();
    }

    public CharSequence o() {
        return this.a.getError();
    }

    public Bundle p() {
        return this.a.getExtras();
    }

    public int q() {
        return this.a.getMaxTextLength();
    }

    public CharSequence r() {
        return this.a.getPackageName();
    }

    public CharSequence s() {
        int i = Build$VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        return i >= 30 ? f2$b.b(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public CharSequence t() {
        if (!x()) {
            return this.a.getText();
        }
        List listD = d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listD2 = d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listD3 = d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listD4 = d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.a.getText(), 0, this.a.getText().length()));
        for (int i = 0; i < listD.size(); i++) {
            spannableString.setSpan(new w1(((Integer) listD4.get(i)).intValue(), this, p().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listD.get(i)).intValue(), ((Integer) listD2.get(i)).intValue(), ((Integer) listD3.get(i)).intValue());
        }
        return spannableString;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        h(rect);
        sb.append("; boundsInParent: " + rect);
        i(rect);
        sb.append("; boundsInScreen: " + rect);
        j(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(r());
        sb.append("; className: ");
        sb.append(k());
        sb.append("; text: ");
        sb.append(t());
        sb.append("; error: ");
        sb.append(o());
        sb.append("; maxTextLength: ");
        sb.append(q());
        sb.append("; stateDescription: ");
        sb.append(s());
        sb.append("; contentDescription: ");
        sb.append(n());
        sb.append("; tooltipText: ");
        sb.append(u());
        sb.append("; viewIdResName: ");
        sb.append(w());
        sb.append("; uniqueId: ");
        sb.append(v());
        sb.append("; checkable: ");
        sb.append(z());
        sb.append("; checked: ");
        sb.append(A());
        sb.append("; focusable: ");
        sb.append(E());
        sb.append("; focused: ");
        sb.append(F());
        sb.append("; selected: ");
        sb.append(L());
        sb.append("; clickable: ");
        sb.append(B());
        sb.append("; longClickable: ");
        sb.append(I());
        sb.append("; contextClickable: ");
        sb.append(C());
        sb.append("; enabled: ");
        sb.append(D());
        sb.append("; password: ");
        sb.append(J());
        sb.append("; scrollable: " + K());
        sb.append("; containerTitle: ");
        sb.append(m());
        sb.append("; granularScrollingSupported: ");
        sb.append(G());
        sb.append("; importantForAccessibility: ");
        sb.append(H());
        sb.append("; visible: ");
        sb.append(N());
        sb.append("; isTextSelectable: ");
        sb.append(M());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(y());
        sb.append("; [");
        List listE = e();
        for (int i = 0; i < listE.size(); i++) {
            f2$a f2_a = (f2$a) listE.get(i);
            String strF = f(f2_a.b());
            if (strF.equals("ACTION_UNKNOWN") && f2_a.c() != null) {
                strF = f2_a.c().toString();
            }
            sb.append(strF);
            if (i != listE.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public CharSequence u() {
        return this.a.getTooltipText();
    }

    public String v() {
        int i = Build$VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        return i >= 33 ? f2$c.g(accessibilityNodeInfo) : accessibilityNodeInfo.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public String w() {
        return this.a.getViewIdResourceName();
    }

    public final boolean x() {
        return !d("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    public boolean y() {
        return Build$VERSION.SDK_INT >= 34 ? f2$d.f(this.a) : g(64);
    }

    public boolean z() {
        return this.a.isCheckable();
    }

    public f2(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.a = accessibilityNodeInfo;
    }

    public void c(CharSequence charSequence, View view) {
    }
}
