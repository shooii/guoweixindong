package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bluetrum.devicemanager.cmd.request.KeyRequest;
import defpackage.k52;
import defpackage.k52$a;
import defpackage.oo;
import defpackage.r15;
import defpackage.s15;
import defpackage.t15;
import defpackage.us;
import java.util.ArrayList;
import net.bitdynamic.bitdynamicapp.R.drawable;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class TouchKeySelectActivity extends oo {
    public ImageView F;
    public TextView G;
    public RecyclerView H;
    public k52 I;
    public int J = -1;
    public int K = 0;

    public static /* synthetic */ void J0(TouchKeySelectActivity touchKeySelectActivity, int i) {
        touchKeySelectActivity.R0(i);
    }

    public static /* synthetic */ void K0(TouchKeySelectActivity touchKeySelectActivity, int i, k52$a k52_a) {
        touchKeySelectActivity.P0(i, k52_a);
    }

    public static /* synthetic */ void L0(TouchKeySelectActivity touchKeySelectActivity, View view) {
        touchKeySelectActivity.Q0(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void M0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new k52$a(getString(R.string.t0), 0));
        arrayList.add(new k52$a(getString(R.string.q0), 1));
        arrayList.add(new k52$a(getString(R.string.O2), 2));
        arrayList.add(new k52$a(getString(R.string.u0), 3));
        arrayList.add(new k52$a(getString(R.string.s0), 4));
        arrayList.add(new k52$a(getString(R.string.R2), 5));
        arrayList.add(new k52$a(getString(R.string.Q2), 6));
        arrayList.add(new k52$a(getString(R.string.J1), 7));
        arrayList.add(new k52$a(getString(R.string.r0), 8));
        arrayList.add(new k52$a(getString(R.string.p0), 9));
        k52 k52Var = new k52(this, arrayList);
        this.I = k52Var;
        k52Var.D(this.J);
        this.H.setAdapter(this.I);
        this.I.l();
        this.I.E(new r15(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void O0() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new s15(this));
        this.G = (TextView) findViewById(R.id.h9);
        this.H = findViewById(R.id.M5);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        this.H.setLayoutManager(linearLayoutManager);
        om0 om0Var = new om0(this.H.getContext(), linearLayoutManager.l2());
        Drawable drawable = getDrawable(R.drawable.D);
        if (drawable != null) {
            om0Var.k(drawable);
        }
        this.H.g(om0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void Q0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N0() {
        int i = this.K;
        if (i == 2) {
            this.G.setText(getString(R.string.X1) + " " + getString(R.string.p));
            return;
        }
        if (i == 3) {
            this.G.setText(getString(R.string.F0) + " " + getString(R.string.D));
            return;
        }
        if (i == 4) {
            this.G.setText(getString(R.string.X1) + " " + getString(R.string.D));
            return;
        }
        if (i == 5) {
            this.G.setText(getString(R.string.F0) + " " + getString(R.string.J2));
            return;
        }
        if (i == 6) {
            this.G.setText(getString(R.string.X1) + " " + getString(R.string.J2));
            return;
        }
        if (i == 7) {
            this.G.setText(getString(R.string.F0) + " " + getString(R.string.P0));
            return;
        }
        TextView textView = this.G;
        if (i == 8) {
            textView.setText(getString(R.string.X1) + " " + getString(R.string.P0));
            return;
        }
        textView.setText(getString(R.string.F0) + " " + getString(R.string.p));
    }

    public final /* synthetic */ void P0(int i, k52$a k52_a) {
        S0(k52_a.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void R0(int i) {
        Intent intent = new Intent();
        intent.putExtra("key", this.K);
        intent.putExtra("value", i);
        setResult(-1, intent);
        finish();
    }

    public final void S0(int i) {
        this.I.D(i);
        this.I.l();
        us.m(new KeyRequest((byte) this.K, (byte) i));
        new Handler().postDelayed(new t15(this, i), 100L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        F0();
        setContentView(R.layout.X);
        this.J = getIntent().getIntExtra("value", -1);
        this.K = getIntent().getIntExtra("key", 0);
        O0();
        N0();
        M0();
    }

    public void onResume() {
        super/*bt1*/.onResume();
    }
}
