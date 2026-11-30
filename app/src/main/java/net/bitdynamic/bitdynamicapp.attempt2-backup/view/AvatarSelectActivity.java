package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.al;
import defpackage.bl;
import defpackage.cl;
import defpackage.g85;
import defpackage.gh5$l;
import defpackage.m42;
import defpackage.oo;
import defpackage.pw3;
import defpackage.yk;
import defpackage.zk;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AvatarSelectActivity extends oo {
    public RecyclerView F;
    public yk G;
    public final List H = new ArrayList();
    public final m42 I = new m42();

    public static /* synthetic */ gh5 J0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void K0(AvatarSelectActivity avatarSelectActivity, int i) {
        avatarSelectActivity.S0(i);
    }

    public static /* synthetic */ void L0(AvatarSelectActivity avatarSelectActivity, String str) {
        avatarSelectActivity.U0(str);
    }

    public static /* synthetic */ void M0(AvatarSelectActivity avatarSelectActivity, View view) {
        avatarSelectActivity.T0(view);
    }

    public static /* bridge */ /* synthetic */ yk N0(AvatarSelectActivity avatarSelectActivity) {
        return avatarSelectActivity.G;
    }

    public static /* bridge */ /* synthetic */ List O0(AvatarSelectActivity avatarSelectActivity) {
        return avatarSelectActivity.H;
    }

    public static /* bridge */ /* synthetic */ void P0(AvatarSelectActivity avatarSelectActivity) {
        avatarSelectActivity.X0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Q0() {
        RecyclerView recyclerViewFindViewById = findViewById(R.id.z5);
        this.F = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new GridLayoutManager(this, 3));
        this.F.g(new AvatarSelectActivity$d(this, g85.e(20)));
        yk ykVar = new yk(this);
        this.G = ykVar;
        this.F.setAdapter(ykVar);
        this.G.E(new bl(this));
    }

    private void R0() {
        findViewById(R.id.S0).setOnClickListener(new al(this));
        V0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void T0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void S0(int i) {
        if (i >= 0) {
            try {
                if (i < this.H.size()) {
                    String str = (String) this.H.get(i);
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    W0(str);
                    finish();
                }
            } catch (Exception e) {
                Log.e("AABB", "设置头像失败：" + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public final /* synthetic */ void U0(String str) {
        this.I.m(pw3.d(), str, new AvatarSelectActivity$a(this));
    }

    public final void V0() {
        this.I.p(new AvatarSelectActivity$c(this));
    }

    public final void W0(String str) {
        new Thread(new cl(this, str)).start();
    }

    public final void X0() {
        this.I.u(new AvatarSelectActivity$b(this));
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.i);
        va5.o0(findViewById(R.id.m5), new zk());
        R0();
        Q0();
    }
}
