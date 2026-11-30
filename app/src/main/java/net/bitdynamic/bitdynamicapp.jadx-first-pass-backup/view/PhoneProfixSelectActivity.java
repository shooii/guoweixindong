package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.view.View;
import defpackage.gh5.l;
import defpackage.is3;
import defpackage.js3;
import defpackage.ks3;
import defpackage.ls3;
import defpackage.ms3;
import defpackage.xg4;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PhoneProfixSelectActivity extends db {
    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void A0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void B0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void C0(View view) {
        xg4.f().I("1");
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void D0(View view) {
        xg4.f().I("86");
        finish();
    }

    public static /* synthetic */ void v0(PhoneProfixSelectActivity phoneProfixSelectActivity, View view) {
        phoneProfixSelectActivity.A0(view);
    }

    public static /* synthetic */ void w0(PhoneProfixSelectActivity phoneProfixSelectActivity, View view) {
        phoneProfixSelectActivity.C0(view);
    }

    public static /* synthetic */ gh5 x0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5.l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void y0(PhoneProfixSelectActivity phoneProfixSelectActivity, View view) {
        phoneProfixSelectActivity.B0(view);
    }

    public static /* synthetic */ void z0(PhoneProfixSelectActivity phoneProfixSelectActivity, View view) {
        phoneProfixSelectActivity.D0(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super/*bt1*/.onCreate(bundle);
        e61.a(this);
        getWindow().setNavigationBarColor(mk0.b(this, R.color.g));
        setContentView(R.layout.L);
        va5.o0(findViewById(R.id.m5), new is3());
        findViewById(R.id.a1).setOnClickListener(new js3(this));
        findViewById(R.id.v4).setOnClickListener(new ks3(this));
        findViewById(R.id.c5).setOnClickListener(new ls3(this));
        findViewById(R.id.Y2).setOnClickListener(new ms3(this));
    }
}
