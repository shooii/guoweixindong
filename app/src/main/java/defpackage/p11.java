package defpackage;

import android.R$color;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View$OnClickListener;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager$LayoutParams;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.a;
import net.bitdynamic.bitdynamicapp.R$anim;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;
import net.bitdynamic.bitdynamicapp.R$string;
import net.bitdynamic.bitdynamicapp.R$style;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class p11 {
    public static a a = null;
    public static int b = 10800;

    public static /* synthetic */ void a(ImageView imageView, DialogInterface dialogInterface) {
        imageView.clearAnimation();
    }

    public static /* synthetic */ void b(a aVar) {
        aVar.dismiss();
    }

    public static /* synthetic */ void c(ImageView imageView, DialogInterface dialogInterface) {
        imageView.clearAnimation();
    }

    public static a d(Context context, View view) {
        js2 js2Var = new js2(context);
        js2Var.setView(view);
        js2Var.b(false);
        a aVarCreate = js2Var.create();
        Window window = aVarCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R$color.transparent);
            WindowManager$LayoutParams attributes = window.getAttributes();
            attributes.width = (int) (((double) context.getResources().getDisplayMetrics().widthPixels) * 0.8d);
            window.setAttributes(attributes);
        }
        return aVarCreate;
    }

    public static a e(Context context) {
        return f(context, null);
    }

    public static a f(Context context, View$OnClickListener view$OnClickListener) {
        js2 js2Var = new js2(context);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.l0, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.z1);
        imageView.startAnimation(AnimationUtils.loadAnimation(context, R$anim.a));
        if (view$OnClickListener != null) {
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R$id.i1);
            imageView2.setVisibility(0);
            imageView2.setOnClickListener(view$OnClickListener);
        }
        js2Var.setView(viewInflate);
        js2Var.b(false);
        a aVarCreate = js2Var.create();
        if (aVarCreate.getWindow() != null) {
            aVarCreate.getWindow().setBackgroundDrawableResource(R$color.transparent);
        }
        aVarCreate.setOnDismissListener(new m11(imageView));
        return aVarCreate;
    }

    public static Dialog g(Context context, String str, View$OnClickListener view$OnClickListener) {
        Dialog dialog = new Dialog(context, R$style.a);
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.p1, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.z1);
        imageView.startAnimation(AnimationUtils.loadAnimation(context, R$anim.a));
        TextView textView = (TextView) viewInflate.findViewById(R$id.X7);
        if (!TextUtils.isEmpty(str)) {
            textView.setText(str);
            textView.setVisibility(0);
        }
        if (view$OnClickListener != null) {
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R$id.i1);
            imageView2.setVisibility(0);
            imageView2.setOnClickListener(view$OnClickListener);
        }
        dialog.setContentView(viewInflate);
        dialog.setCancelable(false);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setOnDismissListener(new n11(imageView));
        return dialog;
    }

    public static void h() {
        b = 10800;
    }

    public static void i(Activity activity, View$OnClickListener view$OnClickListener, View$OnClickListener view$OnClickListener2) {
        if (activity == null) {
            return;
        }
        try {
            a aVar = a;
            if (aVar != null) {
                aVar.isShowing();
                if (a.isShowing()) {
                    return;
                } else {
                    a = null;
                }
            }
            b += 10800;
            View viewInflate = LayoutInflater.from(activity).inflate(R$layout.k0, (ViewGroup) null);
            a = d(activity, viewInflate);
            TextView textView = (TextView) viewInflate.findViewById(R$id.e7);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.Y6);
            TextView textView3 = (TextView) viewInflate.findViewById(R$id.Z6);
            textView.setText(activity.getString(R$string.t, 5));
            textView3.setText(activity.getString(R$string.Z1));
            textView2.setText(activity.getString(R$string.V));
            textView3.setOnClickListener(view$OnClickListener);
            textView2.setOnClickListener(view$OnClickListener2);
            a.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void j(Context context, int i) {
        a aVarE = e(context);
        aVarE.show();
        new Handler().postDelayed(new o11(aVarE), i);
    }
}
