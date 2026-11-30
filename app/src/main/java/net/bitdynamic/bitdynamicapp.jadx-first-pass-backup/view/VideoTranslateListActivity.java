package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.gh5.l;
import defpackage.la5;
import defpackage.ma5;
import defpackage.na5;
import defpackage.oa5;
import defpackage.pa5;
import defpackage.sa5;
import java.util.ArrayList;
import java.util.List;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.db.dao.VideoTranslationDao;
import net.bitdynamic.bitdynamicapp.model.VideoTranslationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class VideoTranslateListActivity extends db {
    public final List D = new ArrayList();
    public sa5 E;
    public VideoTranslationDao F;

    private void A0() {
        new Thread(new ma5(this)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void B0() {
        findViewById(R.id.S0).setOnClickListener(new oa5(this));
        findViewById(R.id.z2).setOnClickListener(new pa5(this));
        RecyclerView recyclerViewFindViewById = findViewById(R.id.A5);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        sa5 sa5Var = new sa5(this);
        this.E = sa5Var;
        recyclerViewFindViewById.setAdapter(sa5Var);
    }

    private /* synthetic */ void C0() {
        this.E.l();
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList.Itr.checkForComodification(Unknown Source)
    	at java.base/java.util.ArrayList.Itr.next(Unknown Source)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:117)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void D0() {
        try {
            this.D.clear();
            List<VideoTranslationModel> list = this.F.getList(0);
            list.size();
            if (!list.isEmpty()) {
                this.D.addAll(list);
                this.E.C(this.D);
            }
            runOnUiThread(new na5(this));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void E0(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void F0(View view) {
        startActivity(new Intent((Context) this, (Class<?>) VideoTranslationActivity.class));
    }

    public static /* synthetic */ void v0(VideoTranslateListActivity videoTranslateListActivity) {
        videoTranslateListActivity.D0();
    }

    public static /* synthetic */ void w0(VideoTranslateListActivity videoTranslateListActivity, View view) {
        videoTranslateListActivity.F0(view);
    }

    public static /* synthetic */ gh5 x0(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5.l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, s92VarF.d);
        return gh5Var;
    }

    public static /* synthetic */ void y0(VideoTranslateListActivity videoTranslateListActivity) {
        videoTranslateListActivity.C0();
    }

    public static /* synthetic */ void z0(VideoTranslateListActivity videoTranslateListActivity, View view) {
        videoTranslateListActivity.E0(view);
    }

    public void onCreate(Bundle bundle) {
        super/*bt1*/.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.Y);
        va5.o0(findViewById(R.id.m5), new la5());
        B0();
        this.F = MyApplication.e.videoTranslationDao();
    }

    public void onResume() {
        super/*bt1*/.onResume();
        A0();
    }
}
