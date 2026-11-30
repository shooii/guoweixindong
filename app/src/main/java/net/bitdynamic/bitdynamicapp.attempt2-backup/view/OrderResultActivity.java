package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import defpackage.gh5$l;
import defpackage.oo;
import defpackage.xn3;
import defpackage.yn3;
import defpackage.zn3;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class OrderResultActivity extends oo {
    public static /* synthetic */ gh5 J0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void K0(OrderResultActivity orderResultActivity, View view) {
        orderResultActivity.N0(view);
    }

    public static /* synthetic */ void L0(OrderResultActivity orderResultActivity, View view) {
        orderResultActivity.O0(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void M0() {
        String str;
        findViewById(R.id.S0).setOnClickListener(new yn3(this));
        int intExtra = getIntent().getIntExtra("state", 0);
        String stringExtra = getIntent().getStringExtra("remark");
        TextView textView = (TextView) findViewById(R.id.T8);
        TextView textView2 = (TextView) findViewById(R.id.t8);
        if (intExtra != 1) {
            textView2.setVisibility(8);
            textView.setText(getString(R.string.K2));
            return;
        }
        textView2.setVisibility(0);
        if (TextUtils.isEmpty(stringExtra)) {
            str = "";
        } else {
            str = stringExtra + ", ";
        }
        textView.setText(str + getString(R.string.k1));
        textView2.setOnClickListener(new zn3(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void N0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void O0(View view) {
        startActivity(new Intent((Context) this, (Class<?>) WarrantyOrderActivity.class));
        finish();
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.J);
        va5.o0(findViewById(R.id.m5), new xn3());
        M0();
    }
}
