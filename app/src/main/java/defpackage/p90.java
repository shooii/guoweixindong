package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p90 extends a35 {
    public static final String[] L = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property M = new p90$b(PointF.class, "boundsOrigin");
    public static final Property N = new p90$c(PointF.class, "topLeft");
    public static final Property O = new p90$d(PointF.class, "bottomRight");
    public static final Property P = new p90$e(PointF.class, "bottomRight");
    public static final Property Q = new p90$f(PointF.class, "topLeft");
    public static final Property R = new p90$g(PointF.class, "position");
    public static c44 S = new c44();
    public int[] I = new int[2];
    public boolean J = false;
    public boolean K = false;

    @Override // defpackage.a35
    public String[] C() {
        return L;
    }

    public final void d0(j35 j35Var) {
        View view = j35Var.b;
        if (!va5.O(view) && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        j35Var.a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        j35Var.a.put("android:changeBounds:parent", j35Var.b.getParent());
        if (this.K) {
            j35Var.b.getLocationInWindow(this.I);
            j35Var.a.put("android:changeBounds:windowX", Integer.valueOf(this.I[0]));
            j35Var.a.put("android:changeBounds:windowY", Integer.valueOf(this.I[1]));
        }
        if (this.J) {
            j35Var.a.put("android:changeBounds:clip", va5.r(view));
        }
    }

    public final boolean e0(View view, View view2) {
        if (!this.K) {
            return true;
        }
        j35 j35VarS = s(view, true);
        if (j35VarS == null) {
            return view == view2;
        }
        return view2 == j35VarS.b;
    }

    @Override // defpackage.a35
    public void f(j35 j35Var) {
        d0(j35Var);
    }

    @Override // defpackage.a35
    public void i(j35 j35Var) {
        d0(j35Var);
    }

    @Override // defpackage.a35
    public Animator m(ViewGroup viewGroup, j35 j35Var, j35 j35Var2) {
        Animator animator;
        int i;
        int i2;
        Rect rect;
        View view;
        ObjectAnimator objectAnimator;
        Animator animatorC;
        if (j35Var == null || j35Var2 == null) {
            return null;
        }
        Map map = j35Var.a;
        Map map2 = j35Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view2 = j35Var2.b;
        boolean zE0 = e0(viewGroup2, viewGroup3);
        Map map3 = j35Var.a;
        if (zE0) {
            Rect rect2 = (Rect) map3.get("android:changeBounds:bounds");
            Rect rect3 = (Rect) j35Var2.a.get("android:changeBounds:bounds");
            int i3 = rect2.left;
            int i4 = rect3.left;
            int i5 = rect2.top;
            int i6 = rect3.top;
            int i7 = rect2.right;
            int i8 = rect3.right;
            int i9 = rect2.bottom;
            int i10 = rect3.bottom;
            int i11 = i7 - i3;
            animator = null;
            int i12 = i9 - i5;
            int i13 = i8 - i4;
            int i14 = i10 - i6;
            Rect rect4 = (Rect) j35Var.a.get("android:changeBounds:clip");
            Rect rect5 = (Rect) j35Var2.a.get("android:changeBounds:clip");
            if ((i11 == 0 || i12 == 0) && (i13 == 0 || i14 == 0)) {
                i = 0;
            } else {
                i = (i3 == i4 && i5 == i6) ? 0 : 1;
                if (i7 != i8 || i9 != i10) {
                    i++;
                }
            }
            if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
                i++;
            }
            if (i > 0) {
                if (this.J) {
                    kc5.f(view2, i3, i5, Math.max(i11, i13) + i3, Math.max(i12, i14) + i5);
                    ObjectAnimator objectAnimatorA = (i3 == i4 && i5 == i6) ? null : z53.a(view2, R, u().a(i3, i5, i4, i6));
                    if (rect4 == null) {
                        i2 = 0;
                        rect = new Rect(0, 0, i11, i12);
                    } else {
                        i2 = 0;
                        rect = rect4;
                    }
                    Rect rect6 = rect5 == null ? new Rect(i2, i2, i13, i14) : rect5;
                    if (rect.equals(rect6)) {
                        view = view2;
                        objectAnimator = null;
                    } else {
                        va5.i0(view2, rect);
                        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(view2, "clipBounds", S, rect, rect6);
                        p90$i p90_i = new p90$i(this, view2, rect5, i4, i6, i8, i10);
                        view = view2;
                        objectAnimatorOfObject.addListener(p90_i);
                        objectAnimator = objectAnimatorOfObject;
                    }
                    animatorC = i35.c(objectAnimatorA, objectAnimator);
                } else {
                    kc5.f(view2, i3, i5, i7, i9);
                    if (i != 2) {
                        animatorC = (i3 == i4 && i5 == i6) ? z53.a(view2, P, u().a(i7, i9, i8, i10)) : z53.a(view2, Q, u().a(i3, i5, i4, i6));
                    } else if (i11 == i13 && i12 == i14) {
                        animatorC = z53.a(view2, R, u().a(i3, i5, i4, i6));
                    } else {
                        p90$k p90_k = new p90$k(view2);
                        ObjectAnimator objectAnimatorA2 = z53.a(p90_k, N, u().a(i3, i5, i4, i6));
                        ObjectAnimator objectAnimatorA3 = z53.a(p90_k, O, u().a(i7, i9, i8, i10));
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                        animatorSet.addListener(new p90$h(this, p90_k));
                        animatorC = animatorSet;
                    }
                    view = view2;
                }
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    fb5.b(viewGroup4, true);
                    a(new p90$j(this, viewGroup4));
                }
                return animatorC;
            }
        } else {
            animator = null;
            int iIntValue = ((Integer) map3.get("android:changeBounds:windowX")).intValue();
            int iIntValue2 = ((Integer) j35Var.a.get("android:changeBounds:windowY")).intValue();
            int iIntValue3 = ((Integer) j35Var2.a.get("android:changeBounds:windowX")).intValue();
            int iIntValue4 = ((Integer) j35Var2.a.get("android:changeBounds:windowY")).intValue();
            if (iIntValue != iIntValue3 || iIntValue2 != iIntValue4) {
                viewGroup.getLocationInWindow(this.I);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view2.getWidth(), view2.getHeight(), Bitmap$Config.ARGB_8888);
                view2.draw(new Canvas(bitmapCreateBitmap));
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                float fC = kc5.c(view2);
                kc5.g(view2, BitmapDescriptorFactory.HUE_RED);
                kc5.b(viewGroup).a(bitmapDrawable);
                zp3 zp3VarU = u();
                int[] iArr = this.I;
                int i15 = iArr[0];
                int i16 = iArr[1];
                ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(bitmapDrawable, fz3.a(M, zp3VarU.a(iIntValue - i15, iIntValue2 - i16, iIntValue3 - i15, iIntValue4 - i16)));
                objectAnimatorOfPropertyValuesHolder.addListener(new p90$a(this, viewGroup, bitmapDrawable, view2, fC));
                return objectAnimatorOfPropertyValuesHolder;
            }
        }
        return animator;
    }
}
