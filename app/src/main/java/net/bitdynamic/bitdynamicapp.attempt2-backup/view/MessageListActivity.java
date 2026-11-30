package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.g85;
import defpackage.gh5$l;
import defpackage.lx2;
import defpackage.m42;
import defpackage.nx2;
import defpackage.oo;
import defpackage.ox2;
import defpackage.px2;
import defpackage.qx2;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.model.MessageInfoModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageListActivity extends oo {
    public RecyclerView F;
    public lx2 G;
    public final List H = new ArrayList();
    public final m42 I = new m42();
    public int J = 0;

    public static /* synthetic */ void J0(MessageListActivity messageListActivity, View view) {
        messageListActivity.W0(view);
    }

    public static /* synthetic */ void K0(MessageListActivity messageListActivity, int i, MessageInfoModel messageInfoModel) {
        messageListActivity.V0(i, messageInfoModel);
    }

    public static /* synthetic */ void L0(MessageListActivity messageListActivity, View view) {
        messageListActivity.U0(view);
    }

    public static /* synthetic */ gh5 M0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* bridge */ /* synthetic */ lx2 N0(MessageListActivity messageListActivity) {
        return messageListActivity.G;
    }

    public static /* bridge */ /* synthetic */ List O0(MessageListActivity messageListActivity) {
        return messageListActivity.H;
    }

    public static /* bridge */ /* synthetic */ int P0(MessageListActivity messageListActivity) {
        return messageListActivity.J;
    }

    public static /* bridge */ /* synthetic */ void Q0(MessageListActivity messageListActivity, int i) {
        messageListActivity.J = i;
    }

    public static /* bridge */ /* synthetic */ String R0(MessageListActivity messageListActivity, String str) {
        return messageListActivity.S0(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void T0() {
        findViewById(R.id.S0).setOnClickListener(new ox2(this));
        RecyclerView recyclerViewFindViewById = findViewById(R.id.A5);
        this.F = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        lx2 lx2Var = new lx2(this);
        this.G = lx2Var;
        this.F.setAdapter(lx2Var);
        this.G.C(new px2(this));
        X0();
        findViewById(R.id.r6).setOnClickListener(new qx2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void U0(View view) {
        finish();
    }

    private /* synthetic */ void W0(View view) {
        this.I.c(new MessageListActivity$b(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String S0(String str) {
        try {
            Date date = g85.a.parse(str);
            if (date == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.add(1, -1);
            if (date.before(calendar.getTime())) {
                return getString(R.string.j1);
            }
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(2, -1);
            if (date.before(calendar2.getTime())) {
                return getString(R.string.i1);
            }
            Calendar calendar3 = Calendar.getInstance();
            calendar3.add(6, -7);
            if (date.before(calendar3.getTime())) {
                return getString(R.string.f2);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final /* synthetic */ void V0(int i, MessageInfoModel messageInfoModel) {
        if (messageInfoModel != null) {
            String batchId = messageInfoModel.getBatchId();
            if (TextUtils.isEmpty(batchId)) {
                return;
            }
            this.I.D(batchId, new MessageListActivity$a(this, messageInfoModel, i));
        }
    }

    public void X0() {
        this.I.r(null, new MessageListActivity$c(this));
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.G);
        va5.o0(findViewById(R.id.m5), new nx2());
        T0();
    }
}
