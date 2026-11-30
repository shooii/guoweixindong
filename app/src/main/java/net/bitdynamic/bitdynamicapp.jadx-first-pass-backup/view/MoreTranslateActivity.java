package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.R.color;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.appcompat.app.a.a;
import defpackage.a13;
import defpackage.ar3;
import defpackage.b13;
import defpackage.c13;
import defpackage.cl4;
import defpackage.d13;
import defpackage.e13;
import defpackage.f13;
import defpackage.fj3;
import defpackage.fy1;
import defpackage.g13;
import defpackage.g85;
import defpackage.gh5.l;
import defpackage.h13;
import defpackage.i13;
import defpackage.j13;
import defpackage.k13;
import defpackage.l13;
import defpackage.m13;
import defpackage.n13;
import defpackage.o13;
import defpackage.oo;
import defpackage.p11;
import defpackage.p13;
import defpackage.q13;
import defpackage.r05;
import defpackage.r13;
import defpackage.xg4;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import net.bitdynamic.bitdynamicapp.DownloadService;
import net.bitdynamic.bitdynamicapp.DownloadService$a;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MoreTranslateActivity extends oo implements DownloadService$a {
    public DownloadService F;
    public a H;
    public ProgressBar I;
    public TextView J;
    public TextView K;
    public Dialog M;
    public a O;
    public boolean G = false;
    public boolean L = false;
    public final ServiceConnection N = new MoreTranslateActivity$a(this);

    public static /* synthetic */ void J0(a aVar, View view) {
        aVar.dismiss();
    }

    public static /* synthetic */ void K0(MoreTranslateActivity moreTranslateActivity, DialogInterface dialogInterface) {
        moreTranslateActivity.w1(dialogInterface);
    }

    public static /* synthetic */ void L0(MoreTranslateActivity moreTranslateActivity, boolean z) {
        moreTranslateActivity.l1(z);
    }

    public static /* synthetic */ void M0(LinearLayout linearLayout, TextView textView, String str) {
        if (TextUtils.isEmpty(str) || !"0".equals(str)) {
            linearLayout.setVisibility(8);
            textView.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            textView.setVisibility(0);
        }
    }

    public static /* synthetic */ void N0(MoreTranslateActivity moreTranslateActivity, View view) {
        moreTranslateActivity.p1(view);
    }

    public static /* synthetic */ void O0(MoreTranslateActivity moreTranslateActivity, View view) {
        moreTranslateActivity.t1(view);
    }

    public static /* synthetic */ void P0(MoreTranslateActivity moreTranslateActivity, View view) {
        moreTranslateActivity.x1(view);
    }

    public static /* synthetic */ void Q0(MoreTranslateActivity moreTranslateActivity, a aVar, View view) {
        moreTranslateActivity.n1(aVar, view);
    }

    public static /* synthetic */ void R0(MoreTranslateActivity moreTranslateActivity) {
        moreTranslateActivity.m1();
    }

    public static /* synthetic */ gh5 S0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5.l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void T0(MoreTranslateActivity moreTranslateActivity) {
        moreTranslateActivity.u1();
    }

    public static /* synthetic */ void U0(MoreTranslateActivity moreTranslateActivity) {
        moreTranslateActivity.i1();
    }

    public static /* synthetic */ void V0(MoreTranslateActivity moreTranslateActivity, View view) {
        moreTranslateActivity.q1(view);
    }

    public static /* synthetic */ void W0(MoreTranslateActivity moreTranslateActivity, View view) {
        moreTranslateActivity.v1(view);
    }

    public static /* synthetic */ void X0(MoreTranslateActivity moreTranslateActivity, View view) {
        moreTranslateActivity.o1(view);
    }

    public static /* synthetic */ void Y0(MoreTranslateActivity moreTranslateActivity, View view) {
        moreTranslateActivity.r1(view);
    }

    public static /* synthetic */ void Z0(MoreTranslateActivity moreTranslateActivity, View view) {
        moreTranslateActivity.s1(view);
    }

    public static /* synthetic */ void a1(LinearLayout linearLayout, String str) {
        if (TextUtils.isEmpty(str) || !"0".equals(str)) {
            linearLayout.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
        }
    }

    public static /* bridge */ /* synthetic */ DownloadService b1(MoreTranslateActivity moreTranslateActivity) {
        return moreTranslateActivity.F;
    }

    public static /* bridge */ /* synthetic */ void c1(MoreTranslateActivity moreTranslateActivity, boolean z) {
        moreTranslateActivity.G = z;
    }

    public static /* bridge */ /* synthetic */ void d1(MoreTranslateActivity moreTranslateActivity, DownloadService downloadService) {
        moreTranslateActivity.F = downloadService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A1() {
        i1();
        a aVarF = p11.f(this, new i13(this));
        this.O = aVarF;
        aVarF.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B1() {
        A1();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, fy1.M);
            Collections.addAll(arrayList, fy1.N);
            File fileJ = g85.j(this);
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                File file = new File(fileJ, (String) obj);
                if (file.exists()) {
                    g85.c(file);
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 >= 2000) {
            i1();
        } else {
            new Handler(Looper.getMainLooper()).postDelayed(new h13(this), 2000 - jCurrentTimeMillis2);
        }
    }

    @Override // net.bitdynamic.bitdynamicapp.DownloadService$a
    public void c(int i, String str) {
        a aVar;
        if (this.L || (aVar = this.H) == null || !aVar.isShowing()) {
            return;
        }
        ProgressBar progressBar = this.I;
        if (progressBar != null) {
            progressBar.setProgress(i);
        }
        TextView textView = this.J;
        if (textView != null) {
            textView.setText(i + "%");
        }
        TextView textView2 = this.K;
        if (textView2 != null) {
            textView2.setText(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e1() {
        File fileJ = g85.j(this);
        for (String str : fy1.M) {
            File file = new File(fileJ, str);
            if (!file.exists() || file.length() == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f1(boolean z) {
        if (z) {
            y1();
        } else if (Build.VERSION.SDK_INT < 33 || mk0.a(this, "android.permission.POST_NOTIFICATIONS") == 0) {
            z1();
        } else {
            s2.l(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY);
        }
    }

    public final void g1() {
        new Thread(new d13(this)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h1() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.k0, (ViewGroup) null);
        a aVarD = p11.d(this, viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.e7);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.Y6);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.Z6);
        textView.setText(getString(R.string.o));
        textView3.setText(getString(R.string.r));
        textView3.setOnClickListener(new e13(this, aVarD));
        textView2.setOnClickListener(new f13(aVarD));
        aVarD.show();
    }

    public final void i1() {
        a aVar = this.O;
        if (aVar == null || !aVar.isShowing()) {
            return;
        }
        this.O.dismiss();
        this.O = null;
    }

    public final void j1() {
        Dialog dialog = this.M;
        if (dialog != null && dialog.isShowing()) {
            this.M.dismiss();
        }
        this.M = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.bitdynamic.bitdynamicapp.DownloadService$a
    public void k(String str) {
        TextView textView;
        a aVar = this.H;
        if (aVar == null || !aVar.isShowing() || (textView = this.K) == null) {
            return;
        }
        textView.setText(getString(R.string.J, str));
    }

    public final void k1() {
        findViewById(R.id.S0).setOnClickListener(new l13(this));
        findViewById(R.id.W4).setOnClickListener(new m13(this));
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.O4);
        linearLayout.setVisibility(8);
        linearLayout.setOnClickListener(new n13(this));
        xg4.f().t().h(this, new o13(linearLayout));
        TextView textView = (TextView) findViewById(R.id.I6);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.g4);
        textView.setVisibility(8);
        linearLayout2.setVisibility(8);
        linearLayout2.setOnClickListener(new p13(this));
        textView.setOnClickListener(new q13(this));
        xg4.f().r().h(this, new r13(linearLayout2, textView));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void l1(boolean z) {
        if (cl4.x(this)) {
            f1(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void m1() {
        runOnUiThread(new g13(this, e1()));
    }

    public final /* synthetic */ void n1(a aVar, View view) {
        aVar.dismiss();
        B1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void o1(View view) {
        finish();
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.H);
        va5.o0(findViewById(R.id.m5), new a13());
        k1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onDestroy() {
        DownloadService downloadService;
        super.onDestroy();
        if (this.M != null) {
            fj3.h().d();
            j1();
        }
        a aVar = this.H;
        if (aVar != null && aVar.isShowing()) {
            this.H.dismiss();
        }
        if (!this.G || (downloadService = this.F) == null) {
            return;
        }
        downloadService.v(null);
        unbindService(this.N);
        this.G = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1001) {
            if (iArr.length > 0 && iArr[0] == 0) {
                z1();
            } else {
                r05.g(getString(R.string.c1));
                ar3.t(this, getString(R.string.d1));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void p1(View view) {
        fj3.h().q();
        startActivity(new Intent((Context) this, (Class<?>) TextTranslationActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void q1(View view) {
        if (cl4.x(this)) {
            fj3.h().q();
            fy1.K = true;
            startActivity(new Intent((Context) this, (Class<?>) SubtitleTranslationActivity.class));
        }
    }

    public final /* synthetic */ void r1(View view) {
        g1();
    }

    public final /* synthetic */ void s1(View view) {
        h1();
    }

    public final /* synthetic */ void t1(View view) {
        fj3.h().d();
        j1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void u1() {
        j1();
        if (isFinishing() || isDestroyed()) {
            return;
        }
        startActivity(new Intent((Context) this, (Class<?>) OfflineTranslationActivity.class));
    }

    @Override // net.bitdynamic.bitdynamicapp.DownloadService$a
    public void v(String str) {
        a aVar;
        TextView textView;
        if (this.L || (aVar = this.H) == null || !aVar.isShowing() || (textView = this.K) == null) {
            return;
        }
        textView.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void v1(View view) {
        DownloadService downloadService;
        this.L = true;
        if (this.G && (downloadService = this.F) != null) {
            downloadService.v(null);
            unbindService(this.N);
            this.G = false;
        }
        a aVar = this.H;
        if (aVar != null && aVar.isShowing()) {
            this.H.dismiss();
        }
        r05.g(getString(R.string.E));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void w1(DialogInterface dialogInterface) {
        DownloadService downloadService;
        if (this.L || !this.G || (downloadService = this.F) == null) {
            return;
        }
        downloadService.v(null);
        unbindService(this.N);
        this.G = false;
    }

    public final /* synthetic */ void x1(View view) {
        i1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.bitdynamic.bitdynamicapp.DownloadService$a
    public void y() {
        a aVar = this.H;
        if (aVar != null && aVar.isShowing()) {
            this.H.dismiss();
        }
        if (this.G) {
            unbindService(this.N);
            this.G = false;
        }
        y1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y1() {
        Dialog dialog = this.M;
        if (dialog == null || !dialog.isShowing()) {
            Dialog dialogG = p11.g(this, getString(R.string.I0), new b13(this));
            this.M = dialogG;
            dialogG.show();
            fj3.h().p(this, new c13(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z1() {
        this.L = false;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.f0, (ViewGroup) null);
        this.I = (ProgressBar) viewInflate.findViewById(R.id.t5);
        this.J = (TextView) viewInflate.findViewById(R.id.h7);
        this.K = (TextView) viewInflate.findViewById(R.id.i7);
        TextView textView = (TextView) viewInflate.findViewById(R.id.g7);
        this.J.setText("0%");
        this.K.setText(getString(R.string.K1));
        a.a a_a = new a.a(this);
        a_a.setView(viewInflate);
        a_a.b(false);
        a aVarCreate = a_a.create();
        this.H = aVarCreate;
        aVarCreate.show();
        Window window = this.H.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = (int) (((double) getResources().getDisplayMetrics().widthPixels) * 0.8d);
            window.setAttributes(attributes);
        }
        textView.setOnClickListener(new j13(this));
        this.H.setOnDismissListener(new k13(this));
        Intent intent = new Intent((Context) this, (Class<?>) DownloadService.class);
        intent.setAction("START_DOWNLOAD");
        startForegroundService(intent);
        bindService(new Intent((Context) this, (Class<?>) DownloadService.class), this.N, 1);
    }
}
