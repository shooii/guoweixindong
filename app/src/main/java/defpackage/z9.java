package defpackage;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class z9 {
    public static final ViewGroup$MarginLayoutParams b;
    public LinearLayoutManager a;

    static {
        ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = new ViewGroup$MarginLayoutParams(-1, -1);
        b = viewGroup$MarginLayoutParams;
        viewGroup$MarginLayoutParams.setMargins(0, 0, 0, 0);
    }

    public z9(LinearLayoutManager linearLayoutManager) {
        this.a = linearLayoutManager;
    }

    public static boolean c(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null && layoutTransition.isChangingLayout()) {
                return true;
            }
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (c(viewGroup.getChildAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean a() {
        int top;
        int i;
        int bottom;
        int i2;
        int iJ = this.a.J();
        if (iJ == 0) {
            return true;
        }
        boolean z = this.a.l2() == 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iJ, 2);
        for (int i3 = 0; i3 < iJ; i3++) {
            View viewI = this.a.I(i3);
            if (viewI == null) {
                uk5.a("null view contained in the view hierarchy");
                return false;
            }
            ViewGroup$LayoutParams layoutParams = viewI.getLayoutParams();
            ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = layoutParams instanceof ViewGroup$MarginLayoutParams ? (ViewGroup$MarginLayoutParams) layoutParams : b;
            int[] iArr2 = iArr[i3];
            if (z) {
                top = viewI.getLeft();
                i = viewGroup$MarginLayoutParams.leftMargin;
            } else {
                top = viewI.getTop();
                i = viewGroup$MarginLayoutParams.topMargin;
            }
            iArr2[0] = top - i;
            int[] iArr3 = iArr[i3];
            if (z) {
                bottom = viewI.getRight();
                i2 = viewGroup$MarginLayoutParams.rightMargin;
            } else {
                bottom = viewI.getBottom();
                i2 = viewGroup$MarginLayoutParams.bottomMargin;
            }
            iArr3[1] = bottom + i2;
        }
        Arrays.sort(iArr, new z9$a(this));
        for (int i4 = 1; i4 < iJ; i4++) {
            if (iArr[i4 - 1][1] != iArr[i4][0]) {
                return false;
            }
        }
        int[] iArr4 = iArr[0];
        int i5 = iArr4[1];
        int i6 = iArr4[0];
        return i6 <= 0 && iArr[iJ - 1][1] >= i5 - i6;
    }

    public final boolean b() {
        int iJ = this.a.J();
        for (int i = 0; i < iJ; i++) {
            if (c(this.a.I(i))) {
                return true;
            }
        }
        return false;
    }

    public boolean d() {
        return (!a() || this.a.J() <= 1) && b();
    }
}
