package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a3$d;
import defpackage.ar3;
import defpackage.b02;
import defpackage.c02;
import defpackage.cz4;
import defpackage.d02;
import defpackage.e02;
import defpackage.f02;
import defpackage.fy1;
import defpackage.g02;
import defpackage.g85;
import defpackage.gh5$l;
import defpackage.h02;
import defpackage.i02;
import defpackage.j02;
import defpackage.k02;
import defpackage.l02;
import defpackage.lq3;
import defpackage.m02;
import defpackage.m42;
import defpackage.n02;
import defpackage.oo;
import defpackage.ux2;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.model.MessageHeaderModel;
import net.bitdynamic.bitdynamicapp.model.MessageItem;
import net.bitdynamic.bitdynamicapp.model.MessageModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HelpSupportActivity extends oo {
    public EditText F;
    public RecyclerView G;
    public ux2 H;
    public d3 K;
    public d3 L;
    public Uri M;
    public File N;
    public PopupWindow Q;
    public final List I = new LinkedList();
    public final m42 J = new m42();
    public final cz4 O = new cz4();
    public final Handler P = new Handler();
    public int R = 0;

    public static /* synthetic */ void J0(HelpSupportActivity helpSupportActivity, MessageModel messageModel) {
        helpSupportActivity.s1(messageModel);
    }

    public static /* synthetic */ void K0(HelpSupportActivity helpSupportActivity) {
        helpSupportActivity.x1();
    }

    public static /* synthetic */ void L0(HelpSupportActivity helpSupportActivity, View view) {
        helpSupportActivity.o1(view);
    }

    public static /* synthetic */ void M0(HelpSupportActivity helpSupportActivity, v2 v2Var) {
        helpSupportActivity.m1(v2Var);
    }

    public static /* synthetic */ gh5 N0(HelpSupportActivity helpSupportActivity, View view, gh5 gh5Var) {
        return helpSupportActivity.q1(view, gh5Var);
    }

    public static /* synthetic */ void O0(HelpSupportActivity helpSupportActivity, Uri uri) {
        helpSupportActivity.l1(uri);
    }

    public static /* synthetic */ void P0(HelpSupportActivity helpSupportActivity) {
        helpSupportActivity.j1();
    }

    public static /* synthetic */ void Q0(HelpSupportActivity helpSupportActivity, View view) {
        helpSupportActivity.u1(view);
    }

    public static /* synthetic */ void R0(HelpSupportActivity helpSupportActivity) {
        helpSupportActivity.r1();
    }

    public static /* synthetic */ void S0(HelpSupportActivity helpSupportActivity, View view) {
        helpSupportActivity.n1(view);
    }

    public static /* synthetic */ void T0(HelpSupportActivity helpSupportActivity, int i) {
        helpSupportActivity.k1(i);
    }

    public static /* synthetic */ void U0(HelpSupportActivity helpSupportActivity, View view) {
        helpSupportActivity.t1(view);
    }

    public static /* synthetic */ void V0(HelpSupportActivity helpSupportActivity, ImageView imageView, View view) {
        helpSupportActivity.p1(imageView, view);
    }

    public static /* bridge */ /* synthetic */ ux2 W0(HelpSupportActivity helpSupportActivity) {
        return helpSupportActivity.H;
    }

    public static /* bridge */ /* synthetic */ List X0(HelpSupportActivity helpSupportActivity) {
        return helpSupportActivity.I;
    }

    public static /* bridge */ /* synthetic */ RecyclerView Y0(HelpSupportActivity helpSupportActivity) {
        return helpSupportActivity.G;
    }

    public static /* bridge */ /* synthetic */ void Z0(HelpSupportActivity helpSupportActivity, int i) {
        helpSupportActivity.w1(i);
    }

    public static /* bridge */ /* synthetic */ void a1(HelpSupportActivity helpSupportActivity, String str, String str2) {
        helpSupportActivity.z1(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private File b1() {
        return new File(getExternalFilesDir(Environment.DIRECTORY_PICTURES), "IMG_" + g85.e.format(new Date()) + ".jpg");
    }

    private void g1() {
        this.L = V(new a3(), new g02(this));
        this.K = V(new c3(), new h02(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h1() {
        this.G = findViewById(R.id.A5);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.z2(true);
        linearLayoutManager.A2(true);
        this.G.setLayoutManager(linearLayoutManager);
        ux2 ux2Var = new ux2(this);
        this.H = ux2Var;
        this.G.setAdapter(ux2Var);
        this.G.k(new HelpSupportActivity$a(this));
        x1();
    }

    private void i1() {
        this.F = (EditText) findViewById(R.id.p);
        findViewById(R.id.S0).setOnClickListener(new i02(this));
        findViewById(R.id.U1).setOnClickListener(new j02(this));
        ImageView imageView = (ImageView) findViewById(R.id.n1);
        imageView.setOnClickListener(new k02(this, imageView));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void n1(View view) {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void o1(View view) {
        String strTrim = this.F.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim)) {
            return;
        }
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.F.getWindowToken(), 0);
        this.F.setText("");
        this.F.clearFocus();
        z1(strTrim, null);
    }

    private /* synthetic */ gh5 q1(View view, gh5 gh5Var) {
        s92 s92VarF = gh5Var.f(gh5$l.c());
        view.setPadding(s92VarF.a, s92VarF.b, s92VarF.c, Math.max(s92VarF.d, gh5Var.f(gh5$l.a()).d - d1(20.0f)));
        return gh5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A1(View view) {
        c1();
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.f1, (ViewGroup) null);
        viewInflate.findViewById(R.id.E3).setOnClickListener(new n02(this));
        viewInflate.findViewById(R.id.I3).setOnClickListener(new c02(this));
        viewInflate.measure(0, 0);
        int measuredHeight = viewInflate.getMeasuredHeight();
        int measuredWidth = viewInflate.getMeasuredWidth();
        PopupWindow popupWindow = new PopupWindow(viewInflate, measuredWidth, measuredHeight);
        this.Q = popupWindow;
        popupWindow.setFocusable(true);
        this.Q.setOutsideTouchable(true);
        this.Q.setBackgroundDrawable(new ColorDrawable(0));
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.Q.showAtLocation(view, 0, (iArr[0] - measuredWidth) + ((int) (getResources().getDisplayMetrics().density * 8.0f)), (iArr[1] - measuredHeight) + view.getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B1() {
        if (!ar3.q(this)) {
            ar3.A(this);
            return;
        }
        try {
            this.N = b1();
            this.M = FileProvider.h(this, getPackageName() + ".fileprovider", this.N);
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            intent.putExtra("output", this.M);
            intent.addFlags(2);
            if (this.K != null) {
                fy1.I = this.N.getAbsolutePath();
                this.K.a(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void C1(File file) {
        if (file == null) {
            return;
        }
        try {
            this.J.R(file, new HelpSupportActivity$c(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(Uri uri) {
        try {
            ContentResolver contentResolver = getContentResolver();
            String type = contentResolver.getType(uri);
            byte[] bArrV1 = v1(contentResolver.openInputStream(uri));
            String strE1 = e1(this, uri);
            if (strE1 == null) {
                strE1 = "IMG_" + g85.e.format(new Date()) + ".jpg";
            }
            this.J.S(bArrV1, type, strE1, new HelpSupportActivity$b(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c1() {
        runOnUiThread(new e02(this));
    }

    public final int d1(float f) {
        return (int) (f * getResources().getDisplayMetrics().density);
    }

    public final String e1(Context context, Uri uri) {
        int columnIndex;
        try {
            String string = "image.jpg";
            if (!"content".equals(uri.getScheme())) {
                if (!"file".equals(uri.getScheme())) {
                    return "image.jpg";
                }
                String path = uri.getPath();
                Objects.requireNonNull(path);
                return new File(path).getName();
            }
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery == null) {
                return "image.jpg";
            }
            if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_display_name")) >= 0) {
                string = cursorQuery.getString(columnIndex);
            }
            cursorQuery.close();
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void f1(int i) {
        this.P.postDelayed(new d02(this, i), 1000L);
    }

    public final /* synthetic */ void j1() {
        PopupWindow popupWindow = this.Q;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.Q.dismiss();
        this.Q = null;
    }

    public final /* synthetic */ void k1(int i) {
        int i2 = this.R + 1;
        this.R = i2;
        if (i2 >= 3 || this.I.size() >= i) {
            return;
        }
        x1();
        f1(i);
    }

    public final /* synthetic */ void l1(Uri uri) {
        if (uri != null) {
            D1(uri);
        }
    }

    public final /* synthetic */ void m1(v2 v2Var) {
        if (v2Var.b() == -1) {
            if (TextUtils.isEmpty(fy1.I)) {
                Log.e("AABB", "拍照失败，文件不存在");
            } else {
                boolean z = fy1.a;
                C1(new File(fy1.I));
            }
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e61.a(this);
        setContentView(R.layout.x);
        va5.o0(findViewById(R.id.m5), new b02(this));
        i1();
        h1();
        g1();
        this.O.f(new f02(this));
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 2006) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                lq3.i(true);
            } else {
                B1();
            }
        }
    }

    public void onResume() {
        super/*bt1*/.onResume();
    }

    public final /* synthetic */ void p1(ImageView imageView, View view) {
        A1(imageView);
    }

    public final /* synthetic */ void r1() {
        this.H.B(this.I);
        this.H.l();
        this.G.o1(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void s1(MessageModel messageModel) {
        if (messageModel != null) {
            messageModel.toString();
            this.I.add(0, messageModel);
            runOnUiThread(new l02(this));
        }
    }

    public final /* synthetic */ void t1(View view) {
        c1();
        B1();
    }

    public final /* synthetic */ void u1(View view) {
        c1();
        this.L.a(new ht3$a().b(a3$d.a).a());
    }

    public final byte[] v1(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public final void w1(int i) {
        MessageItem messageItem = (MessageItem) this.I.get(i);
        if (!(messageItem instanceof MessageHeaderModel)) {
            y1(((MessageModel) messageItem).getId());
        } else if (i > 1) {
            w1(i - 1);
        }
    }

    public final void x1() {
        this.I.clear();
        y1("0");
    }

    public final void y1(String str) {
        try {
            this.J.E(str, new HelpSupportActivity$d(this, str));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void z1(String str, String str2) {
        if (this.O.g(str, str2)) {
            f1(this.I.size());
            this.P.postDelayed(new m02(this), 1000L);
        }
    }
}
