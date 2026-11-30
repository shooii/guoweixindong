package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore.Images.Media;
import android.text.TextUtils;
import android.util.Size;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.camera.core.c;
import androidx.camera.view.PreviewView;
import com.bumptech.glide.a;
import com.github.chrisbanes.photoview.PhotoView;
import defpackage.a3.d;
import defpackage.ar3;
import defpackage.at3;
import defpackage.bt3;
import defpackage.cj2;
import defpackage.cl4;
import defpackage.ct3;
import defpackage.dt3;
import defpackage.ej2;
import defpackage.et3;
import defpackage.ft3;
import defpackage.g85;
import defpackage.gj2;
import defpackage.lq3;
import defpackage.nw3;
import defpackage.oo;
import defpackage.os3;
import defpackage.ps3;
import defpackage.pw3;
import defpackage.qs3;
import defpackage.r05;
import defpackage.rs3;
import defpackage.ss3;
import defpackage.ts3;
import defpackage.us3;
import defpackage.vs3;
import defpackage.ws3;
import defpackage.xs3;
import defpackage.ys3;
import defpackage.zs3;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PhotoTranslationActivity extends oo {
    public ImageView F;
    public ImageView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public ImageView K;
    public PhotoView L;
    public ViewFlipper M;
    public PreviewView N;
    public i62 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public LinearLayout T;
    public TextView U;
    public TextView V;
    public cj2 W;
    public cj2 X;
    public d3 g0;
    public d3 h0;
    public boolean Y = true;
    public boolean Z = false;
    public boolean c0 = false;
    public String d0 = null;
    public String e0 = null;
    public Bitmap f0 = null;
    public ObjectAnimator i0 = null;

    /* JADX WARN: Multi-variable type inference failed */
    private void F1(boolean z) {
        Intent intent = new Intent((Context) this, (Class<?>) LanguageActivity.class);
        intent.putExtra("side", z);
        intent.putExtra("isPhoto", true);
        d3 d3Var = this.g0;
        if (d3Var != null) {
            d3Var.a(intent);
        }
    }

    private void G1() {
        ObjectAnimator objectAnimator = this.i0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.i0 = null;
        }
        this.R.post(new vs3(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void H1() {
        if (!ar3.q(this)) {
            ar3.A(this);
            return;
        }
        i62 i62Var = this.O;
        if (i62Var == null || this.Z) {
            return;
        }
        this.Z = true;
        this.d0 = null;
        this.e0 = null;
        i62Var.M0(mk0.g(this), new PhotoTranslationActivity$a(this));
    }

    public static /* synthetic */ void J0(PhotoTranslationActivity photoTranslationActivity, Bitmap bitmap) {
        photoTranslationActivity.v1(bitmap);
    }

    public static /* synthetic */ void K0(PhotoTranslationActivity photoTranslationActivity) {
        photoTranslationActivity.d1();
    }

    public static /* synthetic */ void L0(PhotoTranslationActivity photoTranslationActivity, View view) {
        photoTranslationActivity.o1(view);
    }

    public static /* synthetic */ void M0(PhotoTranslationActivity photoTranslationActivity, v2 v2Var) {
        photoTranslationActivity.i1(v2Var);
    }

    public static /* synthetic */ void N0(PhotoTranslationActivity photoTranslationActivity) {
        photoTranslationActivity.x1();
    }

    public static /* synthetic */ void O0(PhotoTranslationActivity photoTranslationActivity, View view) {
        photoTranslationActivity.k1(view);
    }

    public static /* synthetic */ void P0(PhotoTranslationActivity photoTranslationActivity, View view) {
        photoTranslationActivity.l1(view);
    }

    public static /* synthetic */ void Q0(PhotoTranslationActivity photoTranslationActivity) {
        photoTranslationActivity.r1();
    }

    public static /* synthetic */ void R0(PhotoTranslationActivity photoTranslationActivity, Bitmap bitmap) {
        photoTranslationActivity.u1(bitmap);
    }

    public static /* synthetic */ void S0(PhotoTranslationActivity photoTranslationActivity) {
        photoTranslationActivity.s1();
    }

    public static /* synthetic */ void T0(PhotoTranslationActivity photoTranslationActivity) {
        photoTranslationActivity.t1();
    }

    public static /* synthetic */ void U0(PhotoTranslationActivity photoTranslationActivity, View view) {
        photoTranslationActivity.p1(view);
    }

    public static /* synthetic */ void V0(PhotoTranslationActivity photoTranslationActivity, View view) {
        photoTranslationActivity.m1(view);
    }

    public static /* synthetic */ void W0(PhotoTranslationActivity photoTranslationActivity, View view) {
        photoTranslationActivity.q1(view);
    }

    public static /* synthetic */ void X0(PhotoTranslationActivity photoTranslationActivity, View view) {
        photoTranslationActivity.n1(view);
    }

    public static /* synthetic */ void Y0(PhotoTranslationActivity photoTranslationActivity, yl2 yl2Var) {
        photoTranslationActivity.w1(yl2Var);
    }

    public static /* synthetic */ void Z0(PhotoTranslationActivity photoTranslationActivity, Uri uri) {
        photoTranslationActivity.j1(uri);
    }

    public static /* bridge */ /* synthetic */ void a1(PhotoTranslationActivity photoTranslationActivity, String str) {
        photoTranslationActivity.e0 = str;
    }

    public static /* bridge */ /* synthetic */ Bitmap b1(PhotoTranslationActivity photoTranslationActivity, c cVar) {
        return photoTranslationActivity.f1(cVar);
    }

    public static /* bridge */ /* synthetic */ void c1(PhotoTranslationActivity photoTranslationActivity, Bitmap bitmap) {
        photoTranslationActivity.y1(bitmap);
    }

    private void g1() {
        this.g0 = V(new c3(), new et3(this));
        this.h0 = V(new a3(), new ft3(this));
    }

    private void h1() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.F = imageView;
        imageView.setOnClickListener(new ps3(this));
        ImageView imageView2 = (ImageView) findViewById(R.id.S1);
        this.G = imageView2;
        imageView2.setOnClickListener(new xs3(this));
        ImageView imageView3 = (ImageView) findViewById(R.id.j2);
        this.H = imageView3;
        imageView3.setOnClickListener(new ys3(this));
        this.P = (LinearLayout) findViewById(R.id.P3);
        this.Q = (LinearLayout) findViewById(R.id.z4);
        this.U = (TextView) findViewById(R.id.R7);
        this.V = (TextView) findViewById(R.id.G8);
        this.W = ej2.s();
        cj2 cj2VarT = ej2.t();
        this.X = cj2VarT;
        if (this.W == null) {
            this.W = gj2.l;
        }
        if (cj2VarT == null) {
            cj2VarT = gj2.m;
            this.X = cj2VarT;
        }
        if (cj2VarT.getSpeechCode().equals(this.W.getSpeechCode())) {
            this.W = gj2.l;
        }
        this.U.setText(this.W.getName());
        this.V.setText(this.X.getName());
        this.P.setOnClickListener(new zs3(this));
        this.Q.setOnClickListener(new at3(this));
        ImageView imageView4 = (ImageView) findViewById(R.id.p1);
        this.I = imageView4;
        imageView4.setOnClickListener(new bt3(this));
        this.M = (ViewFlipper) findViewById(R.id.g6);
        this.L = findViewById(R.id.r2);
        this.N = findViewById(R.id.w5);
        A1();
        this.N.post(new ct3(this));
        this.R = (LinearLayout) findViewById(R.id.F4);
        this.J = (ImageView) findViewById(R.id.T1);
        this.R.setVisibility(8);
        this.S = (LinearLayout) findViewById(R.id.T4);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.S4);
        this.T = linearLayout;
        linearLayout.setVisibility(8);
        this.S.setVisibility(0);
        ImageView imageView5 = (ImageView) findViewById(R.id.i2);
        this.K = imageView5;
        imageView5.setOnClickListener(new dt3(this));
    }

    private /* synthetic */ void i1(v2 v2Var) {
        Intent intentA;
        if (v2Var.b() != -1 || (intentA = v2Var.a()) == null) {
            return;
        }
        try {
            cj2 cj2Var = (cj2) intentA.getSerializableExtra("language");
            if (intentA.getBooleanExtra("side", true)) {
                ej2.i0(cj2Var);
                this.W = cj2Var;
                this.U.setText(cj2Var.getName());
            } else {
                ej2.j0(cj2Var);
                this.X = cj2Var;
                this.V.setText(cj2Var.getName());
            }
            Bitmap bitmap = this.f0;
            if (bitmap != null) {
                y1(bitmap);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void k1(View view) {
        finish();
    }

    private /* synthetic */ void l1(View view) {
        z1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void m1(View view) {
        if (cl4.u(this) && !this.Z) {
            if (this.Y) {
                H1();
            } else {
                this.Y = true;
                A1();
            }
        }
    }

    private /* synthetic */ void n1(View view) {
        F1(true);
    }

    private /* synthetic */ void o1(View view) {
        F1(false);
    }

    private /* synthetic */ void p1(View view) {
        this.h0.a(new ht3.a().b(a3.d.a).a());
    }

    private /* synthetic */ void q1(View view) {
        this.c0 = !this.c0;
        D1();
    }

    public final void A1() {
        this.G.setVisibility(8);
        int displayedChild = this.M.getDisplayedChild();
        if (this.Y) {
            if (displayedChild != 0) {
                this.M.setDisplayedChild(0);
            }
        } else if (displayedChild != 1) {
            this.M.setDisplayedChild(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B1(Bitmap bitmap) {
        runOnUiThread(new ws3(this, bitmap));
    }

    public final void C1(boolean z) {
        LinearLayout linearLayout = this.R;
        if (z) {
            linearLayout.setVisibility(0);
            G1();
            return;
        }
        linearLayout.setVisibility(8);
        ObjectAnimator objectAnimator = this.i0;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.i0 = null;
        }
    }

    public final void D1() {
        try {
            boolean z = this.c0;
            ImageView imageView = this.G;
            int i = 0;
            if (z) {
                imageView.setVisibility(0);
                this.K.setImageResource(R.mipmap.n0);
                if (this.d0 != null) {
                    a.u(this).q(new File(this.d0)).y0(this.L);
                    return;
                }
                return;
            }
            if (this.e0 == null) {
                i = 8;
            }
            imageView.setVisibility(i);
            this.K.setImageResource(R.mipmap.o0);
            if (this.f0 != null) {
                a.u(this).p(this.f0).y0(this.L);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void E1() {
        yl2 yl2VarE = ux3.e(this);
        yl2VarE.a(new qs3(this, yl2VarE), mk0.g(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d1() {
        if (ar3.q(this)) {
            E1();
        } else {
            if (lq3.c()) {
                return;
            }
            ar3.A(this);
        }
    }

    public ByteArrayOutputStream e1(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bitmap.CompressFormat bitmap.CompressFormat = Bitmap.CompressFormat.JPEG;
        bitmap.compress(bitmap.CompressFormat, 100, byteArrayOutputStream);
        long length = byteArrayOutputStream.toByteArray().length;
        if (length <= 3145728) {
            return byteArrayOutputStream;
        }
        int iMax = Math.max((int) (3.145728E8d / length), 10);
        byteArrayOutputStream.reset();
        bitmap.compress(bitmap.CompressFormat, iMax, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    public final Bitmap f1(c cVar) {
        ByteBuffer buffer = cVar.C()[0].getBuffer();
        int iRemaining = buffer.remaining();
        byte[] bArr = new byte[iRemaining];
        buffer.get(bArr);
        return BitmapFactory.decodeByteArray(bArr, 0, iRemaining);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void j1(Uri uri) {
        if (uri != null) {
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(getContentResolver().openInputStream(uri));
                this.e0 = null;
                y1(bitmapDecodeStream);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        E0(false);
        setContentView(R.layout.M);
        h1();
        g1();
        os3.a = g85.b("qPuk/6z8rv6v/q+vrP+rrw==");
        os3.b = g85.b("7/vk6+vM2+TS29ffy+rV7q2sxdX36K7+xPHJ7PHPxOo=");
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super/*bt1*/.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 2006) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                lq3.i(true);
            } else {
                E1();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void r1() {
        r05.f(this, getString(R.string.G2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void s1() {
        r05.f(this, getString(R.string.Z0));
        C1(false);
    }

    public final /* synthetic */ void t1() {
        this.Y = false;
        C1(false);
        A1();
        this.c0 = true;
        this.S.setVisibility(8);
        this.T.setVisibility(0);
        D1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void u1(Bitmap bitmap) {
        try {
            this.f0 = bitmap;
            B1(bitmap);
            nw3 nw3Var = new nw3();
            if (nw3Var.h() - nw3Var.k() <= 0) {
                runOnUiThread(new ss3(this));
                return;
            }
            int iO = pw3.o();
            if (iO >= 10) {
                runOnUiThread(new ts3(this));
                return;
            }
            String strF = os3.f(this, e1(bitmap), this.W, this.X);
            if (strF == null || strF.trim().equals("")) {
                return;
            }
            pw3.O(iO + 1);
            this.d0 = strF;
            runOnUiThread(new us3(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void v1(Bitmap bitmap) {
        this.Y = false;
        C1(true);
        A1();
        a.u(this).p(bitmap).y0(this.L);
    }

    public final /* synthetic */ void w1(yl2 yl2Var) {
        try {
            ux3 ux3Var = (ux3) yl2Var.get();
            c75 c75VarC = new ww3.a().c();
            c75VarC.m0(this.N.getSurfaceProvider());
            int measuredWidth = this.N.getMeasuredWidth();
            int measuredHeight = this.N.getMeasuredHeight();
            this.O = new i62.b().p(new Size(measuredWidth > 0 ? (int) (((double) measuredWidth) * 1.5d) : 1536, measuredHeight > 0 ? (int) (((double) measuredHeight) * 1.5d) : 2048)).f(1).c();
            b60 b60Var = b60.d;
            ux3Var.g();
            ux3Var.c(this, b60Var, new c75[]{c75VarC, this.O});
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final /* synthetic */ void x1() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.J, "translationY", 0.0f, this.R.getHeight() - (this.J.getHeight() / 2));
        this.i0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(4000L);
        this.i0.setRepeatCount(-1);
        this.i0.setRepeatMode(1);
        this.i0.setInterpolator(new LinearInterpolator());
        this.i0.start();
    }

    public final void y1(Bitmap bitmap) {
        new Thread(new rs3(this, bitmap)).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void z1() {
        Bitmap bitmapDecodeFile;
        String name;
        if (this.c0) {
            String str = this.d0;
            if (str == null) {
                return;
            }
            bitmapDecodeFile = BitmapFactory.decodeFile(str);
            name = new File(this.d0).getName();
        } else {
            bitmapDecodeFile = this.f0;
            if (bitmapDecodeFile == null) {
                return;
            } else {
                name = this.e0;
            }
        }
        if (bitmapDecodeFile == null || TextUtils.isEmpty(name)) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", name);
        contentValues.put("mime_type", "image/jpeg");
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/BitDynamic");
        ContentResolver contentResolver = getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert != null) {
            try {
                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                bitmapDecodeFile.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.flush();
                    outputStreamOpenOutputStream.close();
                }
                r05.f(this, getString(R.string.b2) + " " + getString(R.string.D2));
                String str2 = Environment.DIRECTORY_PICTURES;
                getPackageName();
            } catch (IOException e) {
                e.printStackTrace();
                r05.f(this, getString(R.string.b2) + ": " + e.getClass().getSimpleName());
                e.getMessage();
            }
        }
    }
}
