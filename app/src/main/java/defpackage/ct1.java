package defpackage;

import android.R$attr;
import android.R$style;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources$NotFoundException;
import android.content.res.TypedArray;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ct1 {
    public static int a(ws1 ws1Var, boolean z, boolean z2) {
        if (z2) {
            return z ? ws1Var.M() : ws1Var.N();
        }
        return z ? ws1Var.w() : ws1Var.z();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0071 A[Catch: RuntimeException -> 0x0077, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x0077, blocks: (B:32:0x006b, B:34:0x0071), top: B:45:0x006b }] */
    public static ct1$a b(Context context, ws1 ws1Var, boolean z, boolean z2) {
        Animator animatorLoadAnimator;
        int I = ws1Var.I();
        int iA = a(ws1Var, z, z2);
        ws1Var.B1(0, 0, 0, 0);
        ViewGroup viewGroup = ws1Var.H;
        if (viewGroup != null && viewGroup.getTag(m14.c) != null) {
            ws1Var.H.setTag(m14.c, null);
        }
        ViewGroup viewGroup2 = ws1Var.H;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationU0 = ws1Var.u0(I, z, iA);
        if (animationU0 != null) {
            return new ct1$a(animationU0);
        }
        Animator animatorV0 = ws1Var.v0(I, z, iA);
        if (animatorV0 != null) {
            return new ct1$a(animatorV0);
        }
        if (iA == 0 && I != 0) {
            iA = d(context, I, z);
        }
        if (iA != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iA));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation != null) {
                        return new ct1$a(animationLoadAnimation);
                    }
                } catch (Resources$NotFoundException e) {
                    throw e;
                } catch (RuntimeException unused) {
                    try {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                        if (animatorLoadAnimator != null) {
                            return new ct1$a(animatorLoadAnimator);
                        }
                    } catch (RuntimeException e2) {
                        if (zEquals) {
                            throw e2;
                        }
                        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iA);
                        if (animationLoadAnimation2 != null) {
                            return new ct1$a(animationLoadAnimation2);
                        }
                    }
                }
            } else {
                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                if (animatorLoadAnimator != null) {
                    return new ct1$a(animatorLoadAnimator);
                }
            }
        }
        return null;
    }

    public static int c(Context context, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R$style.Animation.Activity, new int[]{i});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int d(Context context, int i, boolean z) {
        if (i == 4097) {
            return z ? c04.e : c04.f;
        }
        if (i == 8194) {
            return z ? c04.a : c04.b;
        }
        if (i == 8197) {
            return z ? c(context, R$attr.activityCloseEnterAnimation) : c(context, R$attr.activityCloseExitAnimation);
        }
        if (i == 4099) {
            return z ? c04.c : c04.d;
        }
        if (i != 4100) {
            return -1;
        }
        return z ? c(context, R$attr.activityOpenEnterAnimation) : c(context, R$attr.activityOpenExitAnimation);
    }
}
