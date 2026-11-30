package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager$LayoutParams;
import net.bitdynamic.bitdynamicapp.R$color;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class mm0 extends Dialog {
    public final View a;
    public boolean b;
    public int c;
    public final Activity d;
    public Window e;
    public int f;

    public mm0(Activity activity, View view) {
        super(activity);
        this.b = false;
        this.c = 0;
        this.d = activity;
        this.a = view;
    }

    public static /* synthetic */ void a(mm0 mm0Var, DialogInterface dialogInterface) {
        mm0Var.c(dialogInterface);
    }

    public void b() {
        try {
            Activity activity = this.d;
            if (activity == null) {
                return;
            }
            Window window = activity.getWindow();
            this.e = window;
            this.f = window.getStatusBarColor();
            this.e.addFlags(Integer.MIN_VALUE);
            this.e.setStatusBarColor(this.d.getColor(R$color.e));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void c(DialogInterface dialogInterface) {
        Window window;
        try {
            if (this.d == null || (window = this.e) == null) {
                return;
            }
            window.setStatusBarColor(this.f);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void d(Window window, boolean z) {
        bh5.b(window, false);
        ih5 ih5VarA = bh5.a(getWindow(), window.getDecorView());
        ih5VarA.b(z);
        ih5VarA.a(z);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b();
        setContentView(this.a);
        Window window = getWindow();
        if (window != null) {
            bh5.b(window, false);
            window.addFlags(Integer.MIN_VALUE);
            if (this.c == 1) {
                window.setBackgroundDrawable(new ColorDrawable(0));
            } else {
                window.setBackgroundDrawableResource(R$color.e);
            }
            WindowManager$LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 80;
            if (this.c == 1) {
                attributes.dimAmount = 0.05f;
            }
            window.setAttributes(attributes);
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(67108864);
            window.clearFlags(134217728);
            if (Build$VERSION.SDK_INT >= 30) {
                window.setDecorFitsSystemWindows(false);
            } else {
                window.addFlags(512);
            }
            d(window, false);
        }
        setOnDismissListener(new lm0(this));
        setCancelable(this.b);
        setCanceledOnTouchOutside(this.b);
    }

    public mm0(Activity activity, View view, boolean z) {
        super(activity);
        this.c = 0;
        this.a = view;
        this.d = activity;
        this.b = z;
    }
}
