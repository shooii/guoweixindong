package com.tencent.liteav.sdkcommon;

import android.R$layout;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowManager$LayoutParams;
import android.widget.ArrayAdapter;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class g {
    final Context c;
    final ArrayAdapter<String> e;
    WindowManager f;
    View g;
    TextView h;
    TextView i;
    Spinner j;
    ScrollView k;
    String l;
    final g$a o;
    final DisplayMetrics a = new DisplayMetrics();
    final WindowManager$LayoutParams b = new WindowManager$LayoutParams();
    private final int p = -65536;
    private boolean q = false;
    boolean m = false;
    int n = 1920;
    final Handler d = new Handler(Looper.getMainLooper());

    public g(Context context, g$a g_a) {
        this.c = context;
        this.o = g_a;
        this.e = new ArrayAdapter<>(context, R$layout.simple_spinner_item);
    }

    public final void a(boolean z) {
        int selectedItemPosition;
        if (z == this.q) {
            return;
        }
        WindowManager windowManager = this.f;
        if (z) {
            windowManager.addView(this.g, this.b);
            Spinner spinner = this.j;
            if (spinner == null || (selectedItemPosition = spinner.getSelectedItemPosition()) < 0 || selectedItemPosition >= this.e.getCount()) {
                selectedItemPosition = 0;
            }
            if (this.e.getCount() > 0) {
                this.l = this.e.getItem(selectedItemPosition);
                this.o.a(selectedItemPosition);
            }
        } else {
            windowManager.removeView(this.g);
        }
        this.q = z;
    }

    public final int b() {
        return Math.max((this.b.height - a(230)) - a(20), 0);
    }

    public final void b(String str) {
        TextView textView = this.h;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void a(String str) {
        TextView textView = this.i;
        if (textView != null) {
            textView.setText(str);
        }
        this.d.post(h.a(this));
    }

    public final void a() {
        TextView textView;
        Spinner spinner = this.j;
        if (spinner == null || (textView = (TextView) spinner.getChildAt(spinner.getSelectedItemPosition())) == null) {
            return;
        }
        textView.setTextColor(-65536);
    }

    public final int a(int i) {
        return (int) ((i * this.c.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
