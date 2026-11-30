package defpackage;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class dd5 extends a35 {
    public static final String[] J = {"android:visibility:visibility", "android:visibility:parent"};
    public int I = 3;

    private void d0(j35 j35Var) {
        j35Var.a.put("android:visibility:visibility", Integer.valueOf(j35Var.b.getVisibility()));
        j35Var.a.put("android:visibility:parent", j35Var.b.getParent());
        int[] iArr = new int[2];
        j35Var.b.getLocationOnScreen(iArr);
        j35Var.a.put("android:visibility:screenLocation", iArr);
    }

    @Override // defpackage.a35
    public String[] C() {
        return J;
    }

    @Override // defpackage.a35
    public boolean E(j35 j35Var, j35 j35Var2) {
        if (j35Var == null && j35Var2 == null) {
            return false;
        }
        if (j35Var != null && j35Var2 != null && j35Var2.a.containsKey("android:visibility:visibility") != j35Var.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        dd5$c dd5_cE0 = e0(j35Var, j35Var2);
        return dd5_cE0.a && (dd5_cE0.c == 0 || dd5_cE0.d == 0);
    }

    public final dd5$c e0(j35 j35Var, j35 j35Var2) {
        dd5$c dd5_c = new dd5$c();
        dd5_c.a = false;
        dd5_c.b = false;
        if (j35Var == null || !j35Var.a.containsKey("android:visibility:visibility")) {
            dd5_c.c = -1;
            dd5_c.e = null;
        } else {
            dd5_c.c = ((Integer) j35Var.a.get("android:visibility:visibility")).intValue();
            dd5_c.e = (ViewGroup) j35Var.a.get("android:visibility:parent");
        }
        if (j35Var2 == null || !j35Var2.a.containsKey("android:visibility:visibility")) {
            dd5_c.d = -1;
            dd5_c.f = null;
        } else {
            dd5_c.d = ((Integer) j35Var2.a.get("android:visibility:visibility")).intValue();
            dd5_c.f = (ViewGroup) j35Var2.a.get("android:visibility:parent");
        }
        if (j35Var != null && j35Var2 != null) {
            int i = dd5_c.c;
            int i2 = dd5_c.d;
            if (i != i2 || dd5_c.e != dd5_c.f) {
                if (i != i2) {
                    if (i == 0) {
                        dd5_c.b = false;
                        dd5_c.a = true;
                        return dd5_c;
                    }
                    if (i2 == 0) {
                        dd5_c.b = true;
                        dd5_c.a = true;
                        return dd5_c;
                    }
                } else {
                    if (dd5_c.f == null) {
                        dd5_c.b = false;
                        dd5_c.a = true;
                        return dd5_c;
                    }
                    if (dd5_c.e == null) {
                        dd5_c.b = true;
                        dd5_c.a = true;
                        return dd5_c;
                    }
                }
            }
        } else {
            if (j35Var == null && dd5_c.d == 0) {
                dd5_c.b = true;
                dd5_c.a = true;
                return dd5_c;
            }
            if (j35Var2 == null && dd5_c.c == 0) {
                dd5_c.b = false;
                dd5_c.a = true;
            }
        }
        return dd5_c;
    }

    @Override // defpackage.a35
    public void f(j35 j35Var) {
        d0(j35Var);
    }

    public Animator f0(ViewGroup viewGroup, j35 j35Var, int i, j35 j35Var2, int i2) {
        if ((this.I & 1) != 1 || j35Var2 == null) {
            return null;
        }
        if (j35Var == null) {
            View view = (View) j35Var2.b.getParent();
            if (e0(s(view, false), D(view, false)).a) {
                return null;
            }
        }
        return g0(viewGroup, j35Var2.b, j35Var, j35Var2);
    }

    public abstract Animator g0(ViewGroup viewGroup, View view, j35 j35Var, j35 j35Var2);

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator h0(ViewGroup viewGroup, j35 j35Var, int i, j35 j35Var2, int i2) {
        View view;
        boolean z;
        View view2;
        boolean z2;
        if ((this.I & 2) != 2 || j35Var == null) {
            return null;
        }
        View view3 = j35Var.b;
        View viewA = j35Var2 != null ? j35Var2.b : null;
        View view4 = (View) view3.getTag(d14.a);
        if (view4 != null) {
            view2 = null;
            z2 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z = false;
                } else {
                    viewA = null;
                    view = null;
                    z = true;
                }
            } else if (i2 == 4 || view3 == viewA) {
                view = viewA;
                z = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z = true;
            }
            if (z) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (e0(D(view5, true), s(view5, true)).a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.v) {
                            }
                        } else {
                            viewA = i35.a(viewGroup, view3, view5);
                        }
                    }
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                    z2 = false;
                }
                view2 = view;
                z2 = false;
                view4 = view3;
            } else {
                View view7 = view;
                view4 = viewA;
                view2 = view7;
                z2 = false;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            kc5.h(view2, 0);
            Animator animatorI0 = i0(viewGroup, view2, j35Var, j35Var2);
            if (animatorI0 == null) {
                kc5.h(view2, visibility);
                return animatorI0;
            }
            dd5$b dd5_b = new dd5$b(view2, i2, true);
            animatorI0.addListener(dd5_b);
            ia.a(animatorI0, dd5_b);
            a(dd5_b);
            return animatorI0;
        }
        if (!z2) {
            int[] iArr = (int[]) j35Var.a.get("android:visibility:screenLocation");
            int i3 = iArr[0];
            int i4 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i3 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i4 - iArr2[1]) - view4.getTop());
            fb5.a(viewGroup).c(view4);
        }
        Animator animatorI1 = i0(viewGroup, view4, j35Var, j35Var2);
        if (!z2) {
            if (animatorI1 == null) {
                fb5.a(viewGroup).d(view4);
                return animatorI1;
            }
            view3.setTag(d14.a, view4);
            a(new dd5$a(this, viewGroup, view4, view3));
        }
        return animatorI1;
    }

    @Override // defpackage.a35
    public void i(j35 j35Var) {
        d0(j35Var);
    }

    public abstract Animator i0(ViewGroup viewGroup, View view, j35 j35Var, j35 j35Var2);

    public void j0(int i) {
        if ((i & (-4)) == 0) {
            this.I = i;
        } else {
            xm5.a("Only MODE_IN and MODE_OUT flags are allowed");
        }
    }

    @Override // defpackage.a35
    public Animator m(ViewGroup viewGroup, j35 j35Var, j35 j35Var2) {
        dd5$c dd5_cE0 = e0(j35Var, j35Var2);
        if (!dd5_cE0.a) {
            return null;
        }
        if (dd5_cE0.e == null && dd5_cE0.f == null) {
            return null;
        }
        boolean z = dd5_cE0.b;
        int i = dd5_cE0.c;
        return z ? f0(viewGroup, j35Var, i, j35Var2, dd5_cE0.d) : h0(viewGroup, j35Var, i, j35Var2, dd5_cE0.d);
    }
}
