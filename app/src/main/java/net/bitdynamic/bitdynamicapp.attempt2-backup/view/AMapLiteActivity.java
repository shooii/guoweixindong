package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.MapView;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.bluetrum.devicemanager.common.DeviceInfoRepository;
import com.bumptech.glide.a;
import defpackage.mm0;
import defpackage.nw3;
import defpackage.oo;
import defpackage.p;
import defpackage.q;
import defpackage.r;
import defpackage.r05;
import defpackage.s;
import defpackage.t;
import defpackage.u;
import defpackage.v;
import defpackage.w;
import defpackage.x;
import defpackage.y;
import defpackage.z;
import net.bitdynamic.bitdynamicapp.R.drawable;
import net.bitdynamic.bitdynamicapp.R.id;
import net.bitdynamic.bitdynamicapp.R.layout;
import net.bitdynamic.bitdynamicapp.R.mipmap;
import net.bitdynamic.bitdynamicapp.R.raw;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AMapLiteActivity extends oo {
    public AMap G;
    public ImageView H;
    public ImageView I;
    public TextView J;
    public TextView K;
    public TextView L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public MapView F = null;
    public nw3 P = new nw3();
    public AudioManager Q = null;
    public MediaPlayer R = null;
    public int S = -1;
    public int T = 160;
    public boolean U = false;
    public LatLng V = null;

    public static /* synthetic */ void J0(AMapLiteActivity aMapLiteActivity, mm0 mm0Var, View view) {
        aMapLiteActivity.j1(mm0Var, view);
    }

    public static /* synthetic */ void K0(AMapLiteActivity aMapLiteActivity) {
        aMapLiteActivity.c1();
    }

    public static /* synthetic */ void L0(mm0 mm0Var, View view) {
        mm0Var.dismiss();
    }

    public static /* synthetic */ void M0(AMapLiteActivity aMapLiteActivity, String str) {
        aMapLiteActivity.k1(str);
    }

    public static /* synthetic */ void N0(AMapLiteActivity aMapLiteActivity, View view) {
        aMapLiteActivity.d1(view);
    }

    public static /* synthetic */ void O0(AMapLiteActivity aMapLiteActivity, String str) {
        aMapLiteActivity.g1(str);
    }

    public static /* synthetic */ void P0(AMapLiteActivity aMapLiteActivity, mm0 mm0Var, View view) {
        aMapLiteActivity.i1(mm0Var, view);
    }

    public static /* synthetic */ void Q0(AMapLiteActivity aMapLiteActivity, View view) {
        aMapLiteActivity.e1(view);
    }

    public static /* synthetic */ void R0(mm0 mm0Var, View view) {
        mm0Var.dismiss();
    }

    public static /* synthetic */ void S0(AMapLiteActivity aMapLiteActivity, Boolean bool) {
        aMapLiteActivity.h1(bool);
    }

    public static /* synthetic */ void T0(AMapLiteActivity aMapLiteActivity, View view) {
        aMapLiteActivity.f1(view);
    }

    public static /* bridge */ /* synthetic */ int U0(AMapLiteActivity aMapLiteActivity) {
        return aMapLiteActivity.T;
    }

    public static /* bridge */ /* synthetic */ void V0(AMapLiteActivity aMapLiteActivity, Bitmap bitmap) {
        aMapLiteActivity.X0(bitmap);
    }

    public static /* bridge */ /* synthetic */ Bitmap W0(AMapLiteActivity aMapLiteActivity, Bitmap bitmap, int i, int i2) {
        return aMapLiteActivity.s1(bitmap, i, i2);
    }

    public static AMapLiteActivity$b Y0(double d, double d2) {
        double dSqrt = Math.sqrt((d2 * d2) + (d * d)) + (Math.sin(d * 3.141592653589793d) * 2.0E-5d);
        double dAtan2 = Math.atan2(d, d2) + (Math.cos(d2 * 3.141592653589793d) * 3.0E-6d);
        return new AMapLiteActivity$b((dSqrt * Math.sin(dAtan2)) + 0.006d, (Math.cos(dAtan2) * dSqrt) + 0.0065d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void a1() {
        ImageView imageView = (ImageView) findViewById(R.id.a1);
        this.H = imageView;
        imageView.setOnClickListener(new r(this));
        this.K = (TextView) findViewById(R.id.Y7);
        this.J = (TextView) findViewById(R.id.T6);
        this.L = (TextView) findViewById(R.id.Z7);
        this.I = (ImageView) findViewById(R.id.w2);
        this.O = (LinearLayout) findViewById(R.id.J2);
        this.M = (LinearLayout) findViewById(R.id.h5);
        this.N = (LinearLayout) findViewById(R.id.x3);
        AudioManager audioManager = this.Q;
        if (audioManager == null) {
            audioManager = (AudioManager) getSystemService("audio");
            this.Q = audioManager;
        }
        this.S = audioManager.getStreamVolume(3);
        this.M.setOnClickListener(new s(this));
        this.N.setOnClickListener(new t(this));
        nw3 nw3Var = this.P;
        String strF = nw3Var.f(nw3Var.e());
        TextView textView = this.K;
        if (TextUtils.isEmpty(strF)) {
            strF = "";
        }
        textView.setText(strF);
        nw3 nw3Var2 = this.P;
        String strG = nw3Var2.g(nw3Var2.e());
        this.L.setText(TextUtils.isEmpty(strG) ? "" : strG);
        DeviceInfoRepository.getInstance().getDeviceName().h(this, new u(this));
        DeviceInfoRepository.getInstance().getLinkState().h(this, new v(this));
    }

    private /* synthetic */ void e1(View view) {
        r1();
    }

    private /* synthetic */ void f1(View view) {
        m1();
    }

    public static boolean q1(double d, double d2) {
        return d2 < 72.004d || d2 > 137.8347d || d < 0.8293d || d > 55.8271d;
    }

    public static double w1(double d, double d2) {
        double d3 = d * 2.0d;
        double dSqrt = (-100.0d) + d3 + (d2 * 3.0d) + (d2 * 0.2d * d2) + (0.1d * d * d2) + (Math.sqrt(Math.abs(d)) * 0.2d) + ((((Math.sin((6.0d * d) * 3.141592653589793d) * 20.0d) + (Math.sin(d3 * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d);
        double d4 = d2 * 3.141592653589793d;
        return dSqrt + ((((Math.sin(d4) * 20.0d) + (Math.sin((d2 / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d2 / 12.0d) * 3.141592653589793d) * 160.0d) + (Math.sin(d4 / 30.0d) * 320.0d)) * 2.0d) / 3.0d);
    }

    public static double x1(double d, double d2) {
        double d3 = d * 0.1d;
        return d + 300.0d + (d2 * 2.0d) + (d3 * d) + (d3 * d2) + (Math.sqrt(Math.abs(d)) * 0.1d) + ((((Math.sin((6.0d * d) * 3.141592653589793d) * 20.0d) + (Math.sin((d * 2.0d) * 3.141592653589793d) * 20.0d)) * 2.0d) / 3.0d) + ((((Math.sin(d * 3.141592653589793d) * 20.0d) + (Math.sin((d / 3.0d) * 3.141592653589793d) * 40.0d)) * 2.0d) / 3.0d) + ((((Math.sin((d / 12.0d) * 3.141592653589793d) * 150.0d) + (Math.sin((d / 30.0d) * 3.141592653589793d) * 300.0d)) * 2.0d) / 3.0d);
    }

    public static AMapLiteActivity$b y1(double d, double d2) {
        AMapLiteActivity$b aMapLiteActivity$bZ1 = z1(d, d2);
        return Y0(aMapLiteActivity$bZ1.a, aMapLiteActivity$bZ1.b);
    }

    public static AMapLiteActivity$b z1(double d, double d2) {
        if (q1(d, d2)) {
            return new AMapLiteActivity$b(d, d2);
        }
        double d3 = d2 - 105.0d;
        double d4 = d - 35.0d;
        double dW1 = w1(d3, d4);
        double dX1 = x1(d3, d4);
        double d5 = (d / 180.0d) * 3.141592653589793d;
        double dSin = Math.sin(d5);
        double d6 = 1.0d - ((0.006693421622965943d * dSin) * dSin);
        double dSqrt = Math.sqrt(d6);
        return new AMapLiteActivity$b(d + ((dW1 * 180.0d) / ((6335552.717000426d / (d6 * dSqrt)) * 3.141592653589793d)), d2 + ((dX1 * 180.0d) / (((6378245.0d / dSqrt) * Math.cos(d5)) * 3.141592653589793d)));
    }

    public final void X0(Bitmap bitmap) {
        try {
            if (this.V != null) {
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(this.V);
                markerOptions.icon(BitmapDescriptorFactory.fromBitmap(n1(bitmap)));
                this.G.addMarker(markerOptions);
                this.G.moveCamera(CameraUpdateFactory.newLatLngZoom(this.V, 18.0f));
                this.O.post(new q(this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void Z0() {
        if (this.G == null) {
            this.G = this.F.getMap();
        }
        l1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b1(String str) {
        try {
            getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void c1() {
        Rect rect = new Rect();
        getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        this.G.moveCamera(CameraUpdateFactory.scrollBy(0.0f, (this.O.getHeight() - rect.top) / 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void d1(View view) {
        finish();
    }

    public final /* synthetic */ void g1(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.J.setText(str);
    }

    public final /* synthetic */ void h1(Boolean bool) {
        t1(this.M, bool != null && bool.booleanValue());
    }

    public final /* synthetic */ void i1(mm0 mm0Var, View view) {
        o1();
        mm0Var.dismiss();
    }

    public final /* synthetic */ void j1(mm0 mm0Var, View view) {
        p1();
        mm0Var.dismiss();
    }

    public final /* synthetic */ void k1(String str) {
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        a.u(this).i().E0(str).v0(new AMapLiteActivity$a(this));
    }

    public final void l1() {
        try {
            MyLocationStyle myLocationStyle = new MyLocationStyle();
            myLocationStyle.myLocationType(1);
            myLocationStyle.interval(2000L);
            myLocationStyle.showMyLocation(true);
            this.G.setMyLocationStyle(myLocationStyle);
            this.G.getUiSettings().setMyLocationButtonEnabled(false);
            this.G.getUiSettings().setZoomControlsEnabled(false);
            this.G.setMyLocationEnabled(false);
            this.G.setMapType(1);
            u1();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1() {
        boolean zB1 = b1("com.baidu.BaiduMap");
        boolean zB2 = b1("com.autonavi.minimap");
        if (!zB2 && !zB1) {
            r05.a(this, getString(R.string.U0), 1);
            return;
        }
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.h0, (ViewGroup) null);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.v4);
        TextView textView = (TextView) viewInflate.findViewById(R.id.Y6);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.E2);
        linearLayout2.setVisibility(zB2 ? 0 : 8);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.H2);
        linearLayout3.setVisibility(zB1 ? 0 : 8);
        new js2(this).setView(viewInflate);
        mm0 mm0Var = new mm0(this, viewInflate, true);
        linearLayout.setOnClickListener(new w(mm0Var));
        textView.setOnClickListener(new x(mm0Var));
        linearLayout2.setOnClickListener(new y(this, mm0Var));
        linearLayout3.setOnClickListener(new z(this, mm0Var));
        mm0Var.show();
    }

    public final Bitmap n1(Bitmap bitmap) {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.A);
        int i = this.T;
        Bitmap bitmapS1 = s1(bitmapDecodeResource, i, i);
        int i2 = this.T;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2 + 10, i2 + 10, bitmapS1.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmapS1, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap, ((this.T - bitmap.getWidth()) / 2) + 2, ((this.T - bitmap.getHeight()) / 2) + 5, (Paint) null);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o1() {
        try {
            String strE = this.P.e();
            JSONObject object = JSON.parseObject(strE);
            AMapLiteActivity$b aMapLiteActivity$bZ1 = z1(39.9076d, 116.3912d);
            if (object != null) {
                aMapLiteActivity$bZ1 = z1(object.getDouble("latitude").doubleValue(), object.getDouble("longitude").doubleValue());
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("amapuri://route/plan/?dlat=" + aMapLiteActivity$bZ1.a + "&dlon=" + aMapLiteActivity$bZ1.b + "&dname=" + this.P.f(strE) + "&dev=0&t=0"));
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setPackage("com.autonavi.minimap");
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // defpackage.oo
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.g);
        MapView mapViewFindViewById = findViewById(R.id.a);
        this.F = mapViewFindViewById;
        mapViewFindViewById.onCreate(bundle);
        a1();
        Z0();
    }

    @Override // defpackage.oo
    public void onDestroy() {
        super.onDestroy();
        v1();
    }

    public void onResume() {
        super/*bt1*/.onResume();
        this.F.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p1() {
        try {
            String strE = this.P.e();
            JSONObject object = JSON.parseObject(strE);
            AMapLiteActivity$b aMapLiteActivity$bY1 = y1(39.9076d, 116.3912d);
            if (object != null) {
                aMapLiteActivity$bY1 = y1(object.getDouble("latitude").doubleValue(), object.getDouble("longitude").doubleValue());
            }
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("baidumap://map/direction?destination=name:" + this.P.f(strE) + "|latlng:" + aMapLiteActivity$bY1.a + "," + aMapLiteActivity$bY1.b + "&mode=driving"));
            intent.setPackage("com.baidu.BaiduMap");
            startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r1() {
        boolean z = this.U;
        this.U = !z;
        ImageView imageView = this.I;
        if (z) {
            imageView.setImageResource(R.mipmap.R);
            v1();
            return;
        }
        imageView.setImageResource(R.mipmap.l0);
        this.Q.setStreamVolume(3, this.Q.getStreamMaxVolume(3), 0);
        MediaPlayer mediaPlayerCreate = this.R;
        if (mediaPlayerCreate == null) {
            mediaPlayerCreate = MediaPlayer.create((Context) this, R.raw.a);
            this.R = mediaPlayerCreate;
        }
        mediaPlayerCreate.setLooping(true);
        this.R.start();
    }

    public final Bitmap s1(Bitmap bitmap, int i, int i2) {
        return Bitmap.createScaledBitmap(bitmap, i, Math.round(i * (bitmap.getHeight() / bitmap.getWidth())), true);
    }

    public final void t1(LinearLayout linearLayout, boolean z) {
        linearLayout.setAlpha(z ? 1.0f : 0.8f);
        linearLayout.setClickable(z);
        linearLayout.setEnabled(z);
        for (int i = 0; i < linearLayout.getChildCount(); i++) {
            linearLayout.getChildAt(i).setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public final void u1() {
        try {
            String strE = new nw3().e();
            if (strE != null) {
                JSONObject object = JSON.parseObject(strE);
                AMapLiteActivity$b aMapLiteActivity$bZ1 = z1(39.9076d, 116.3912d);
                if (object != null) {
                    aMapLiteActivity$bZ1 = z1(object.getDouble("latitude").doubleValue(), object.getDouble("longitude").doubleValue());
                }
                this.V = new LatLng(aMapLiteActivity$bZ1.a, aMapLiteActivity$bZ1.b);
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.i);
                int i = this.T;
                X0(s1(bitmapDecodeResource, i, i));
            }
            DeviceInfoRepository.getInstance().getModelUrl().h(this, new p(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void v1() {
        int i;
        try {
            AudioManager audioManager = this.Q;
            if (audioManager != null && (i = this.S) != -1) {
                audioManager.setStreamVolume(3, i, 0);
            }
            MediaPlayer mediaPlayer = this.R;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                this.R.release();
                this.R = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
