package com.amap.api.mapcore2d;

import android.animation.Animator$AnimatorListener;
import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;
import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import com.amap.api.maps2d.CameraUpdateFactory;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class bc {
    ValueAnimator b;
    private y e;
    private Marker f;
    private Circle g;
    private MyLocationStyle h;
    private LatLng i;
    private double j;
    private Context k;
    private bl l;
    private int m = 1;
    private boolean n = false;
    private final String o = "location_map_gps_locked.png";
    private final String p = "location_map_gps_3d.png";
    private BitmapDescriptor q = null;
    private boolean r = false;
    private boolean s = false;
    private boolean t = false;
    private boolean u = false;
    private boolean v = false;
    bc$a a = null;
    Animator$AnimatorListener c = new bc$1(this);
    ValueAnimator$AnimatorUpdateListener d = new bc$2(this);

    public bc(y yVar, Context context) {
        Context applicationContext = context.getApplicationContext();
        this.k = applicationContext;
        this.e = yVar;
        this.l = new bl(applicationContext, yVar);
        a(1, true);
    }

    private void b(float f) {
        if (this.t) {
            float f2 = f % 360.0f;
            if (f2 > 180.0f) {
                f2 -= 360.0f;
            } else if (f2 < -180.0f) {
                f2 += 360.0f;
            }
            Marker marker = this.f;
            if (marker != null) {
                marker.setRotateAngle(-f2);
            }
        }
    }

    private void c() {
        if (this.r) {
            if (this.s && this.n) {
                return;
            }
            this.n = true;
            try {
                this.e.animateCamera(CameraUpdateFactory.changeLatLng(this.i));
            } catch (Throwable th) {
                Cdo.c(th, "MyLocationOverlay", "moveMapToLocation");
                th.printStackTrace();
            }
        }
    }

    private void d() {
        MyLocationStyle myLocationStyle = this.h;
        if (myLocationStyle == null) {
            MyLocationStyle myLocationStyle2 = new MyLocationStyle();
            this.h = myLocationStyle2;
            myLocationStyle2.myLocationIcon(BitmapDescriptorFactory.fromAsset("location_map_gps_locked.png"));
            f();
            return;
        }
        if (myLocationStyle.getMyLocationIcon() == null || this.h.getMyLocationIcon().getBitmap() == null) {
            this.h.myLocationIcon(BitmapDescriptorFactory.fromAsset("location_map_gps_locked.png"));
        }
        f();
    }

    private void e() {
        Circle circle = this.g;
        if (circle != null) {
            try {
                this.e.removeGLOverlay(circle.getId());
            } catch (Throwable th) {
                Cdo.c(th, "MyLocationOverlay", "locationIconRemove");
                th.printStackTrace();
            }
            this.g = null;
        }
        Marker marker = this.f;
        if (marker != null) {
            marker.remove();
            this.f.destroy();
            this.f = null;
            bl blVar = this.l;
            if (blVar != null) {
                blVar.a((Marker) null);
            }
        }
    }

    private void f() {
        try {
            Circle circleAddCircle = this.g;
            if (circleAddCircle == null) {
                circleAddCircle = this.e.addCircle(new CircleOptions().zIndex(1.0f));
                this.g = circleAddCircle;
            }
            if (circleAddCircle != null) {
                if (circleAddCircle.getStrokeWidth() != this.h.getStrokeWidth()) {
                    this.g.setStrokeWidth(this.h.getStrokeWidth());
                }
                if (this.g.getFillColor() != this.h.getRadiusFillColor()) {
                    this.g.setFillColor(this.h.getRadiusFillColor());
                }
                if (this.g.getStrokeColor() != this.h.getStrokeColor()) {
                    this.g.setStrokeColor(this.h.getStrokeColor());
                }
                LatLng latLng = this.i;
                if (latLng != null) {
                    this.g.setCenter(latLng);
                }
                this.g.setRadius(this.j);
                this.g.setVisible(true);
            }
            Marker markerAddMarker = this.f;
            if (markerAddMarker == null) {
                markerAddMarker = this.e.addMarker(new MarkerOptions().visible(false));
                this.f = markerAddMarker;
            }
            if (markerAddMarker != null) {
                markerAddMarker.setAnchor(this.h.getAnchorU(), this.h.getAnchorV());
                if (this.f.getIcons() == null || this.f.getIcons().size() == 0) {
                    this.f.setIcon(this.h.getMyLocationIcon());
                } else if (this.h.getMyLocationIcon() != null && !this.f.getIcons().get(0).equals(this.h.getMyLocationIcon())) {
                    this.f.setIcon(this.h.getMyLocationIcon());
                }
                LatLng latLng2 = this.i;
                if (latLng2 != null) {
                    this.f.setPosition(latLng2);
                    this.f.setVisible(true);
                }
            }
            c();
            bl blVar = this.l;
            if (blVar != null) {
                blVar.a(this.f);
            }
        } catch (Throwable th) {
            Cdo.c(th, "MyLocationOverlay", "myLocStyle");
            th.printStackTrace();
        }
    }

    public void a(Location location) {
        if (location == null) {
            return;
        }
        MyLocationStyle myLocationStyle = this.h;
        if (myLocationStyle != null) {
            a(myLocationStyle.isMyLocationShowing());
            if (!this.h.isMyLocationShowing()) {
                return;
            }
        }
        this.i = new LatLng(location.getLatitude(), location.getLongitude());
        this.j = location.getAccuracy();
        if (this.f == null && this.g == null) {
            d();
        }
        Circle circle = this.g;
        if (circle != null) {
            try {
                double d = this.j;
                if (d != -1.0d) {
                    circle.setRadius(d);
                }
            } catch (Throwable th) {
                Cdo.c(th, "MyLocationOverlay", "setCentAndRadius");
                th.printStackTrace();
            }
        }
        b(location.getBearing());
        if (this.i.equals(this.f.getPosition())) {
            c();
        } else {
            a(this.i);
        }
    }

    private void b() {
        this.l.b();
    }

    public static /* synthetic */ Circle b(bc bcVar) {
        return bcVar.g;
    }

    public static /* synthetic */ Marker c(bc bcVar) {
        return bcVar.f;
    }

    public void a(MyLocationStyle myLocationStyle) {
        try {
            this.h = myLocationStyle;
            a(myLocationStyle.isMyLocationShowing());
            if (!this.h.isMyLocationShowing()) {
                bl blVar = this.l;
                if (blVar != null) {
                    blVar.a(false);
                }
                this.m = this.h.getMyLocationType();
                return;
            }
            Marker marker = this.f;
            if (marker == null && this.g == null) {
                return;
            }
            bl blVar2 = this.l;
            if (blVar2 != null) {
                blVar2.a(marker);
            }
            d();
            a(this.h.getMyLocationType());
        } catch (Throwable th) {
            Cdo.c(th, "MyLocationOverlay", "setMyLocationStyle");
            th.printStackTrace();
        }
    }

    public void a(int i) {
        a(i, false);
    }

    private void a(int i, boolean z) {
        this.m = i;
        this.n = false;
        this.r = false;
        this.u = false;
        this.v = false;
        if (i == 1) {
            this.r = true;
            this.s = true;
            this.t = true;
        } else if (i == 2) {
            this.r = true;
            this.s = false;
            this.t = true;
        }
        if (this.l != null) {
            b();
        }
    }

    public static /* synthetic */ void a(bc bcVar) {
        bcVar.c();
    }

    public void a() throws RemoteException {
        e();
        if (this.l != null) {
            b();
            this.l = null;
        }
    }

    public void a(boolean z) {
        Circle circle = this.g;
        if (circle != null && circle.isVisible() != z) {
            this.g.setVisible(z);
        }
        Marker marker = this.f;
        if (marker == null || marker.isVisible() == z) {
            return;
        }
        this.f.setVisible(z);
    }

    public void a(float f) {
        Marker marker = this.f;
        if (marker != null) {
            marker.setRotateAngle(f);
        }
    }

    private void a(LatLng latLng) {
        LatLng position = this.f.getPosition();
        if (position == null) {
            position = new LatLng(0.0d, 0.0d);
        }
        if (this.a == null) {
            this.a = new bc$a(this);
        }
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator == null) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new bc$a(this), position, latLng);
            this.b = valueAnimatorOfObject;
            valueAnimatorOfObject.addListener(this.c);
            this.b.addUpdateListener(this.d);
            this.b.setDuration(1000L);
        } else {
            valueAnimator.setObjectValues(position, latLng);
            this.b.setEvaluator(this.a);
        }
        if (position.latitude == 0.0d && position.longitude == 0.0d) {
            this.b.setDuration(1L);
        } else {
            this.b.setDuration(1000L);
        }
        this.b.start();
    }
}
