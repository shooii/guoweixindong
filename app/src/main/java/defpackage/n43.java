package defpackage;

import android.app.Activity;
import android.os.Build$VERSION;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.WindowInsetsController;
import android.widget.FrameLayout$LayoutParams;
import android.widget.TextView;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class n43 {
    public View a;
    public boolean b = false;
    public Activity c;

    public static /* synthetic */ void a(n43 n43Var, View view, Activity activity) {
        n43Var.f(view, activity);
    }

    public static /* synthetic */ void b(View view) {
        view.setTranslationY(-view.getHeight());
        view.animate().translationY(0.0f).setDuration(200L).start();
    }

    public void c(Activity activity) {
        this.c = activity;
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        View viewInflate = LayoutInflater.from(activity).inflate(R$layout.g1, viewGroup, false);
        this.a = viewInflate;
        ((TextView) viewInflate.findViewById(R$id.Y8)).setText(R$string.V0);
        View viewFindViewById = this.a.findViewById(R$id.a6);
        ViewGroup$LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        layoutParams.height = g85.m(activity);
        viewFindViewById.setLayoutParams(layoutParams);
        FrameLayout$LayoutParams frameLayout$LayoutParams = new FrameLayout$LayoutParams(-1, -2);
        frameLayout$LayoutParams.gravity = 48;
        viewGroup.addView(this.a, frameLayout$LayoutParams);
        this.a.setVisibility(8);
    }

    public void d(Activity activity) {
        if (this.a == null) {
            return;
        }
        ((ViewGroup) activity.getWindow().getDecorView()).removeView(this.a);
        this.a = null;
        this.b = false;
    }

    public void e(Activity activity) {
        View view = this.a;
        if (view == null || !this.b) {
            return;
        }
        this.b = false;
        try {
            view.animate().cancel();
            view.animate().translationY(-view.getHeight()).setDuration(200L).withEndAction(new m43(this, view, activity)).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void f(View view, Activity activity) {
        try {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        g(activity, true);
    }

    public final void g(Activity activity, boolean z) {
        try {
            View decorView = activity.getWindow().getDecorView();
            if (Build$VERSION.SDK_INT < 30) {
                int systemUiVisibility = decorView.getSystemUiVisibility();
                decorView.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
            } else {
                WindowInsetsController windowInsetsController = decorView.getWindowInsetsController();
                if (windowInsetsController != null) {
                    windowInsetsController.setSystemBarsAppearance(z ? 8 : 0, 8);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void h(Activity activity) {
        try {
            View view = this.a;
            if (view != null && !this.b) {
                this.b = true;
                g(activity, false);
                view.setVisibility(0);
                view.post(new l43(view));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
