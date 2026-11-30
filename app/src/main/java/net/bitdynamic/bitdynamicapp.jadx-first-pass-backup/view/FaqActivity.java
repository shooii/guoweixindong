package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ak0;
import defpackage.fy1;
import defpackage.m42;
import defpackage.mh1;
import defpackage.oo;
import defpackage.ph1;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaqActivity extends oo {
    public ImageView F;
    public RecyclerView G;
    public ph1 H;
    public final m42 I = new m42();

    public static /* synthetic */ void J0(FaqActivity faqActivity, View view) {
        faqActivity.O0(view);
    }

    public static /* bridge */ /* synthetic */ ph1 K0(FaqActivity faqActivity) {
        return faqActivity.H;
    }

    public static /* bridge */ /* synthetic */ void L0(FaqActivity faqActivity, int i) {
        faqActivity.P0(i);
    }

    private void M0() {
        P0(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void N0() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new mh1(this));
        new ak0().b(this, (TextView) findViewById(R.id.C6));
        this.G = findViewById(R.id.A5);
        this.G.setLayoutManager(new LinearLayoutManager(this));
        ph1 ph1Var = new ph1(this, fy1.B);
        this.H = ph1Var;
        this.G.setAdapter(ph1Var);
        M0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void O0(View view) {
        finish();
    }

    public final void P0(int i) {
        try {
            this.I.q(i, new FaqActivity$a(this, i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.w);
        N0();
    }
}
