package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.view.View;
import defpackage.gh5$l;
import defpackage.mm2;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LiveTranslationActivity extends db {
    public static /* synthetic */ gh5 v0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public void onCreate(Bundle bundle) {
        super/*bt1*/.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.C);
        va5.o0(findViewById(R.id.m5), new mm2());
    }
}
