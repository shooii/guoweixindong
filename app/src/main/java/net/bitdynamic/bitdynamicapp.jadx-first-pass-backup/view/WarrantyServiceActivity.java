package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.gh5.l;
import defpackage.hf5;
import defpackage.if5;
import defpackage.jf5;
import defpackage.kf5;
import defpackage.m42;
import defpackage.oo;
import defpackage.pe5;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.model.WarrantyInfoModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WarrantyServiceActivity extends oo {
    public RecyclerView F;
    public pe5 G;
    public final List H = new ArrayList();

    public static /* synthetic */ void J0(WarrantyServiceActivity warrantyServiceActivity, int i, WarrantyInfoModel warrantyInfoModel) {
        warrantyServiceActivity.T0(i, warrantyInfoModel);
    }

    public static /* synthetic */ gh5 K0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5.l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void L0(WarrantyServiceActivity warrantyServiceActivity, View view) {
        warrantyServiceActivity.R0(view);
    }

    public static /* synthetic */ void M0(WarrantyServiceActivity warrantyServiceActivity, View view) {
        warrantyServiceActivity.S0(view);
    }

    public static /* bridge */ /* synthetic */ pe5 N0(WarrantyServiceActivity warrantyServiceActivity) {
        return warrantyServiceActivity.G;
    }

    public static /* bridge */ /* synthetic */ List O0(WarrantyServiceActivity warrantyServiceActivity) {
        return warrantyServiceActivity.H;
    }

    private void P0() {
        this.H.clear();
        new m42().y(new WarrantyServiceActivity$a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Q0() {
        findViewById(R.id.S0).setOnClickListener(new if5(this));
        findViewById(R.id.h8).setOnClickListener(new jf5(this));
        this.F = findViewById(R.id.A5);
        this.F.setLayoutManager(new LinearLayoutManager(this));
        pe5 pe5Var = new pe5(this);
        this.G = pe5Var;
        this.F.setAdapter(pe5Var);
        this.G.E(new kf5(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void R0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void S0(View view) {
        startActivity(new Intent((Context) this, (Class<?>) WarrantyOrderActivity.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void T0(int i, WarrantyInfoModel warrantyInfoModel) {
        if (warrantyInfoModel == null) {
            return;
        }
        if (warrantyInfoModel.getStatus() == 3) {
            String remark = warrantyInfoModel.getRemark();
            Intent intent = new Intent((Context) this, (Class<?>) OrderResultActivity.class);
            intent.putExtra("state", 1);
            intent.putExtra("remark", remark);
            startActivity(intent);
            return;
        }
        if (warrantyInfoModel.getStatus() == 0) {
            Intent intent2 = new Intent((Context) this, (Class<?>) OrderResultActivity.class);
            intent2.putExtra("state", 0);
            startActivity(intent2);
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.c0);
        va5.o0(findViewById(R.id.m5), new hf5());
        Q0();
    }

    public void onResume() {
        super/*bt1*/.onResume();
        P0();
    }
}
