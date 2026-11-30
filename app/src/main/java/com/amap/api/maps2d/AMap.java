package com.amap.api.maps2d;

import android.location.Location;
import android.os.RemoteException;
import android.util.Log;
import com.amap.api.interfaces.IAMap;
import com.amap.api.mapcore2d.cm;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.GroundOverlay;
import com.amap.api.maps2d.model.GroundOverlayOptions;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.maps2d.model.Polygon;
import com.amap.api.maps2d.model.PolygonOptions;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.maps2d.model.Text;
import com.amap.api.maps2d.model.TextOptions;
import com.amap.api.maps2d.model.TileOverlay;
import com.amap.api.maps2d.model.TileOverlayOptions;
import defpackage.o;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class AMap {
    public static final String CHINESE = "zh_cn";
    public static final String ENGLISH = "en";
    public static final int MAP_TYPE_NORMAL = 1;
    public static final int MAP_TYPE_SATELLITE = 2;
    private final IAMap a;
    private UiSettings b;
    private Projection c;

    public AMap(IAMap iAMap) {
        this.a = iAMap;
    }

    private IAMap a() {
        return this.a;
    }

    public static String getVersion() {
        return "6.0.0";
    }

    public final Circle addCircle(CircleOptions circleOptions) {
        try {
            return a().addCircle(circleOptions);
        } catch (Throwable th) {
            cm.a(th, "AMap", "addCircle");
            return null;
        }
    }

    public final GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions) {
        try {
            return a().addGroundOverlay(groundOverlayOptions);
        } catch (Throwable th) {
            cm.a(th, "AMap", "addGroundOverlay");
            return null;
        }
    }

    public final Marker addMarker(MarkerOptions markerOptions) {
        try {
            return a().addMarker(markerOptions);
        } catch (Throwable th) {
            cm.a(th, "AMap", "addMarker");
            return null;
        }
    }

    public final Polygon addPolygon(PolygonOptions polygonOptions) {
        try {
            return a().addPolygon(polygonOptions);
        } catch (Throwable th) {
            cm.a(th, "AMap", "addPolygon");
            return null;
        }
    }

    public final Polyline addPolyline(PolylineOptions polylineOptions) {
        try {
            return a().addPolyline(polylineOptions);
        } catch (Throwable th) {
            cm.a(th, "AMap", "addPolyline");
            return null;
        }
    }

    public final Text addText(TextOptions textOptions) {
        try {
            return this.a.addText(textOptions);
        } catch (Throwable th) {
            cm.a(th, "AMap", "addText");
            return null;
        }
    }

    public final TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions) {
        try {
            return a().addTileOverlay(tileOverlayOptions);
        } catch (RemoteException e) {
            cm.a(e, "AMap", "addtileOverlay");
            o.a(e);
            return null;
        }
    }

    public final void animateCamera(CameraUpdate cameraUpdate, long j, AMap$CancelableCallback aMap$CancelableCallback) {
        if (j <= 0) {
            try {
                Log.w("AMap", "durationMs must be positive");
            } catch (Throwable th) {
                cm.a(th, "AMap", "animateCamera");
                return;
            }
        }
        a().animateCameraWithDurationAndCallback(cameraUpdate, j, aMap$CancelableCallback);
    }

    public final void clear() {
        try {
            if (a() != null) {
                a().clear();
            }
        } catch (RemoteException e) {
            cm.a(e, "AMap", "clear");
            o.a(e);
        } catch (Throwable th) {
            cm.a(th, "AMap", "clear");
        }
    }

    public final CameraPosition getCameraPosition() {
        try {
            return a().getCameraPosition();
        } catch (RemoteException e) {
            cm.a(e, "AMap", "getCameraPosition");
            o.a(e);
            return null;
        }
    }

    public final List<Marker> getMapScreenMarkers() {
        try {
            return this.a.getMapScreenMarkers();
        } catch (Throwable th) {
            cm.a(th, "AMap", "getMapScreenaMarkers");
            return null;
        }
    }

    public void getMapScreenShot(AMap$OnMapScreenShotListener aMap$OnMapScreenShotListener) {
        a().getMapScreenShot(aMap$OnMapScreenShotListener);
        invalidate();
    }

    public final int getMapType() {
        try {
            return a().getMapType();
        } catch (RemoteException e) {
            cm.a(e, "AMap", "getMapType");
            o.a(e);
            return 0;
        }
    }

    public final float getMaxZoomLevel() {
        return a().getMaxZoomLevel();
    }

    public final float getMinZoomLevel() {
        return a().getMinZoomLevel();
    }

    public final Location getMyLocation() {
        try {
            return a().getMyLocation();
        } catch (Throwable th) {
            cm.a(th, "AMap", "getMyLocation");
            return null;
        }
    }

    public final Projection getProjection() {
        try {
            Projection projection = this.c;
            if (projection != null) {
                return projection;
            }
            Projection aMapProjection = a().getAMapProjection();
            this.c = aMapProjection;
            return aMapProjection;
        } catch (Throwable th) {
            cm.a(th, "AMap", "getProjection");
            return null;
        }
    }

    public float getScalePerPixel() {
        return a().getScalePerPixel();
    }

    public final UiSettings getUiSettings() {
        try {
            UiSettings uiSettings = this.b;
            if (uiSettings != null) {
                return uiSettings;
            }
            UiSettings aMapUiSettings = a().getAMapUiSettings();
            this.b = aMapUiSettings;
            return aMapUiSettings;
        } catch (Throwable th) {
            cm.a(th, "AMap", "getUiSettings");
            return null;
        }
    }

    public void invalidate() {
        postInvalidate();
    }

    public final boolean isMyLocationEnabled() {
        try {
            return a().isMyLocationEnabled();
        } catch (Throwable th) {
            cm.a(th, "AMap", "isMyLocationEnabled");
            return false;
        }
    }

    public final boolean isTrafficEnabled() {
        try {
            return a().isTrafficEnabled();
        } catch (RemoteException e) {
            cm.a(e, "AMap", "isTrafficEnable");
            o.a(e);
            return false;
        }
    }

    public final void moveCamera(CameraUpdate cameraUpdate) {
        try {
            a().moveCamera(cameraUpdate);
        } catch (Throwable th) {
            cm.a(th, "AMap", "moveCamera");
        }
    }

    public void postInvalidate() {
        a().AMapInvalidate();
    }

    public void removecache() {
        try {
            this.a.removecache();
        } catch (Throwable th) {
            cm.a(th, "AMap", "removecache");
        }
    }

    public final void setInfoWindowAdapter(AMap$InfoWindowAdapter aMap$InfoWindowAdapter) {
        try {
            a().setInfoWindowAdapter(aMap$InfoWindowAdapter);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setInfoWindowAdapter");
        }
    }

    public final void setLocationSource(LocationSource locationSource) {
        try {
            a().setLocationSource(locationSource);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setLocationSource");
        }
    }

    public void setMapLanguage(String str) {
        try {
            this.a.setMapLanguage(str);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setMapLanguage");
        }
    }

    public final void setMapType(int i) {
        try {
            a().setMapType(i);
        } catch (RemoteException e) {
            cm.a(e, "AMap", "setMapType");
            o.a(e);
        }
    }

    public final void setMyLocationEnabled(boolean z) {
        try {
            a().setMyLocationEnabled(z);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setMyLocationEnabled");
        }
    }

    public final void setMyLocationRotateAngle(float f) {
        try {
            this.a.setMyLocationRotateAngle(f);
        } catch (RemoteException e) {
            cm.a(e, "AMap", "setMyLocationRoteteAngle");
            o.a(e);
        }
    }

    public final void setMyLocationStyle(MyLocationStyle myLocationStyle) {
        try {
            a().setMyLocationStyle(myLocationStyle);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setMyLocationStyle");
        }
    }

    public final void setMyLocationType(int i) {
        try {
            a().setMyLocationType(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void setOnCameraChangeListener(AMap$OnCameraChangeListener aMap$OnCameraChangeListener) {
        try {
            a().setOnCameraChangeListener(aMap$OnCameraChangeListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setOnCameraChangeListener");
        }
    }

    public final void setOnInfoWindowClickListener(AMap$OnInfoWindowClickListener aMap$OnInfoWindowClickListener) {
        try {
            a().setOnInfoWindowClickListener(aMap$OnInfoWindowClickListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setOnInfoWindowClickListener");
        }
    }

    public final void setOnMapClickListener(AMap$OnMapClickListener aMap$OnMapClickListener) {
        try {
            a().setOnMapClickListener(aMap$OnMapClickListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setOnMapClickListener");
        }
    }

    public final void setOnMapLoadedListener(AMap$OnMapLoadedListener aMap$OnMapLoadedListener) {
        try {
            a().setOnMaploadedListener(aMap$OnMapLoadedListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setOnMapLoadedListener");
        }
    }

    public final void setOnMapLongClickListener(AMap$OnMapLongClickListener aMap$OnMapLongClickListener) {
        try {
            a().setOnMapLongClickListener(aMap$OnMapLongClickListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setOnMapLongClickListener");
        }
    }

    public final void setOnMapTouchListener(AMap$OnMapTouchListener aMap$OnMapTouchListener) {
        try {
            this.a.setOnMapTouchListener(aMap$OnMapTouchListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setOnMapTouchListener");
        }
    }

    public final void setOnMarkerClickListener(AMap$OnMarkerClickListener aMap$OnMarkerClickListener) {
        try {
            a().setOnMarkerClickListener(aMap$OnMarkerClickListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setOnMarkerClickListener");
        }
    }

    public final void setOnMarkerDragListener(AMap$OnMarkerDragListener aMap$OnMarkerDragListener) {
        try {
            a().setOnMarkerDragListener(aMap$OnMarkerDragListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setOnMarkerDragListener");
        }
    }

    public final void setOnMyLocationChangeListener(AMap$OnMyLocationChangeListener aMap$OnMyLocationChangeListener) {
        try {
            a().setOnMyLocationChangeListener(aMap$OnMyLocationChangeListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setOnMyLocaitonChangeListener");
        }
    }

    public void setTrafficEnabled(boolean z) {
        try {
            a().setTrafficEnabled(z);
        } catch (Throwable th) {
            cm.a(th, "AMap", "setTradficEnabled");
        }
    }

    public final void stopAnimation() {
        try {
            a().stopAnimation();
        } catch (Throwable th) {
            cm.a(th, "AMap", "stopAnimation");
        }
    }

    public void removecache(AMap$OnCacheRemoveListener aMap$OnCacheRemoveListener) {
        try {
            this.a.removecache(aMap$OnCacheRemoveListener);
        } catch (Throwable th) {
            cm.a(th, "AMap", "removecache");
        }
    }

    public final void animateCamera(CameraUpdate cameraUpdate, AMap$CancelableCallback aMap$CancelableCallback) {
        try {
            a().animateCameraWithCallback(cameraUpdate, aMap$CancelableCallback);
        } catch (Throwable th) {
            cm.a(th, "AMap", "animateCamera");
        }
    }

    public final void animateCamera(CameraUpdate cameraUpdate) {
        try {
            a().animateCamera(cameraUpdate);
        } catch (Throwable th) {
            cm.a(th, "AMap", "animateCamera");
        }
    }
}
