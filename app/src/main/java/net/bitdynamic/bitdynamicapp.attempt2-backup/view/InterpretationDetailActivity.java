package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore.Files;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.core.widget.NestedScrollView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayout.e;
import defpackage.g85;
import defpackage.m7;
import defpackage.oo;
import defpackage.qa2;
import defpackage.qr2;
import defpackage.ra2;
import defpackage.sa2;
import defpackage.ta2;
import defpackage.ua2;
import defpackage.va2;
import defpackage.wa2;
import defpackage.xa2;
import defpackage.xg4;
import defpackage.ya2;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Comparator;
import java.util.Iterator;
import java.util.TreeMap;
import net.bitdynamic.bitdynamicapp.R.anim;
import net.bitdynamic.bitdynamicapp.R.color;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.model.InterpretationModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InterpretationDetailActivity extends oo {
    public ImageView F;
    public ImageView G;
    public ImageView H;
    public ImageView I;
    public TabLayout J;
    public NestedScrollView K;
    public TextView L;
    public TextView M;
    public TextView N;
    public TextView O;
    public TextView P;
    public ViewFlipper Q;
    public WebView R;
    public InterpretationModel S;
    public boolean T = false;
    public boolean U = false;
    public String V = "";
    public Handler W = new Handler();
    public int X = 0;
    public Runnable Y = new InterpretationDetailActivity$b(this);

    public static /* synthetic */ void J0(InterpretationDetailActivity interpretationDetailActivity, String str) {
        interpretationDetailActivity.g1(str);
    }

    public static /* synthetic */ void K0(InterpretationDetailActivity interpretationDetailActivity, InterpretationModel interpretationModel) {
        interpretationDetailActivity.a1(interpretationModel);
    }

    public static /* synthetic */ void L0(InterpretationDetailActivity interpretationDetailActivity, View view) {
        interpretationDetailActivity.c1(view);
    }

    public static /* synthetic */ void M0(InterpretationDetailActivity interpretationDetailActivity, View view) {
        interpretationDetailActivity.b1(view);
    }

    public static /* synthetic */ void N0(InterpretationDetailActivity interpretationDetailActivity) {
        interpretationDetailActivity.Z0();
    }

    public static /* synthetic */ void O0(InterpretationDetailActivity interpretationDetailActivity, String str) {
        interpretationDetailActivity.f1(str);
    }

    public static /* synthetic */ void P0(InterpretationDetailActivity interpretationDetailActivity, View view) {
        interpretationDetailActivity.e1(view);
    }

    public static /* synthetic */ void Q0(InterpretationDetailActivity interpretationDetailActivity, View view) {
        interpretationDetailActivity.d1(view);
    }

    public static /* bridge */ /* synthetic */ int R0(InterpretationDetailActivity interpretationDetailActivity) {
        return interpretationDetailActivity.X;
    }

    public static /* bridge */ /* synthetic */ TextView S0(InterpretationDetailActivity interpretationDetailActivity) {
        return interpretationDetailActivity.L;
    }

    public static /* bridge */ /* synthetic */ void T0(InterpretationDetailActivity interpretationDetailActivity, int i) {
        interpretationDetailActivity.X = i;
    }

    public static /* bridge */ /* synthetic */ void U0(InterpretationDetailActivity interpretationDetailActivity, TabLayout.e tabLayout$e) {
        interpretationDetailActivity.h1(tabLayout$e);
    }

    private void X0() {
        InterpretationModel interpretationModel = this.S;
        if (interpretationModel != null) {
            try {
                if (!TextUtils.isEmpty(interpretationModel.getOriginText())) {
                    this.N.setText(this.S.getOriginText());
                    new Thread(new qa2(this)).start();
                }
                this.P.setText(g85.g(this.S.getDuration()));
                xg4.f().h().h(this, new ra2(this));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void Y0() {
        this.S = (InterpretationModel) getIntent().getSerializableExtra("model");
        this.F = (ImageView) findViewById(R.id.S0);
        this.G = (ImageView) findViewById(R.id.O0);
        this.H = (ImageView) findViewById(R.id.C1);
        this.I = (ImageView) findViewById(R.id.m1);
        this.F.setOnClickListener(new sa2(this));
        this.O = (TextView) findViewById(R.id.M7);
        this.P = (TextView) findViewById(R.id.l9);
        ViewFlipper viewFlipper = (ViewFlipper) findViewById(R.id.g6);
        this.Q = viewFlipper;
        viewFlipper.setInAnimation(this, R.anim.b);
        this.K = findViewById(R.id.p5);
        this.N = (TextView) findViewById(R.id.K6);
        this.L = (TextView) findViewById(R.id.W8);
        this.M = (TextView) findViewById(R.id.U8);
        this.R = (WebView) findViewById(R.id.o5);
        TabLayout tabLayoutFindViewById = findViewById(R.id.j6);
        this.J = tabLayoutFindViewById;
        TabLayout.e tabLayout$eM = tabLayoutFindViewById.D().m(V0(getString(R.string.p1)));
        TabLayout.e tabLayout$eM2 = this.J.D().m(V0(getString(R.string.I2)));
        this.J.i(tabLayout$eM);
        this.J.i(tabLayout$eM2);
        TabLayout.e tabLayout$eA = this.J.A(0);
        if (tabLayout$eA != null) {
            tabLayout$eA.l();
            h1(tabLayout$eA);
        }
        this.J.h(new InterpretationDetailActivity$a(this));
        this.I.setOnClickListener(new ta2(this));
        this.G.setOnClickListener(new ua2(this));
        this.H.setOnClickListener(new va2(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void b1(View view) {
        finish();
    }

    private /* synthetic */ void c1(View view) {
        InterpretationModel interpretationModel = this.S;
        if (interpretationModel != null) {
            W0(interpretationModel);
        }
    }

    private /* synthetic */ void d1(View view) {
        this.T = false;
        boolean z = this.U;
        this.U = !z;
        if (!z) {
            k1(1);
        } else {
            this.W.removeCallbacks(this.Y);
            k1(0);
        }
    }

    private /* synthetic */ void e1(View view) {
        this.U = false;
        boolean z = this.T;
        this.T = !z;
        if (!z) {
            k1(2);
        } else {
            this.W.removeCallbacks(this.Y);
            k1(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View V0(String str) {
        try {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.o1, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.E0)).setText(str);
            return viewInflate;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void W0(InterpretationModel interpretationModel) {
        String str = Environment.DIRECTORY_DOCUMENTS + "/" + getPackageName();
        String str2 = interpretationModel.getRecordTime() + ".txt";
        String str3 = interpretationModel.getOriginText() + "\n\n\n" + interpretationModel.getTranslateText();
        try {
            ContentResolver contentResolver = getContentResolver();
            Uri contentUri = MediaStore.Files.getContentUri("external");
            Cursor cursorQuery = contentResolver.query(contentUri, null, "relative_path=? AND _display_name=?", new String[]{str.concat("/"), str2}, null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                contentResolver.delete(ContentUris.withAppendedId(contentUri, cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"))), null, null);
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str2);
        contentValues.put("mime_type", HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        contentValues.put("relative_path", str);
        Uri uriInsert = getContentResolver().insert(MediaStore.Files.getContentUri("external"), contentValues);
        if (uriInsert != null) {
            try {
                OutputStream outputStreamOpenOutputStream = getContentResolver().openOutputStream(uriInsert);
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.write(str3.getBytes());
                    outputStreamOpenOutputStream.close();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        intent.putExtra("android.intent.extra.STREAM", uriInsert);
        intent.addFlags(1);
        startActivity(Intent.createChooser(intent, "shark txt"));
    }

    public final /* synthetic */ void Z0() {
        String translateText = this.S.getTranslateText();
        if (TextUtils.isEmpty(translateText)) {
            return;
        }
        try {
            if (!translateText.startsWith("{") || !translateText.endsWith("}")) {
                this.V = translateText;
                return;
            }
            JSONObject object = JSON.parseObject(translateText);
            if (object == null) {
                this.V = translateText;
                return;
            }
            StringBuilder sb = new StringBuilder();
            TreeMap treeMap = new TreeMap(Comparator.comparingInt(new wa2()));
            treeMap.putAll(object);
            Iterator it = treeMap.values().iterator();
            while (it.hasNext()) {
                sb.append(((JSONObject) it.next()).values().iterator().next().toString());
                sb.append("\n");
            }
            this.V = sb.toString();
        } catch (Exception unused) {
            this.V = translateText;
        }
    }

    public final /* synthetic */ void a1(InterpretationModel interpretationModel) {
        InterpretationModel interpretationModel2;
        if (interpretationModel == null || (interpretationModel2 = this.S) == null || interpretationModel2.getRecordTime() != interpretationModel.getRecordTime()) {
            return;
        }
        if (!TextUtils.isEmpty(interpretationModel.getOriginSummary())) {
            this.S.setOriginSummary(interpretationModel.getOriginSummary());
            if (this.U) {
                k1(1);
            }
            if (this.T) {
                k1(2);
            }
        }
        if (TextUtils.isEmpty(interpretationModel.getTranslateSummary())) {
            return;
        }
        this.S.setTranslateSummary(interpretationModel.getTranslateSummary());
        if (this.U) {
            k1(1);
        }
        if (this.T) {
            k1(2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void f1(String str) {
        qr2.a(this).build().b(this.M, str);
    }

    public final /* synthetic */ void g1(String str) {
        this.M.post(new ya2(this, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void h1(TabLayout.e tabLayout$e) {
        try {
            View viewE = tabLayout$e.e();
            if (viewE != null) {
                TextView textView = (TextView) viewE.findViewById(R.id.E0);
                View viewFindViewById = viewE.findViewById(R.id.D0);
                textView.setTextColor(getColor(R.color.o));
                viewFindViewById.setBackgroundResource(R.color.o);
            }
            if (this.S != null) {
                int selectedTabPosition = this.J.getSelectedTabPosition();
                TextView textView2 = this.O;
                if (selectedTabPosition == 1) {
                    textView2.setText(this.S.getTranslateLanguage());
                } else {
                    textView2.setText(this.S.getOriginLanguage());
                }
            }
            if (this.U) {
                k1(1);
            } else if (this.T) {
                k1(2);
            } else {
                k1(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i1(String str) {
        if (str != null) {
            try {
                if (str.trim().isEmpty()) {
                    return;
                }
                WebSettings settings = this.R.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setDomStorageEnabled(true);
                settings.setAllowFileAccess(true);
                settings.setAllowContentAccess(true);
                InputStream inputStreamOpen = getAssets().open("markmap_temp.html");
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                inputStreamOpen.close();
                String strReplace = new String(bArr, "UTF-8").replace("{{MARKDOWN}}", str.replaceAll("^\\d+\\.\\s*", " - ").replaceAll("\\n\\d+\\.\\s*", "\n - ").replaceAll("---\\s*\\*\\*", "#### **").replaceAll("\n\n\\*\\*", "\n#### **")).replace("{{markmap-text-color}}", A0() ? "white" : "black");
                this.R.setBackgroundColor(getColor(R.color.n));
                this.R.loadDataWithBaseURL("file:///android_asset/", strReplace, "text/html", "utf-8", null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j1(String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        runOnUiThread(new xa2(this, str));
        this.W.removeCallbacks(this.Y);
    }

    public final void k1(int i) {
        int displayedChild = this.Q.getDisplayedChild();
        if (i == 0) {
            int selectedTabPosition = this.J.getSelectedTabPosition();
            InterpretationModel interpretationModel = this.S;
            if (selectedTabPosition == 1) {
                if (interpretationModel != null) {
                    this.N.setText(this.V);
                }
            } else if (interpretationModel != null) {
                this.N.setText(interpretationModel.getOriginText());
            }
            if (displayedChild != 0) {
                this.Q.setDisplayedChild(i);
                return;
            }
            return;
        }
        if (i != 1) {
            if (i == 2) {
                int selectedTabPosition2 = this.J.getSelectedTabPosition();
                InterpretationModel interpretationModel2 = this.S;
                if (selectedTabPosition2 == 1) {
                    if (interpretationModel2 != null) {
                        if (!TextUtils.isEmpty(interpretationModel2.getTranslateSummary())) {
                            i1(this.S.getTranslateSummary());
                            this.Q.setDisplayedChild(i);
                            return;
                        }
                        if (displayedChild != 3) {
                            this.X = 0;
                            this.W.removeCallbacks(this.Y);
                            this.W.post(this.Y);
                            this.Q.setDisplayedChild(3);
                        }
                        if (xg4.f().g().e() == null) {
                            xg4.f().C(this.S);
                            m7.c(this.S);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (interpretationModel2 != null) {
                    if (!TextUtils.isEmpty(interpretationModel2.getOriginSummary())) {
                        i1(this.S.getOriginSummary());
                        this.Q.setDisplayedChild(i);
                        return;
                    }
                    if (displayedChild != 3) {
                        this.X = 0;
                        this.W.removeCallbacks(this.Y);
                        this.W.post(this.Y);
                        this.Q.setDisplayedChild(3);
                    }
                    if (xg4.f().g().e() == null) {
                        xg4.f().C(this.S);
                        m7.c(this.S);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        int selectedTabPosition3 = this.J.getSelectedTabPosition();
        InterpretationModel interpretationModel3 = this.S;
        if (selectedTabPosition3 == 1) {
            if (interpretationModel3 != null) {
                if (!TextUtils.isEmpty(this.V)) {
                    j1(this.S.getTranslateSummary());
                    if (displayedChild != 1) {
                        this.Q.setDisplayedChild(i);
                        return;
                    }
                    return;
                }
                if (displayedChild != 3) {
                    this.X = 0;
                    this.W.removeCallbacks(this.Y);
                    this.W.post(this.Y);
                    this.Q.setDisplayedChild(3);
                }
                if (xg4.f().g().e() == null) {
                    xg4.f().C(this.S);
                    m7.c(this.S);
                    return;
                }
                return;
            }
            return;
        }
        if (interpretationModel3 != null) {
            if (!TextUtils.isEmpty(interpretationModel3.getOriginSummary())) {
                j1(this.S.getOriginSummary());
                if (displayedChild != 1) {
                    this.Q.setDisplayedChild(i);
                    return;
                }
                return;
            }
            if (displayedChild != 3) {
                this.X = 0;
                this.W.removeCallbacks(this.Y);
                this.W.post(this.Y);
                this.Q.setDisplayedChild(3);
            }
            if (xg4.f().g().e() == null) {
                xg4.f().C(this.S);
                m7.c(this.S);
            }
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.z);
        Y0();
        X0();
    }
}
