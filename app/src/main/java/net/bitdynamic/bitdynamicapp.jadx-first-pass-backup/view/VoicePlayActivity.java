package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.a;
import androidx.appcompat.app.a.a;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.fy1;
import defpackage.g85;
import defpackage.md5;
import defpackage.nd5;
import defpackage.od5;
import defpackage.oo;
import defpackage.oz4;
import defpackage.p91;
import defpackage.pd5;
import defpackage.qd5;
import defpackage.rd5;
import defpackage.sd5;
import defpackage.td5;
import defpackage.ud5;
import defpackage.vd5;
import defpackage.wd5;
import defpackage.xg4;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import net.bitdynamic.bitdynamicapp.BleServices;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.drawable;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.model.VoiceModel;
import net.bitdynamic.bitdynamicapp.model.VoicePlayModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VoicePlayActivity extends oo {
    public ImageView F;
    public ImageView G;
    public ImageView H;
    public ImageView I;
    public TextView J;
    public TextView K;
    public TextView L;
    public TextView M;
    public TextView N;
    public VoiceModel O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public ValueAnimator S;
    public int V;
    public int W;
    public VoicePlayModel Y;
    public d3 Z;
    public oz4 c0;
    public File T = null;
    public uh4 U = null;
    public boolean X = false;

    public static /* synthetic */ void J0(VoicePlayActivity voicePlayActivity, View view) {
        voicePlayActivity.V0(view);
    }

    public static /* synthetic */ void K0(VoicePlayActivity voicePlayActivity, String str) {
        voicePlayActivity.Z0(str);
    }

    public static /* synthetic */ void L0(v2 v2Var) {
        v2Var.b();
        if (v2Var.b() == -1) {
            v2Var.a();
        }
    }

    public static /* synthetic */ void M0(VoicePlayActivity voicePlayActivity, String str) {
        voicePlayActivity.a1(str);
    }

    public static /* synthetic */ void N0(VoicePlayActivity voicePlayActivity, Integer num) {
        voicePlayActivity.Y0(num);
    }

    public static /* synthetic */ void O0(VoicePlayActivity voicePlayActivity, a aVar, View view) {
        voicePlayActivity.d1(aVar, view);
    }

    public static /* synthetic */ void P0(VoicePlayActivity voicePlayActivity, a aVar, View view) {
        voicePlayActivity.c1(aVar, view);
    }

    public static /* synthetic */ void Q0(VoicePlayActivity voicePlayActivity, View view) {
        voicePlayActivity.X0(view);
    }

    public static /* synthetic */ void R0(VoicePlayActivity voicePlayActivity, Boolean bool) {
        voicePlayActivity.b1(bool);
    }

    public static /* synthetic */ void S0(VoicePlayActivity voicePlayActivity, View view) {
        voicePlayActivity.W0(view);
    }

    public static /* synthetic */ void T0(VoicePlayActivity voicePlayActivity, ValueAnimator valueAnimator) {
        voicePlayActivity.e1(valueAnimator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void U0() {
        int color = getColor(R.color.n);
        this.O = (VoiceModel) getIntent().getSerializableExtra("voiceModel");
        this.V = getIntent().getIntExtra("dominantColor", color);
        this.W = getIntent().getIntExtra("vibrantColor", color);
        this.X = getIntent().getBooleanExtra("FloatingWindow", false);
        this.T = new File(getCacheDir(), "sleep_voice");
        if (this.V != color && this.W != color) {
            E0(false);
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.X3);
        this.Q = linearLayout;
        j1(linearLayout, new int[]{this.V, this.W});
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new od5(this));
        this.J = (TextView) findViewById(R.id.a9);
        this.K = (TextView) findViewById(R.id.q9);
        this.L = (TextView) findViewById(R.id.p9);
        this.M = (TextView) findViewById(R.id.p8);
        this.G = (ImageView) findViewById(R.id.v2);
        this.P = (LinearLayout) findViewById(R.id.f5);
        this.R = (LinearLayout) findViewById(R.id.h5);
        this.H = (ImageView) findViewById(R.id.w2);
        this.I = (ImageView) findViewById(R.id.n2);
        this.N = (TextView) findViewById(R.id.L6);
        this.R.setOnClickListener(new pd5(this));
        this.I.setOnClickListener(new qd5(this));
        Intent intent = new Intent((Context) this, (Class<?>) BleServices.class);
        intent.setAction("ACTION_HIDE_FLOATING");
        startService(intent);
        if (this.O == null) {
            this.P.setVisibility(8);
            return;
        }
        VoicePlayModel voicePlayModel = new VoicePlayModel();
        this.Y = voicePlayModel;
        voicePlayModel.setVoiceModel(this.O);
        this.Y.setDominantColor(this.V);
        this.Y.setVibrantColor(this.W);
        this.P.setVisibility(this.O.isValid() ? 0 : 8);
        this.K.setText(this.O.getVoiceMgrTitle());
        this.L.setText(this.O.getVoiceMgrPlayNum() + " " + getString(R.string.G0));
        f1();
        l1();
        if (this.X) {
            return;
        }
        p91.g(this.Y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void V0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void W0(View view) {
        Boolean bool = (Boolean) xg4.f().x().e();
        boolean zBooleanValue = bool == null ? 0 : bool.booleanValue();
        xg4.f().V(Boolean.valueOf(!zBooleanValue));
        this.Y.setPlayState(!zBooleanValue);
        p91.b(this.Y);
    }

    private /* synthetic */ void X0(View view) {
        k1();
    }

    private void i1() {
        this.Z = V(new c3(), new md5());
    }

    private void l1() {
        if (this.S == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
            this.S = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(20000L);
            this.S.setRepeatCount(-1);
            this.S.setInterpolator(new LinearInterpolator());
            this.S.addUpdateListener(new nd5(this));
        } else {
            float rotation = this.G.getRotation() % 360.0f;
            this.S.setFloatValues(rotation, 360.0f + rotation);
        }
        this.S.start();
    }

    public final /* synthetic */ void Y0(Integer num) {
        TextView textView = this.N;
        if (num != null) {
            textView.setText(g85.f(num.intValue()));
        } else {
            textView.setText("");
            h1();
        }
    }

    public final /* synthetic */ void Z0(String str) {
        TextView textView = this.J;
        if (str == null) {
            str = "";
        }
        textView.setText(str);
    }

    public final /* synthetic */ void a1(String str) {
        TextView textView = this.M;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        textView.setText(str);
    }

    public final /* synthetic */ void b1(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        ImageView imageView = this.H;
        if (zBooleanValue) {
            imageView.setImageResource(R.drawable.p);
            l1();
            return;
        }
        imageView.setImageResource(R.drawable.q);
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    public final /* synthetic */ void c1(a aVar, View view) {
        aVar.dismiss();
        this.c0 = null;
    }

    public final /* synthetic */ void d1(a aVar, View view) {
        aVar.dismiss();
        this.c0 = null;
    }

    public final /* synthetic */ void e1(ValueAnimator valueAnimator) {
        this.G.setRotation(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public final void f1() {
        com.bumptech.glide.a.u(this).s(this.O.getVoiceMgrImage()).c().y0(this.G);
    }

    public final void g1() {
        xg4.f().v().h(this, new rd5(this));
        xg4.f().p().h(this, new sd5(this));
        xg4.f().w().h(this, new td5(this));
        xg4.f().x().h(this, new ud5(this));
    }

    public final void h1() {
        this.H.setImageResource(R.drawable.q);
        ValueAnimator valueAnimator = this.S;
        if (valueAnimator != null) {
            valueAnimator.pause();
        }
    }

    public final void j1(View view, int[] iArr) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BR_TL, iArr);
        gradientDrawable.setCornerRadius(0.0f);
        view.setBackground(gradientDrawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k1() {
        Integer num;
        View viewInflate = getLayoutInflater().inflate(R.layout.q1, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.v4);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.J2);
        RecyclerView recyclerViewFindViewById = viewInflate.findViewById(R.id.D5);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        this.c0 = new oz4(this, (List) Arrays.stream(new int[]{1, 5, 10, 15, 30, 45, 60, 120, 240, 480}).boxed().collect(Collectors.toList()));
        if (xg4.f().y() != null && (num = (Integer) xg4.f().y().e()) != null) {
            this.c0.G(num.intValue());
        }
        recyclerViewFindViewById.setAdapter(this.c0);
        a.a a_a = new a.a(this);
        a_a.setView(viewInflate);
        a aVarCreate = a_a.create();
        Window window = aVarCreate.getWindow();
        if (window != null) {
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.clearFlags(2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            attributes.gravity = 80;
            window.setAttributes(attributes);
        }
        aVarCreate.setCancelable(true);
        aVarCreate.setCanceledOnTouchOutside(true);
        aVarCreate.show();
        linearLayout.setOnClickListener(new vd5(this, aVarCreate));
        linearLayout2.setOnClickListener(new wd5(this, aVarCreate));
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.a0);
        U0();
        g1();
        i1();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        Boolean bool = (Boolean) xg4.f().x().e();
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        fy1.t = this.Y;
        xg4.f().M(Boolean.TRUE);
    }
}
