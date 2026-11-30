package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.View$AccessibilityDelegate;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class x1$a extends View$AccessibilityDelegate {
    public final x1 a;

    public x1$a(x1 x1Var) {
        this.a = x1Var;
    }

    @Override // android.view.View$AccessibilityDelegate
    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.a.a(view, accessibilityEvent);
    }

    @Override // android.view.View$AccessibilityDelegate
    public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        g2 g2VarB = this.a.b(view);
        if (g2VarB != null) {
            return (AccessibilityNodeProvider) g2VarB.a();
        }
        return null;
    }

    @Override // android.view.View$AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.a.f(view, accessibilityEvent);
    }

    @Override // android.view.View$AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        f2 f2VarB0 = f2.b0(accessibilityNodeInfo);
        f2VarB0.X(va5.P(view));
        f2VarB0.U(va5.M(view));
        f2VarB0.V(va5.m(view));
        f2VarB0.Z(va5.E(view));
        this.a.g(view, f2VarB0);
        f2VarB0.c(accessibilityNodeInfo.getText(), view);
        List listC = x1.c(view);
        for (int i = 0; i < listC.size(); i++) {
            f2VarB0.b((f2$a) listC.get(i));
        }
    }

    @Override // android.view.View$AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.a.h(view, accessibilityEvent);
    }

    @Override // android.view.View$AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.a.i(viewGroup, view, accessibilityEvent);
    }

    @Override // android.view.View$AccessibilityDelegate
    public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        return this.a.j(view, i, bundle);
    }

    @Override // android.view.View$AccessibilityDelegate
    public void sendAccessibilityEvent(View view, int i) {
        this.a.l(view, i);
    }

    @Override // android.view.View$AccessibilityDelegate
    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.a.m(view, accessibilityEvent);
    }
}
