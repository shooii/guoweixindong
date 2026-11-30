package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.R.style;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.bumptech.glide.a;
import defpackage.fy1;
import defpackage.g85;
import defpackage.jx2;
import defpackage.l91;
import defpackage.m7;
import defpackage.mp4;
import defpackage.oo;
import defpackage.p7;
import defpackage.q7;
import defpackage.qr2;
import defpackage.r7;
import defpackage.s7;
import defpackage.t7;
import defpackage.u7;
import defpackage.v7;
import defpackage.xg4;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.File;
import java.io.InputStream;
import java.util.Timer;
import net.bitdynamic.bitdynamicapp.R.anim;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.model.AiMeetingModel;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingSummaryActivity extends oo {
    public ImageView F;
    public ImageView G;
    public ImageView H;
    public LinearLayout I;
    public LinearLayout J;
    public TextView K;
    public TextView L;
    public TextView M;
    public TextView N;
    public TextView O;
    public TextView P;
    public TextView Q;
    public HorizontalScrollView R;
    public NestedScrollView S;
    public WebView T;
    public AiMeetingModel U;
    public int V = 0;
    public Timer W;

    public static /* synthetic */ void J0(Dialog dialog, View view) {
        dialog.dismiss();
    }

    public static /* synthetic */ void K0(AiMeetingSummaryActivity aiMeetingSummaryActivity) {
        aiMeetingSummaryActivity.a1();
    }

    public static /* synthetic */ void L0(AiMeetingSummaryActivity aiMeetingSummaryActivity, View view) {
        aiMeetingSummaryActivity.Y0(view);
    }

    public static /* synthetic */ void M0(AiMeetingSummaryActivity aiMeetingSummaryActivity, String str) {
        aiMeetingSummaryActivity.b1(str);
    }

    public static /* synthetic */ void N0(AiMeetingSummaryActivity aiMeetingSummaryActivity, File file, View view) {
        aiMeetingSummaryActivity.W0(file, view);
    }

    public static /* synthetic */ void O0(AiMeetingSummaryActivity aiMeetingSummaryActivity, View view) {
        aiMeetingSummaryActivity.Z0(view);
    }

    public static /* synthetic */ void P0(AiMeetingSummaryActivity aiMeetingSummaryActivity, View view) {
        aiMeetingSummaryActivity.X0(view);
    }

    public static /* bridge */ /* synthetic */ int Q0(AiMeetingSummaryActivity aiMeetingSummaryActivity) {
        return aiMeetingSummaryActivity.V;
    }

    public static /* bridge */ /* synthetic */ TextView R0(AiMeetingSummaryActivity aiMeetingSummaryActivity) {
        return aiMeetingSummaryActivity.P;
    }

    public static /* bridge */ /* synthetic */ void S0(AiMeetingSummaryActivity aiMeetingSummaryActivity, int i) {
        aiMeetingSummaryActivity.V = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void T0(File file) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.S0, (ViewGroup) this.I, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.w1);
        imageView.setOnClickListener(new u7(this, file));
        a.u(this).q(file).y0(imageView);
        this.R.setVisibility(0);
        this.I.addView(viewInflate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void U0() {
        StringBuilder sb = new StringBuilder();
        AiMeetingModel aiMeetingModel = this.U;
        if (aiMeetingModel != null) {
            sb.append(g85.i(aiMeetingModel.getDuration()));
            sb.append("\n");
            sb.append(this.U.getTitle());
            sb.append("\n");
            sb.append(g85.d.format(Long.valueOf(this.U.getTime())));
            sb.append("\n");
            sb.append(this.U.getLocation());
            sb.append("\n\n");
            sb.append(this.U.getSummary());
            sb.append("\n");
            if (TextUtils.isEmpty(sb.toString())) {
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
            intent.putExtra("android.intent.extra.TEXT", sb.toString());
            startActivity(Intent.createChooser(intent, ""));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void V0() {
        JSONArray array;
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new q7(this));
        ImageView imageView2 = (ImageView) findViewById(R.id.Y1);
        this.G = imageView2;
        imageView2.setOnClickListener(new r7(this));
        this.K = (TextView) findViewById(R.id.R6);
        this.L = (TextView) findViewById(R.id.f8);
        this.M = (TextView) findViewById(R.id.e8);
        this.N = (TextView) findViewById(R.id.c8);
        this.R = (HorizontalScrollView) findViewById(R.id.T5);
        this.I = (LinearLayout) findViewById(R.id.l4);
        this.O = (TextView) findViewById(R.id.d8);
        this.J = (LinearLayout) findViewById(R.id.f3);
        this.P = (TextView) findViewById(R.id.O6);
        this.Q = (TextView) findViewById(R.id.q6);
        AiMeetingModel aiMeetingModel = this.U;
        if (aiMeetingModel != null) {
            this.L.setText(aiMeetingModel.getTitle());
            this.M.setText(g85.d.format(Long.valueOf(this.U.getTime())));
            this.K.setText(g85.i(this.U.getDuration()));
            this.N.setText(this.U.getLocation());
            if (this.U.getImgUrlList() != null && (array = JSON.parseArray(this.U.getImgUrlList())) != null && array.size() > 0) {
                String absolutePath = getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath();
                for (int i = 0; i < array.size(); i++) {
                    File file = new File(absolutePath, array.getString(i));
                    if (file.exists()) {
                        T0(file);
                    } else {
                        file.getAbsolutePath();
                    }
                }
            }
            if (this.U.getSummary() == null && !TextUtils.isEmpty(this.U.getContent())) {
                c1(this.U);
            }
        }
        ImageView imageView3 = (ImageView) findViewById(R.id.B1);
        this.H = imageView3;
        imageView3.setOnClickListener(new s7(this));
        WebView webView = (WebView) findViewById(R.id.I9);
        this.T = webView;
        webView.setVisibility(8);
        this.S = findViewById(R.id.q5);
        e1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void X0(View view) {
        finish();
    }

    private /* synthetic */ void Y0(View view) {
        U0();
    }

    private /* synthetic */ void Z0(View view) {
        this.Q.setVisibility(4);
        AiMeetingModel aiMeetingModel = this.U;
        if (aiMeetingModel == null || TextUtils.isEmpty(aiMeetingModel.getSummary())) {
            return;
        }
        xg4.f().E(!Boolean.TRUE.equals(xg4.f().o().e()));
        e1();
    }

    public final /* synthetic */ void W0(File file, View view) {
        d1(file);
    }

    public final /* synthetic */ void a1() {
        this.J.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void b1(String str) {
        qr2.a(this).build().b(this.O, str);
        this.Q.setVisibility(0);
    }

    public final void c1(AiMeetingModel aiMeetingModel) {
        h1();
        m7.d(aiMeetingModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d1(File file) {
        Dialog dialog = new Dialog(this, R.style.Theme.Black.NoTitleBar.Fullscreen);
        dialog.setContentView(R.layout.q0);
        ImageView imageView = (ImageView) dialog.findViewById(R.id.o1);
        ((TextView) dialog.findViewById(R.id.P6)).setVisibility(8);
        a.u(this).q(file).y0(imageView);
        imageView.setOnClickListener(new v7(dialog));
        dialog.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e1() {
        try {
            if (Boolean.TRUE.equals(xg4.f().o().e())) {
                this.S.setVisibility(8);
                this.T.setVisibility(0);
                this.H.setImageResource(R.mipmap.e);
                f1();
                return;
            }
            this.T.setVisibility(8);
            this.S.setVisibility(0);
            this.S.startAnimation(AnimationUtils.loadAnimation(this, R.anim.b));
            this.H.setImageResource(R.mipmap.G);
            g1(this.U.getSummary());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f1() {
        try {
            WebSettings settings = this.T.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setAllowFileAccess(true);
            settings.setAllowContentAccess(true);
            InputStream inputStreamOpen = getAssets().open("markmap_temp.html");
            byte[] bArr = new byte[inputStreamOpen.available()];
            inputStreamOpen.read(bArr);
            inputStreamOpen.close();
            String strReplace = new String(bArr, "UTF-8").replace("{{MARKDOWN}}", this.U.getSummary().replaceAll("^\\d+\\.\\s*", " - ").replaceAll("\\n\\d+\\.\\s*", "\n - ").replaceAll("---\\s*\\*\\*", "#### **").replaceAll("\n\n\\*\\*", "\n#### **")).replace("{{markmap-text-color}}", A0() ? "white" : "black");
            this.T.setBackgroundColor(getColor(R.color.n));
            this.T.loadDataWithBaseURL("file:///android_asset/", strReplace, "text/html", "utf-8", null);
            this.Q.setVisibility(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g1(String str) {
        if (str != null) {
            runOnUiThread(new t7(this, str));
        }
    }

    public void h1() {
        try {
            this.J.setVisibility(0);
            Timer timer = new Timer();
            this.W = timer;
            this.V = 0;
            timer.schedule(new AiMeetingSummaryActivity$a(this), 0L, 1000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.e);
        this.U = (AiMeetingModel) getIntent().getSerializableExtra("meeting");
        V0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @mp4(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(jx2 jx2Var) {
        if (jx2Var.b() == 8) {
            AiMeetingModel aiMeetingModelA = jx2Var.a();
            AiMeetingModel aiMeetingModel = this.U;
            if (aiMeetingModel == null || aiMeetingModelA == null) {
                return;
            }
            if (aiMeetingModel.getId() == aiMeetingModelA.getId()) {
                this.U.setSummary(aiMeetingModelA.getSummary());
                fy1.n = aiMeetingModelA;
                e1();
            }
            Timer timer = this.W;
            if (timer != null) {
                timer.cancel();
                this.W = null;
                if (this.J != null) {
                    runOnUiThread(new p7(this));
                }
            }
        }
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
}
