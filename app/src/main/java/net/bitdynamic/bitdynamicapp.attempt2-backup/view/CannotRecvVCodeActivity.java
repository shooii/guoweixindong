package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import defpackage.ak0;
import defpackage.g70;
import defpackage.gh5$l;
import defpackage.h70;
import defpackage.oo;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CannotRecvVCodeActivity extends oo {
    public static /* synthetic */ gh5 J0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void K0(CannotRecvVCodeActivity cannotRecvVCodeActivity, View view) {
        cannotRecvVCodeActivity.L0(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void L0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.n);
        va5.o0(findViewById(R.id.m5), new g70());
        findViewById(R.id.S0).setOnClickListener(new h70(this));
        new ak0().b(this, (TextView) findViewById(R.id.C6));
    }
}
