package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.ej2;
import defpackage.i5;
import defpackage.j5;
import defpackage.k5;
import defpackage.kw2;
import defpackage.l5;
import defpackage.lw2;
import defpackage.oo;
import defpackage.ow2;
import defpackage.sp0;
import defpackage.xg4;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.drawable;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingActivity extends oo {
    public AiMeetingModel F;
    public ImageView G;
    public LinearLayout H;
    public LinearLayout I;
    public LinearLayout J;
    public TextView K;
    public TextView L;
    public TextView M;
    public View N;
    public View O;
    public View P;
    public ws1 Q;
    public ws1 R;
    public ws1 S;

    public static /* synthetic */ void J0(AiMeetingActivity aiMeetingActivity, View view) {
        aiMeetingActivity.R0(view);
    }

    public static /* synthetic */ void K0(AiMeetingActivity aiMeetingActivity, View view) {
        aiMeetingActivity.U0(view);
    }

    public static /* synthetic */ void L0(AiMeetingActivity aiMeetingActivity, View view) {
        aiMeetingActivity.T0(view);
    }

    public static /* synthetic */ void M0(AiMeetingActivity aiMeetingActivity, View view) {
        aiMeetingActivity.S0(view);
    }

    public static /* bridge */ /* synthetic */ AiMeetingModel N0(AiMeetingActivity aiMeetingActivity) {
        return aiMeetingActivity.F;
    }

    private void Q0() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.G = imageView;
        imageView.setOnClickListener(new i5(this));
        this.H = (LinearLayout) findViewById(R.id.Z3);
        this.I = (LinearLayout) findViewById(R.id.P4);
        this.J = (LinearLayout) findViewById(R.id.c4);
        this.K = (TextView) findViewById(R.id.a8);
        this.L = (TextView) findViewById(R.id.U8);
        this.M = (TextView) findViewById(R.id.g8);
        this.N = findViewById(R.id.y9);
        this.O = findViewById(R.id.E9);
        this.P = findViewById(R.id.z9);
        W0(R.id.Z3);
        this.H.setOnClickListener(new j5(this));
        this.I.setOnClickListener(new k5(this));
        this.J.setOnClickListener(new l5(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void R0(View view) {
        finish();
    }

    private /* synthetic */ void S0(View view) {
        W0(R.id.Z3);
    }

    private /* synthetic */ void T0(View view) {
        W0(R.id.P4);
    }

    private /* synthetic */ void U0(View view) {
        W0(R.id.c4);
    }

    public final void O0(du1 du1Var) {
        ws1 ws1Var = this.Q;
        if (ws1Var != null) {
            du1Var.m(ws1Var);
        }
        ws1 ws1Var2 = this.R;
        if (ws1Var2 != null) {
            du1Var.m(ws1Var2);
        }
        ws1 ws1Var3 = this.S;
        if (ws1Var3 != null) {
            du1Var.m(ws1Var3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void P0() {
        this.K.setTextColor(getColor(R.color.p));
        this.L.setTextColor(getColor(R.color.p));
        this.M.setTextColor(getColor(R.color.p));
        this.N.setBackgroundResource(R.drawable.n);
        this.O.setBackgroundResource(R.drawable.n);
        this.P.setBackgroundResource(R.drawable.n);
    }

    public final void V0() {
        AiMeetingModel aiMeetingModel = this.F;
        if (aiMeetingModel == null || aiMeetingModel.getSummary() != null) {
            return;
        }
        new sp0().g(ej2.b().getEnName(), this.F.getContent(), new AiMeetingActivity$a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0(int i) {
        du1 du1VarM = c0().m();
        P0();
        O0(du1VarM);
        if (i == R.id.Z3) {
            this.K.setTextColor(getColor(R.color.o));
            this.N.setBackgroundResource(R.drawable.j);
            ws1 ws1Var = this.Q;
            if (ws1Var == null) {
                kw2 kw2Var = new kw2();
                this.Q = kw2Var;
                du1VarM.b(R.id.E, kw2Var);
            } else {
                du1VarM.s(ws1Var);
            }
        } else if (i == R.id.P4) {
            this.L.setTextColor(getColor(R.color.o));
            this.O.setBackgroundResource(R.drawable.j);
            ws1 ws1Var2 = this.R;
            if (ws1Var2 == null) {
                ow2 ow2Var = new ow2();
                this.R = ow2Var;
                du1VarM.b(R.id.E, ow2Var);
            } else {
                du1VarM.s(ws1Var2);
            }
        } else if (i == R.id.c4) {
            this.M.setTextColor(getColor(R.color.o));
            this.P.setBackgroundResource(R.drawable.j);
            ws1 ws1Var3 = this.S;
            if (ws1Var3 == null) {
                lw2 lw2Var = new lw2();
                this.S = lw2Var;
                du1VarM.b(R.id.E, lw2Var);
            } else {
                du1VarM.s(ws1Var3);
            }
        }
        du1VarM.g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.b);
        this.F = (AiMeetingModel) getIntent().getSerializableExtra("meeting");
        xg4.f().A(this.F);
        V0();
        Q0();
    }
}
