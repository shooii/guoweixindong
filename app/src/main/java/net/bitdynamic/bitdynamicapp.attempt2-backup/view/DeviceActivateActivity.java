package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.graphics.Color;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.journeyapps.barcodescanner.ViewfinderView;
import defpackage.a3$d;
import defpackage.dy0;
import defpackage.ey0;
import defpackage.fy0;
import defpackage.gy0;
import defpackage.hy0;
import defpackage.iy0;
import defpackage.jy0;
import defpackage.ky0;
import defpackage.ly0;
import defpackage.m42;
import defpackage.oo;
import defpackage.r05;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.string;
import net.bitdynamic.bitdynamicapp.component.ScanMaskView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DeviceActivateActivity extends oo {
    public DecoratedBarcodeView F;
    public ScanMaskView G;
    public ImageView H;
    public ImageView I;
    public ImageView J;
    public TextView K;
    public View L;
    public d3 N;
    public Handler M = new Handler();
    public zm O = new DeviceActivateActivity$c(this);

    public static /* synthetic */ void J0(DeviceActivateActivity deviceActivateActivity, List list) {
        deviceActivateActivity.h1(list);
    }

    public static /* synthetic */ void K0(DeviceActivateActivity deviceActivateActivity, String str) {
        deviceActivateActivity.f1(str);
    }

    public static /* synthetic */ void L0(DeviceActivateActivity deviceActivateActivity, View view) {
        deviceActivateActivity.e1(view);
    }

    public static /* synthetic */ void M0(DeviceActivateActivity deviceActivateActivity, String str) {
        deviceActivateActivity.c1(str);
    }

    public static /* synthetic */ void N0() {
        new m42().I();
    }

    public static /* synthetic */ void O0(DeviceActivateActivity deviceActivateActivity, View view) {
        deviceActivateActivity.g1(view);
    }

    public static /* synthetic */ void P0(DeviceActivateActivity deviceActivateActivity) {
        deviceActivateActivity.j1();
    }

    public static /* synthetic */ void Q0(DeviceActivateActivity deviceActivateActivity, Uri uri) {
        deviceActivateActivity.d1(uri);
    }

    public static /* synthetic */ void R0(DeviceActivateActivity deviceActivateActivity, Exception exc) {
        deviceActivateActivity.i1(exc);
    }

    public static /* bridge */ /* synthetic */ DecoratedBarcodeView S0(DeviceActivateActivity deviceActivateActivity) {
        return deviceActivateActivity.F;
    }

    public static /* bridge */ /* synthetic */ void T0(DeviceActivateActivity deviceActivateActivity, String str) {
        deviceActivateActivity.X0(str);
    }

    public static /* bridge */ /* synthetic */ void U0(DeviceActivateActivity deviceActivateActivity, String str) {
        deviceActivateActivity.Z0(str);
    }

    public static /* bridge */ /* synthetic */ void V0(DeviceActivateActivity deviceActivateActivity) {
        deviceActivateActivity.k1();
    }

    public static /* bridge */ /* synthetic */ void W0(DeviceActivateActivity deviceActivateActivity) {
        deviceActivateActivity.l1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b1() {
        ImageView imageView = (ImageView) findViewById(R.id.S0);
        this.H = imageView;
        imageView.setOnClickListener(new dy0(this));
        this.K = (TextView) findViewById(R.id.T6);
        DeviceInfoRepository.getInstance().getDeviceName().h(this, new ey0(this));
        DecoratedBarcodeView decoratedBarcodeViewFindViewById = findViewById(R.id.J9);
        this.F = decoratedBarcodeViewFindViewById;
        decoratedBarcodeViewFindViewById.setStatusText("");
        this.F.setBackgroundColor(Color.parseColor("#80000000"));
        View viewFinder = this.F.getViewFinder();
        if (viewFinder != null && ((View) viewFinder.getParent()) != null) {
            this.F.removeView(viewFinder);
            ViewfinderView deviceActivateActivity$d = new DeviceActivateActivity$d(this, this, null);
            deviceActivateActivity$d.setMaskColor(Color.parseColor("#99000000"));
            this.F.addView(deviceActivateActivity$d);
        }
        this.F.getBarcodeView().setDecoderFactory(new ws0(Arrays.asList(an.QR_CODE)));
        c60 cameraSettings = this.F.getBarcodeView().getCameraSettings();
        cameraSettings.i(true);
        cameraSettings.j(c60$a.CONTINUOUS);
        this.F.getBarcodeView().setCameraSettings(cameraSettings);
        this.F.f(getIntent());
        this.F.b(this.O);
        ImageView imageView2 = (ImageView) findViewById(R.id.p1);
        this.I = imageView2;
        imageView2.setOnClickListener(new fy0(this));
        this.G = findViewById(R.id.P5);
        this.J = (ImageView) findViewById(R.id.T1);
        this.L = findViewById(R.id.O5);
        o1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private /* synthetic */ void e1(View view) {
        finish();
    }

    private /* synthetic */ void g1(View view) {
        this.N.a(new ht3$a().b(a3$d.a).a());
    }

    private void l1() {
        new Thread(new ly0()).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X0(String str) {
        runOnUiThread(new jy0(this, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap Y0(Uri uri) {
        try {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(getContentResolver(), uri));
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(String str) {
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("bit:")) {
            X0(getString(R.string.O1));
        } else {
            new m42().J(str.substring(4).trim(), new DeviceActivateActivity$a(this));
        }
    }

    public final void a1() {
        this.N = V(new a3(), new gy0(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void c1(String str) {
        r05.b(this, str, 1, true);
    }

    public final /* synthetic */ void d1(Uri uri) {
        if (uri != null) {
            try {
                Bitmap bitmapY0 = Y0(uri);
                if (bitmapY0 != null) {
                    n1(bitmapY0);
                }
            } catch (Exception e) {
                e.printStackTrace();
                e.getMessage();
            }
        }
    }

    public final /* synthetic */ void f1(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.K.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void h1(List list) {
        if (list.isEmpty()) {
            X0(getString(R.string.D0));
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String strC = ((ym) it.next()).c();
            if (!TextUtils.isEmpty(strC)) {
                Z0(strC);
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void i1(Exception exc) {
        X0(getString(R.string.O1));
        Log.e("AABB", "扫描失败: " + exc.getMessage());
    }

    public final /* synthetic */ void j1() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.J, "translationY", 0.0f, this.L.getHeight() - (this.J.getHeight() / 2));
        objectAnimatorOfFloat.setDuration(4000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.start();
    }

    public final void k1() {
        new m42().C(new DeviceActivateActivity$b(this));
    }

    public Bitmap m1(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float fMax = i / Math.max(width, height);
        return fMax >= 1.0f ? bitmap : Bitmap.createScaledBitmap(bitmap, Math.round(width * fMax), Math.round(height * fMax), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void n1(Bitmap bitmap) {
        try {
            Bitmap.Config config = bitmap.getConfig();
            Bitmap.Config bitmap$Config = Bitmap.Config.ARGB_8888;
            if (config != bitmap$Config) {
                bitmap = bitmap.copy(bitmap$Config, true);
            }
            fn.a().f(p92.a(m1(bitmap, 1000), 0)).f(new hy0(this)).d(new iy0(this));
            finish();
        } catch (Exception e) {
            e.getMessage();
            e.printStackTrace();
        }
    }

    public final void o1() {
        this.G.post(new ky0(this));
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        E0(false);
        setContentView(R.layout.o);
        b1();
        a1();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
    }

    public void onPause() {
        super/*bt1*/.onPause();
        this.F.g();
    }

    public void onResume() {
        super/*bt1*/.onResume();
        this.F.i();
    }
}
