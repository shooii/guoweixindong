package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager.LayoutParams;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a5;
import defpackage.ar3;
import defpackage.b5;
import defpackage.c5;
import defpackage.cl4;
import defpackage.d5;
import defpackage.e5;
import defpackage.fy1;
import defpackage.g4;
import defpackage.gj2;
import defpackage.h4;
import defpackage.i4;
import defpackage.j4;
import defpackage.k4;
import defpackage.l4;
import defpackage.l91;
import defpackage.m4;
import defpackage.m42;
import defpackage.mp4;
import defpackage.n4;
import defpackage.nk4;
import defpackage.nw3;
import defpackage.o4;
import defpackage.oo;
import defpackage.p4;
import defpackage.q4;
import defpackage.r05;
import defpackage.r4;
import defpackage.rz2;
import defpackage.s4;
import defpackage.sp0;
import defpackage.t4;
import defpackage.u4;
import defpackage.v4;
import defpackage.vk4;
import defpackage.w4;
import defpackage.x4;
import defpackage.xg4;
import defpackage.y4;
import defpackage.yo3;
import defpackage.z4;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.bitdynamic.bitdynamicapp.MyApplication;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.db.dao.AiChatDao;
import net.bitdynamic.bitdynamicapp.model.AiChatModel;
import net.bitdynamic.bitdynamicapp.model.PackageUsageModel;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiDynamicMainActivity extends oo {
    public LinearLayout F;
    public LinearLayout G;
    public LinearLayout H;
    public LinearLayout I;
    public ImageView J;
    public ImageView K;
    public ImageView L;
    public ImageView M;
    public EditText N;
    public TextView O;
    public TextView P;
    public TextView Q;
    public TextView R;
    public NestedScrollView S;
    public View T;
    public sp0 U;
    public RecyclerView V;
    public g4 W;
    public rz2 c0;
    public AiChatDao e0;
    public View k0;
    public TextView l0;
    public float m0;
    public List X = new ArrayList();
    public boolean Y = true;
    public boolean Z = false;
    public nw3 d0 = new nw3();
    public List f0 = new ArrayList();
    public int g0 = 2;
    public PackageUsageModel h0 = new PackageUsageModel();
    public StringBuilder i0 = new StringBuilder();
    public long j0 = 0;
    public final float n0 = 100.0f;
    public nk4 o0 = new nk4();

    public static /* synthetic */ void J0(AiDynamicMainActivity aiDynamicMainActivity) throws Throwable {
        aiDynamicMainActivity.S1();
    }

    public static /* synthetic */ void K0(AiDynamicMainActivity aiDynamicMainActivity) {
        aiDynamicMainActivity.H1();
    }

    public static /* synthetic */ void L0(AiDynamicMainActivity aiDynamicMainActivity, View view) {
        aiDynamicMainActivity.L1(view);
    }

    public static /* synthetic */ void M0(AiDynamicMainActivity aiDynamicMainActivity, View view) {
        aiDynamicMainActivity.I1(view);
    }

    public static /* synthetic */ void N0(AiDynamicMainActivity aiDynamicMainActivity, View view) {
        aiDynamicMainActivity.K1(view);
    }

    public static /* synthetic */ void O0(AiDynamicMainActivity aiDynamicMainActivity) {
        aiDynamicMainActivity.V1();
    }

    public static /* synthetic */ void P0(AiDynamicMainActivity aiDynamicMainActivity, View view) {
        aiDynamicMainActivity.R1(view);
    }

    public static /* synthetic */ boolean Q0(AiDynamicMainActivity aiDynamicMainActivity, View view, MotionEvent motionEvent) {
        return aiDynamicMainActivity.G1(view, motionEvent);
    }

    public static /* synthetic */ void R0(AiDynamicMainActivity aiDynamicMainActivity, View view) {
        aiDynamicMainActivity.P1(view);
    }

    public static /* synthetic */ void S0(AiDynamicMainActivity aiDynamicMainActivity, String str) {
        aiDynamicMainActivity.U1(str);
    }

    public static /* synthetic */ void T0(AiDynamicMainActivity aiDynamicMainActivity, AiChatModel aiChatModel) {
        aiDynamicMainActivity.z1(aiChatModel);
    }

    public static /* synthetic */ void U0(AiDynamicMainActivity aiDynamicMainActivity, View view) {
        aiDynamicMainActivity.J1(view);
    }

    public static /* synthetic */ void V0(AiDynamicMainActivity aiDynamicMainActivity) {
        aiDynamicMainActivity.F1();
    }

    public static /* synthetic */ void W0(AiDynamicMainActivity aiDynamicMainActivity) {
        aiDynamicMainActivity.E1();
    }

    public static /* synthetic */ void X0(AiDynamicMainActivity aiDynamicMainActivity, List list, List list2, List list3) {
        aiDynamicMainActivity.O1(list, list2, list3);
    }

    public static /* synthetic */ void Y0(AiDynamicMainActivity aiDynamicMainActivity, View view) {
        aiDynamicMainActivity.Q1(view);
    }

    public static /* synthetic */ void Z0(AiDynamicMainActivity aiDynamicMainActivity) {
        aiDynamicMainActivity.C1();
    }

    public static /* synthetic */ void a1(AiDynamicMainActivity aiDynamicMainActivity, AiChatModel aiChatModel, String str) {
        aiDynamicMainActivity.W1(aiChatModel, str);
    }

    public static /* synthetic */ void b1(AiDynamicMainActivity aiDynamicMainActivity) {
        aiDynamicMainActivity.B1();
    }

    public static /* synthetic */ void c1(AiDynamicMainActivity aiDynamicMainActivity) {
        aiDynamicMainActivity.N1();
    }

    public static /* synthetic */ void d1(AiDynamicMainActivity aiDynamicMainActivity, Boolean bool) {
        aiDynamicMainActivity.M1(bool);
    }

    public static /* synthetic */ void e1(AiDynamicMainActivity aiDynamicMainActivity, AiChatModel aiChatModel) {
        aiDynamicMainActivity.T1(aiChatModel);
    }

    public static /* synthetic */ void f1(AiDynamicMainActivity aiDynamicMainActivity) {
        aiDynamicMainActivity.D1();
    }

    public static /* synthetic */ void g1(AiDynamicMainActivity aiDynamicMainActivity, AiChatModel aiChatModel) {
        aiDynamicMainActivity.A1(aiChatModel);
    }

    public static /* bridge */ /* synthetic */ sp0 h1(AiDynamicMainActivity aiDynamicMainActivity) {
        return aiDynamicMainActivity.U;
    }

    public static /* bridge */ /* synthetic */ nw3 i1(AiDynamicMainActivity aiDynamicMainActivity) {
        return aiDynamicMainActivity.d0;
    }

    public static /* bridge */ /* synthetic */ nk4 j1(AiDynamicMainActivity aiDynamicMainActivity) {
        return aiDynamicMainActivity.o0;
    }

    public static /* bridge */ /* synthetic */ void k1(AiDynamicMainActivity aiDynamicMainActivity, String str) {
        aiDynamicMainActivity.c2(str);
    }

    public static /* bridge */ /* synthetic */ void l1(AiDynamicMainActivity aiDynamicMainActivity, AiChatModel aiChatModel, String str) {
        aiDynamicMainActivity.f2(aiChatModel, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x1() {
        TextView textView = (TextView) findViewById(R.id.p6);
        this.R = textView;
        textView.setText(this.g0 == 1 ? getString(R.string.i) : "DeepSeek");
        this.Q = (TextView) findViewById(R.id.J6);
        this.H = (LinearLayout) findViewById(R.id.N2);
        this.I = (LinearLayout) findViewById(R.id.L2);
        this.F = (LinearLayout) findViewById(R.id.g5);
        this.G = (LinearLayout) findViewById(R.id.V4);
        this.J = (ImageView) findViewById(R.id.S0);
        this.M = (ImageView) findViewById(R.id.u2);
        this.K = (ImageView) findViewById(R.id.W0);
        this.L = (ImageView) findViewById(R.id.V1);
        this.N = (EditText) findViewById(R.id.p);
        this.S = findViewById(R.id.l);
        this.T = findViewById(R.id.u9);
        this.O = (TextView) findViewById(R.id.w6);
        this.P = (TextView) findViewById(R.id.B6);
        this.O.setOnClickListener(new y4(this));
        this.P.setOnClickListener(new z4(this));
        this.Q.setOnClickListener(new a5(this));
        this.J.setOnClickListener(new b5(this));
        this.K.setOnClickListener(new c5(this));
        this.M.setOnClickListener(new d5(this));
        o1();
        this.L.setOnClickListener(new e5(this));
        u1();
        xg4.f().e().h(this, new i4(this));
        PackageUsageModel packageUsageModel = this.h0;
        if (packageUsageModel != null) {
            packageUsageModel.setSourceLanguage(gj2.h.getTranslateCode());
        }
        if (fy1.w) {
            w1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void A1(AiChatModel aiChatModel) {
        this.e0.insert(aiChatModel);
        runOnUiThread(new u4(this, aiChatModel));
    }

    public final /* synthetic */ void B1() {
        this.W.l();
        this.S.V(0, this.V.getHeight());
    }

    public final /* synthetic */ void C1() {
        this.S.scrollTo(0, this.V.getHeight());
    }

    public final /* synthetic */ void D1() {
        this.W.l();
        if (this.X.size() > 1) {
            new Handler().postDelayed(new o4(this), 200L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void E1() {
        try {
            this.X.clear();
            this.X.add(p1(null, getString(R.string.j).replaceAll(getString(R.string.n), this.g0 == 1 ? getString(R.string.i) : "Deepseek")));
            List<AiChatModel> all = this.e0.getAll();
            if (all != null && all.size() > 0) {
                this.X.addAll(all);
            }
            this.W.E(this.X);
            runOnUiThread(new l4(this));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    public final /* synthetic */ void F1() {
        String string = this.i0.toString();
        if (TextUtils.isEmpty(string)) {
            string = this.l0.getText().toString();
        }
        a2(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ boolean G1(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!ar3.o(this)) {
                ar3.x(this);
                return false;
            }
            if (!cl4.v(this)) {
                return false;
            }
            this.i0.setLength(0);
            d2();
            this.m0 = motionEvent.getRawY();
            X1();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                r1(motionEvent);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        try {
            s1(motionEvent);
            Y1();
            if (this.Z) {
                runOnUiThread(new n4(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return true;
    }

    public final /* synthetic */ void H1() {
        this.Q.setVisibility(0);
        this.M.setVisibility(8);
        this.H.setVisibility(8);
        this.I.setVisibility(0);
        this.W.N(true);
        this.W.l();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void I1(View view) {
        finish();
    }

    public final /* synthetic */ void J1(View view) {
        this.Y = !this.Y;
        o1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void K1(View view) {
        if (!ar3.o(this)) {
            ar3.x(this);
        } else if (cl4.v(this)) {
            Intent intent = new Intent((Context) this, (Class<?>) AiVoiceChatActivity.class);
            intent.putExtra("aiModel", this.g0);
            startActivity(intent);
        }
    }

    public final /* synthetic */ void L1(View view) {
        a2(this.N.getText().toString().trim());
    }

    public final /* synthetic */ void M1(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        t1();
        xg4.f().H(null);
    }

    public final /* synthetic */ void N1() {
        this.I.setVisibility(8);
        this.H.setVisibility(0);
        this.Q.setVisibility(8);
        this.M.setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void O1(List list, List list2, List list3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AiChatModel aiChatModel = (AiChatModel) it.next();
            if (list2.contains(aiChatModel)) {
                list3.add(aiChatModel);
            }
        }
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            this.e0.delete((AiChatModel) it2.next());
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            AiChatModel aiChatModel2 = (AiChatModel) it3.next();
            if (!list3.contains(aiChatModel2)) {
                aiChatModel2.setUserMessage(null);
                this.e0.update(aiChatModel2);
            }
        }
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            AiChatModel aiChatModel3 = (AiChatModel) it4.next();
            if (!list3.contains(aiChatModel3)) {
                aiChatModel3.setAiMessage(null);
                this.e0.update(aiChatModel3);
            }
        }
        this.W.N(false);
        t1();
        runOnUiThread(new t4(this));
    }

    public final /* synthetic */ void P1(View view) {
        new Thread(new m4(this, this.W.I(), this.W.H(), new ArrayList())).start();
    }

    public final /* synthetic */ void Q1(View view) {
        this.W.M();
    }

    public final /* synthetic */ void R1(View view) {
        this.I.setVisibility(8);
        this.H.setVisibility(0);
        this.Q.setVisibility(8);
        this.M.setVisibility(0);
        g4 g4Var = this.W;
        if (g4Var != null) {
            g4Var.N(false);
            this.W.G();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void S1() throws Throwable {
        this.f0.clear();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(getAssets().open("sensitive_words_lines.txt"), "UTF-8"));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                this.f0.size();
                                bufferedReader2.close();
                                return;
                            }
                            this.f0.add(line);
                        } catch (IOException e) {
                            e = e;
                            bufferedReader = bufferedReader2;
                            e.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            } catch (IOException e4) {
                e = e4;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final /* synthetic */ void T1(AiChatModel aiChatModel) {
        q1(aiChatModel);
    }

    public final /* synthetic */ void U1(String str) {
        this.l0.setText(str);
    }

    public final /* synthetic */ void V1() {
        rz2 rz2Var = this.c0;
        if (rz2Var == null) {
            rz2Var = new rz2(new String[]{gj2.h.getSpeechCode()});
            this.c0 = rz2Var;
        }
        rz2Var.G(new AiDynamicMainActivity$b(this));
    }

    public final /* synthetic */ void W1(AiChatModel aiChatModel, String str) {
        List<AiChatModel> list = this.e0.get(aiChatModel.getUserMessage(), aiChatModel.getRecordTime());
        if (list.size() > 0) {
            AiChatModel aiChatModel2 = list.get(0);
            aiChatModel2.setAiMessage(str);
            this.e0.update(aiChatModel2);
        }
    }

    public final void X1() {
        this.j0 = System.currentTimeMillis();
        if (fy1.w) {
            this.o0.e();
        } else {
            e2();
        }
    }

    public final void Y1() {
        nk4 nk4Var;
        try {
            int iL = this.d0.l() + ((int) ((System.currentTimeMillis() - this.j0) / 1000));
            this.d0.z(iL);
            PackageUsageModel packageUsageModel = this.h0;
            if (packageUsageModel != null) {
                packageUsageModel.setUseTranscriptionSpeechText(iL);
            }
            rz2 rz2Var = this.c0;
            if (rz2Var != null) {
                rz2Var.O();
            }
            if (!fy1.w || (nk4Var = this.o0) == null) {
                return;
            }
            nk4Var.g();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void Z1() {
        new Thread(new x4(this)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a2(String str) {
        if (str == null || str.trim().equals("")) {
            return;
        }
        this.d0.k();
        this.d0.h();
        this.d0.j();
        this.d0.i();
        if (this.d0.b()) {
            AiChatModel aiChatModelP1 = p1(str, "...");
            m1(aiChatModelP1);
            if (y1(str)) {
                n1(aiChatModelP1, "我无法回答您问题，我们换一个话题吧");
                f2(aiChatModelP1, "我无法回答您问题，我们换一个话题吧");
            } else {
                getWindow().addFlags(128);
                new Thread(new j4(this, aiChatModelP1)).start();
            }
        } else {
            r05.g(getString(R.string.G2));
        }
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.N.getWindowToken(), 0);
        this.N.setText("");
    }

    public final void b2() {
        try {
            int iK = this.d0.k();
            int iL = this.d0.l();
            if (iK == 0 && iL == 0) {
                return;
            }
            PackageUsageModel packageUsageModel = this.h0;
            if (packageUsageModel == null) {
                new m42().N(0, iK, iL);
                return;
            }
            packageUsageModel.setUseTranscriptionSpeechText(iL);
            this.h0.setUsedChatsNum(iK);
            this.h0.setServiceType(yo3.g);
            this.d0.y(0);
            this.d0.z(0);
            new m42().P(this.h0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(String str) {
        if (this.l0 == null) {
            return;
        }
        runOnUiThread(new w4(this, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d2() {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.v1, (ViewGroup) null);
        this.k0 = viewInflate;
        this.l0 = (TextView) viewInflate.findViewById(R.id.u8);
        WindowManager.LayoutParams windowManager$LayoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 8, -3);
        windowManager$LayoutParams.gravity = 80;
        windowManager$LayoutParams.flags |= 512;
        getWindowManager().addView(this.k0, windowManager$LayoutParams);
    }

    public final void e2() {
        new Thread(new v4(this)).start();
    }

    public final void f2(AiChatModel aiChatModel, String str) {
        new Thread(new r4(this, aiChatModel, str)).start();
    }

    public final void m1(AiChatModel aiChatModel) {
        new Thread(new q4(this, aiChatModel)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n1(AiChatModel aiChatModel, String str) {
        aiChatModel.setAiMessage(str);
        runOnUiThread(new p4(this));
    }

    public final void o1() {
        boolean z = this.Y;
        ImageView imageView = this.K;
        if (z) {
            imageView.setImageResource(R.mipmap.i);
            this.F.setVisibility(8);
            this.G.setVisibility(0);
        } else {
            imageView.setImageResource(R.mipmap.X);
            this.G.setVisibility(8);
            this.F.setVisibility(0);
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.a);
        x1();
        Z1();
        v1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        getWindow().clearFlags(128);
        b2();
    }

    @mp4(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(vk4 vk4Var) {
        throw null;
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        ar3.v(i, strArr, iArr);
    }

    public void onResume() {
        super/*bt1*/.onResume();
        t1();
    }

    @Override // defpackage.oo
    public void onStart() {
        super.onStart();
        l91.c().p(this);
    }

    @Override // defpackage.oo
    public void onStop() {
        super.onStop();
        l91.c().r(this);
    }

    public final AiChatModel p1(String str, String str2) {
        return new AiChatModel(str, str2);
    }

    public final void q1(AiChatModel aiChatModel) {
        if (aiChatModel.getUserMessage() == null) {
            return;
        }
        sp0 sp0Var = this.U;
        if (sp0Var == null) {
            sp0Var = new sp0();
            this.U = sp0Var;
        }
        sp0Var.c(this.g0, aiChatModel.getUserMessage(), new AiDynamicMainActivity$a(this, aiChatModel));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r1(MotionEvent motionEvent) {
        float rawY = this.m0 - motionEvent.getRawY();
        TextView textView = (TextView) this.k0.findViewById(R.id.Z8);
        LinearLayout linearLayout = (LinearLayout) this.k0.findViewById(R.id.a3);
        ImageView imageView = (ImageView) this.k0.findViewById(R.id.a1);
        if (rawY > 100.0f) {
            this.Z = false;
            textView.setText(getString(R.string.U1));
            textView.setTextColor(-65536);
            linearLayout.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.p)));
            imageView.setColorFilter(getColor(R.color.m), PorterDuff.Mode.SRC_IN);
            return;
        }
        this.Z = true;
        textView.setText(getString(R.string.V1));
        textView.setTextColor(-1);
        linearLayout.setBackgroundTintList(ColorStateList.valueOf(getColor(R.color.m)));
        imageView.setColorFilter(getColor(R.color.p), PorterDuff.Mode.SRC_IN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s1(MotionEvent motionEvent) {
        getWindowManager().removeView(this.k0);
        this.k0 = null;
    }

    public final void t1() {
        new Thread(new s4(this)).start();
    }

    public final void u1() {
        this.F.setOnTouchListener(new k4(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void v1() {
        RecyclerView recyclerViewFindViewById = findViewById(R.id.h);
        this.V = recyclerViewFindViewById;
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(this));
        g4 g4Var = new g4(this);
        this.W = g4Var;
        this.V.setAdapter(g4Var);
        this.W.L(new h4(this));
        this.e0 = MyApplication.e.aiChatDao();
    }

    public final void w1() {
        this.o0.d();
        this.o0.f(new AiDynamicMainActivity$c(this));
    }

    public final boolean y1(String str) {
        String strReplaceAll = str.replaceAll(" ", "");
        Iterator it = this.f0.iterator();
        while (it.hasNext()) {
            if (strReplaceAll.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final /* synthetic */ void z1(AiChatModel aiChatModel) {
        this.W.F(aiChatModel);
        this.W.l();
        this.S.V(0, this.V.getHeight());
    }
}
