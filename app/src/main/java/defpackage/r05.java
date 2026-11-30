package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R$id;
import net.bitdynamic.bitdynamicapp.R$layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class r05 {
    public static void a(Context context, String str, int i) {
        e(context, str, r05$a.NONE, i, 81, 0, 300);
    }

    public static void b(Context context, String str, int i, boolean z) {
        e(context, str, r05$a.NONE, i, 17, 0, 0);
    }

    public static void c(Context context, String str) {
        e(context, str, r05$a.FAIL, 0, 81, 0, 300);
    }

    public static void d(Context context, String str) {
        a(context, str, 1);
    }

    public static void e(Context context, String str, r05$a r05_a, int i, int i2, int i3, int i4) {
        View viewInflate;
        try {
            Toast toast = new Toast(context);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            if (r05_a == r05$a.SUCCESS) {
                viewInflate = layoutInflaterFrom.inflate(R$layout.o0, (ViewGroup) null);
            } else {
                viewInflate = r05_a == r05$a.FAIL ? layoutInflaterFrom.inflate(R$layout.n0, (ViewGroup) null) : layoutInflaterFrom.inflate(R$layout.m0, (ViewGroup) null);
            }
            ((TextView) viewInflate.findViewById(R$id.b9)).setText(str);
            toast.setView(viewInflate);
            toast.setDuration(i);
            toast.setGravity(i2, i3, i4);
            toast.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void f(Context context, String str) {
        a(context, str, 0);
    }

    public static void g(String str) {
        h(str, 0);
    }

    public static void h(String str, int i) {
        a(MyApplication.c, str, i);
    }
}
