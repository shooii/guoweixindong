package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.ap;
import defpackage.bp;
import defpackage.cp;
import defpackage.gh5.l;
import defpackage.m42;
import defpackage.po;
import defpackage.qo;
import defpackage.ro;
import defpackage.so;
import defpackage.to;
import defpackage.uo;
import defpackage.vo;
import defpackage.wo;
import defpackage.xo;
import defpackage.yo;
import defpackage.zo;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BasicFullScreenDialogActivity extends db {
    public FrameLayout D;
    public String E = "0";
    public int F = 5;

    public static /* synthetic */ void A0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, View view) {
        basicFullScreenDialogActivity.K0(view);
    }

    public static /* synthetic */ void B0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        basicFullScreenDialogActivity.R0(imageView, imageView2, imageView3, imageView4, imageView5, view);
    }

    public static /* synthetic */ void C0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, ImageView imageView, ImageView imageView2, View view) {
        basicFullScreenDialogActivity.N0(imageView, imageView2, view);
    }

    public static /* synthetic */ void D0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, View view) {
        basicFullScreenDialogActivity.U0(view);
    }

    public static /* synthetic */ void E0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, View view) {
        basicFullScreenDialogActivity.V0(view);
    }

    public static /* synthetic */ void F0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, String str, View view) {
        basicFullScreenDialogActivity.L0(str, view);
    }

    public static /* synthetic */ void G0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, String str, View view) {
        basicFullScreenDialogActivity.W0(str, view);
    }

    public static /* synthetic */ gh5 H0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5.l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void I0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        basicFullScreenDialogActivity.Q0(imageView, imageView2, imageView3, imageView4, imageView5, view);
    }

    public static /* bridge */ /* synthetic */ void J0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, String str) {
        basicFullScreenDialogActivity.Y0(str);
    }

    public static /* synthetic */ void v0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, ImageView imageView, ImageView imageView2, View view) {
        basicFullScreenDialogActivity.O0(imageView, imageView2, view);
    }

    public static /* synthetic */ void w0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        basicFullScreenDialogActivity.P0(imageView, imageView2, imageView3, imageView4, imageView5, view);
    }

    public static /* synthetic */ void x0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, View view) {
        basicFullScreenDialogActivity.M0(view);
    }

    public static /* synthetic */ void y0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        basicFullScreenDialogActivity.S0(imageView, imageView2, imageView3, imageView4, imageView5, view);
    }

    public static /* synthetic */ void z0(BasicFullScreenDialogActivity basicFullScreenDialogActivity, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        basicFullScreenDialogActivity.T0(imageView, imageView2, imageView3, imageView4, imageView5, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void K0(View view) {
        finish();
    }

    public final /* synthetic */ void L0(String str, View view) {
        new m42().Q(str, this.E, this.F, new BasicFullScreenDialogActivity$a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void M0(View view) {
        finish();
    }

    public final /* synthetic */ void N0(ImageView imageView, ImageView imageView2, View view) {
        this.E = "0";
        imageView.setImageResource(R.mipmap.j);
        imageView2.setImageResource(R.mipmap.l);
    }

    public final /* synthetic */ void O0(ImageView imageView, ImageView imageView2, View view) {
        this.E = "1";
        imageView.setImageResource(R.mipmap.j);
        imageView2.setImageResource(R.mipmap.l);
    }

    public final /* synthetic */ void P0(ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        this.F = 1;
        imageView.setImageResource(R.mipmap.P);
        imageView2.setImageResource(R.mipmap.O);
        imageView3.setImageResource(R.mipmap.O);
        imageView4.setImageResource(R.mipmap.O);
        imageView5.setImageResource(R.mipmap.O);
    }

    public final /* synthetic */ void Q0(ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        this.F = 2;
        imageView.setImageResource(R.mipmap.P);
        imageView2.setImageResource(R.mipmap.P);
        imageView3.setImageResource(R.mipmap.O);
        imageView4.setImageResource(R.mipmap.O);
        imageView5.setImageResource(R.mipmap.O);
    }

    public final /* synthetic */ void R0(ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        this.F = 3;
        imageView.setImageResource(R.mipmap.P);
        imageView2.setImageResource(R.mipmap.P);
        imageView3.setImageResource(R.mipmap.P);
        imageView4.setImageResource(R.mipmap.O);
        imageView5.setImageResource(R.mipmap.O);
    }

    public final /* synthetic */ void S0(ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        this.F = 4;
        imageView.setImageResource(R.mipmap.P);
        imageView2.setImageResource(R.mipmap.P);
        imageView3.setImageResource(R.mipmap.P);
        imageView4.setImageResource(R.mipmap.P);
        imageView5.setImageResource(R.mipmap.O);
    }

    public final /* synthetic */ void T0(ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, View view) {
        this.F = 5;
        imageView.setImageResource(R.mipmap.P);
        imageView2.setImageResource(R.mipmap.P);
        imageView3.setImageResource(R.mipmap.P);
        imageView4.setImageResource(R.mipmap.P);
        imageView5.setImageResource(R.mipmap.P);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void U0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void V0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void W0(String str, View view) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        startActivity(intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(int i, String str, String str2) {
        try {
            View viewInflate = getLayoutInflater().inflate(i, (ViewGroup) null);
            viewInflate.findViewById(R.id.a1).setOnClickListener(new uo(this));
            viewInflate.findViewById(R.id.v4).setOnClickListener(new vo(this));
            TextView textView = (TextView) viewInflate.findViewById(R.id.Q6);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.R1);
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.s2);
            int i2 = R.string.k0;
            if (str == null) {
                str = "";
            }
            textView.setText(getString(i2, str));
            imageView.setImageResource(R.mipmap.j);
            imageView2.setImageResource(R.mipmap.l);
            viewInflate.findViewById(R.id.E4).setOnClickListener(new wo(this, imageView, imageView2));
            viewInflate.findViewById(R.id.b5).setOnClickListener(new xo(this, imageView2, imageView));
            ImageView imageView3 = (ImageView) viewInflate.findViewById(R.id.c2);
            ImageView imageView4 = (ImageView) viewInflate.findViewById(R.id.d2);
            ImageView imageView5 = (ImageView) viewInflate.findViewById(R.id.e2);
            ImageView imageView6 = (ImageView) viewInflate.findViewById(R.id.f2);
            ImageView imageView7 = (ImageView) viewInflate.findViewById(R.id.g2);
            imageView3.setImageResource(R.mipmap.P);
            imageView4.setImageResource(R.mipmap.P);
            imageView5.setImageResource(R.mipmap.P);
            imageView6.setImageResource(R.mipmap.P);
            imageView7.setImageResource(R.mipmap.P);
            imageView3.setOnClickListener(new yo(this, imageView3, imageView4, imageView5, imageView6, imageView7));
            imageView4.setOnClickListener(new zo(this, imageView3, imageView4, imageView5, imageView6, imageView7));
            imageView5.setOnClickListener(new ap(this, imageView3, imageView4, imageView5, imageView6, imageView7));
            imageView6.setOnClickListener(new bp(this, imageView3, imageView4, imageView5, imageView6, imageView7));
            imageView7.setOnClickListener(new cp(this, imageView3, imageView4, imageView5, imageView6, imageView7));
            viewInflate.findViewById(R.id.S8).setOnClickListener(new qo(this, str2));
            this.D.addView(viewInflate);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y0(String str) {
        try {
            this.D.removeAllViews();
            View viewInflate = getLayoutInflater().inflate(R.layout.u1, (ViewGroup) null);
            viewInflate.findViewById(R.id.a1).setOnClickListener(new ro(this));
            viewInflate.findViewById(R.id.v4).setOnClickListener(new so(this));
            viewInflate.findViewById(R.id.s6).setOnClickListener(new to(this, str));
            this.D.addView(viewInflate);
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super/*bt1*/.onCreate(bundle);
        e61.a(this);
        getWindow().setNavigationBarColor(mk0.b(this, R.color.n));
        setContentView(R.layout.k);
        this.D = (FrameLayout) findViewById(R.id.m5);
        va5.o0(findViewById(R.id.m5), new po());
        this.D.removeAllViews();
        int intExtra = getIntent().getIntExtra("layoutResId", 0);
        if (intExtra == R.layout.s1) {
            X0(intExtra, getIntent().getStringExtra("modelName"), getIntent().getStringExtra("feedbackId"));
        }
    }
}
