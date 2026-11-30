package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$MarginLayoutParams;
import android.view.WindowManager;
import android.view.WindowManager$LayoutParams;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Arrays;
import java.util.Collections;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.component.TransparentHoleView;
import net.bitdynamic.bitdynamicapp.component.VerticalDashedLineView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class nl3 {
    public int b;
    public Activity e;
    public WindowManager g;
    public FrameLayout h;
    public nl3$a i;
    public int a = 20;
    public int c = 0;
    public int d = 0;
    public View f = null;
    public boolean j = false;

    public nl3(Activity activity) {
        this.b = 0;
        this.e = activity;
        this.b = g85.m(activity);
        this.g = (WindowManager) activity.getSystemService("window");
    }

    public static /* synthetic */ void a(nl3 nl3Var, pl3 pl3Var, View view) {
        nl3Var.h(pl3Var, view);
    }

    public static /* synthetic */ void b(nl3 nl3Var, int[] iArr, pl3 pl3Var) {
        nl3Var.g(iArr, pl3Var);
    }

    public static /* synthetic */ boolean d(nl3 nl3Var, int i, int i2, int i3, int i4, pl3 pl3Var, View view, MotionEvent motionEvent) {
        return nl3Var.i(i, i2, i3, i4, pl3Var, view, motionEvent);
    }

    public final void e(pl3 pl3Var) {
        try {
            if (pl3Var.c() == null) {
                return;
            }
            int[] iArr = new int[2];
            pl3Var.c().getLocationOnScreen(iArr);
            pl3Var.c().getLocationInWindow(new int[2]);
            this.h.post(new il3(this, iArr, pl3Var));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void f() {
        try {
            if (Build$VERSION.SDK_INT >= 30) {
                Rect bounds = this.g.getCurrentWindowMetrics().getBounds();
                this.c = bounds.height();
                this.d = bounds.width();
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                this.g.getDefaultDisplay().getRealMetrics(displayMetrics);
                this.c = displayMetrics.heightPixels;
                this.d = displayMetrics.widthPixels;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void g(int[] iArr, pl3 pl3Var) {
        if (this.h.getHeight() == this.c) {
            this.b = 0;
        }
        int i = iArr[0];
        int i2 = this.a;
        int i3 = i - i2;
        int i4 = (iArr[1] - this.b) - i2;
        int width = i + pl3Var.c().getWidth() + this.a;
        int height = ((iArr[1] + pl3Var.c().getHeight()) - this.b) + this.a;
        if (pl3Var.d() != null) {
            int[] iArr2 = new int[2];
            pl3Var.d().getLocationOnScreen(iArr2);
            height = ((iArr2[1] + pl3Var.d().getHeight()) - this.b) + this.a;
        }
        n(this.c, i3, i4, width, height, pl3Var);
    }

    public final /* synthetic */ void h(pl3 pl3Var, View view) {
        j(pl3Var);
    }

    public final /* synthetic */ boolean i(int i, int i2, int i3, int i4, pl3 pl3Var, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            float rawX = motionEvent.getRawX();
            float rawY = (motionEvent.getRawY() - this.b) - this.a;
            if (rawX >= i && rawX <= i2 && rawY >= i3 && rawY <= i4) {
                return false;
            }
            j(pl3Var);
        }
        return true;
    }

    public final void j(pl3 pl3Var) {
        try {
            if (pl3Var.b() != null) {
                e(pl3Var.b());
                return;
            }
            new Handler(Looper.getMainLooper()).post(new ml3(this));
            nl3$a nl3_a = this.i;
            if (nl3_a != null) {
                nl3_a.onFinish();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean k() {
        try {
            FrameLayout frameLayout = this.h;
            if (frameLayout == null) {
                return false;
            }
            this.g.removeViewImmediate(frameLayout);
            this.h = null;
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public void l(nl3$a nl3_a) {
        this.i = nl3_a;
    }

    public void m(int i) {
        this.a = i;
    }

    public final void n(int i, int i2, int i3, int i4, int i5, pl3 pl3Var) {
        int i6;
        try {
            View viewInflate = this.e.getLayoutInflater().inflate(R$layout.p0, (ViewGroup) null);
            this.f = viewInflate;
            TransparentHoleView transparentHoleViewFindViewById = viewInflate.findViewById(R$id.l6);
            LinearLayout linearLayout = (LinearLayout) this.f.findViewById(R$id.c3);
            VerticalDashedLineView verticalDashedLineViewFindViewById = this.f.findViewById(R$id.v9);
            TextView textView = (TextView) this.f.findViewById(R$id.n7);
            if (!TextUtils.isEmpty(pl3Var.a())) {
                textView.setText(pl3Var.a());
            }
            ((LinearLayout) this.f.findViewById(R$id.y3)).setOnClickListener(new jl3(this, pl3Var));
            transparentHoleViewFindViewById.setOnTouchListener(new kl3(this, i2, i4, i3, i5, pl3Var));
            linearLayout.setOnClickListener(new ll3());
            RectF rectF = new RectF(i2, i3, i4, i5);
            if (this.j) {
                transparentHoleViewFindViewById.setCircleHoleRect(rectF);
            } else {
                transparentHoleViewFindViewById.setHoleRect(rectF);
            }
            ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) linearLayout.getLayoutParams();
            ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams2 = (ViewGroup$MarginLayoutParams) verticalDashedLineViewFindViewById.getLayoutParams();
            int i7 = viewGroup$MarginLayoutParams.height;
            int i8 = viewGroup$MarginLayoutParams2.height;
            int i9 = i5 + i8;
            if (i <= i5 + i7 + i8 + 150) {
                i6 = i3 - i8;
                i9 = i6 - i7;
            } else {
                i6 = i5;
            }
            viewGroup$MarginLayoutParams2.topMargin = i6;
            viewGroup$MarginLayoutParams2.leftMargin = i2 + ((i4 - i2) / 2);
            verticalDashedLineViewFindViewById.setLayoutParams(viewGroup$MarginLayoutParams2);
            viewGroup$MarginLayoutParams.topMargin = i9;
            linearLayout.setLayoutParams(viewGroup$MarginLayoutParams);
            this.h.removeAllViews();
            this.h.addView(this.f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void o(pl3 pl3Var) {
        try {
            if (this.e == null) {
                return;
            }
            p(true);
            WindowManager$LayoutParams windowManager$LayoutParams = new WindowManager$LayoutParams(-1, -1, 2, 808, -3);
            f();
            FrameLayout frameLayout = new FrameLayout(this.e);
            this.h = frameLayout;
            frameLayout.setSystemGestureExclusionRects(Collections.singletonList(new Rect(0, 0, this.d, this.c)));
            this.g.addView(this.h, windowManager$LayoutParams);
            e(pl3Var);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void p(boolean z) {
        View decorView = this.e.getWindow().getDecorView();
        if (!z) {
            decorView.setSystemGestureExclusionRects(Collections.EMPTY_LIST);
        } else {
            int i = (int) (this.e.getResources().getDisplayMetrics().density * 30.0f);
            decorView.setSystemGestureExclusionRects(Arrays.asList(new Rect(0, 0, i, decorView.getHeight()), new Rect(decorView.getWidth() - i, 0, decorView.getWidth(), decorView.getHeight())));
        }
    }

    public static /* synthetic */ void c(View view) {
    }
}
