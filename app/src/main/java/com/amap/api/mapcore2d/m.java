package com.amap.api.mapcore2d;

import android.graphics.Point;
import com.amap.api.interfaces.MapCameraMessage;
import com.amap.api.interfaces.MapCameraMessage$Type;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m extends MapCameraMessage {
    private float a;
    private float b;
    private ae c;

    private m() {
    }

    public static m a(LatLng latLng, float f, float f2, float f3) {
        return a(CameraPosition.builder().target(latLng).zoom(f).bearing(f2).tilt(f3).build());
    }

    public static m b(LatLng latLng) {
        return a(CameraPosition.builder().target(latLng).build());
    }

    public static m c() {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.zoomOut;
        return mVarA;
    }

    public static m b(float f) {
        return a(f, (Point) null);
    }

    public static m b() {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.zoomIn;
        return mVarA;
    }

    public static m a(float f, float f2) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.scrollBy;
        mVarA.xPixel = f;
        mVarA.yPixel = f2;
        return mVarA;
    }

    public static m a(float f) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.zoomTo;
        mVarA.zoom = f;
        return mVarA;
    }

    public static m a(float f, Point point) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.zoomBy;
        mVarA.amount = f;
        mVarA.focus = point;
        return mVarA;
    }

    public static m a(CameraPosition cameraPosition) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.newCameraPosition;
        mVarA.cameraPosition = cameraPosition;
        return mVarA;
    }

    public static m a(LatLng latLng) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.changeCenter;
        mVarA.cameraPosition = new CameraPosition(latLng, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        return mVarA;
    }

    public static m a(LatLng latLng, float f) {
        return a(CameraPosition.builder().target(latLng).zoom(f).build());
    }

    public static m a() {
        return new m();
    }

    public static m a(ae aeVar, float f, float f2, float f3) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.changeGeoCenterZoomTiltBearing;
        mVarA.c = aeVar;
        mVarA.zoom = f;
        mVarA.b = f2;
        mVarA.a = f3;
        return mVarA;
    }

    public static m a(LatLngBounds latLngBounds, int i) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.newLatLngBounds;
        mVarA.bounds = latLngBounds;
        mVarA.paddingLeft = i;
        mVarA.paddingRight = i;
        mVarA.paddingTop = i;
        mVarA.paddingBottom = i;
        return mVarA;
    }

    public static m a(LatLngBounds latLngBounds, int i, int i2, int i3) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.newLatLngBoundsWithSize;
        mVarA.bounds = latLngBounds;
        mVarA.paddingLeft = i3;
        mVarA.paddingRight = i3;
        mVarA.paddingTop = i3;
        mVarA.paddingBottom = i3;
        mVarA.width = i;
        mVarA.height = i2;
        return mVarA;
    }

    public static MapCameraMessage a(LatLngBounds latLngBounds, int i, int i2, int i3, int i4) {
        m mVarA = a();
        mVarA.nowType = MapCameraMessage$Type.newLatLngBounds;
        mVarA.bounds = latLngBounds;
        mVarA.paddingLeft = i;
        mVarA.paddingRight = i2;
        mVarA.paddingTop = i3;
        mVarA.paddingBottom = i4;
        return mVarA;
    }
}
