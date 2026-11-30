package com.amap.api.mapcore2d;

import android.graphics.Point;
import android.os.RemoteException;
import com.amap.api.interfaces.MapCameraMessage;
import com.amap.api.interfaces.MapCameraMessage$Type;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class a {
    private b a;
    private int b;

    public a(b bVar) {
        this.a = bVar;
    }

    public void a(MapCameraMessage mapCameraMessage) throws RemoteException {
        try {
            b bVar = this.a;
            if (bVar != null && bVar.i() != null) {
                float zoomLevel = this.a.getZoomLevel();
                MapCameraMessage$Type mapCameraMessage$Type = mapCameraMessage.nowType;
                if (mapCameraMessage$Type == MapCameraMessage$Type.scrollBy) {
                    aq aqVar = this.a.b;
                    if (aqVar != null) {
                        aqVar.d((int) mapCameraMessage.xPixel, (int) mapCameraMessage.yPixel);
                    }
                    this.a.postInvalidate();
                } else if (mapCameraMessage$Type == MapCameraMessage$Type.zoomIn) {
                    this.a.i().a(true);
                } else if (mapCameraMessage$Type == MapCameraMessage$Type.zoomOut) {
                    this.a.i().a(false);
                } else if (mapCameraMessage$Type == MapCameraMessage$Type.zoomTo) {
                    this.a.i().c(mapCameraMessage.zoom);
                } else if (mapCameraMessage$Type == MapCameraMessage$Type.zoomBy) {
                    float fA = this.a.a(mapCameraMessage.amount + zoomLevel);
                    Point point = mapCameraMessage.focus;
                    float f = fA - zoomLevel;
                    b bVar2 = this.a;
                    if (point != null) {
                        bVar2.a(f, point, false, 0L);
                    } else {
                        bVar2.i().c(fA);
                    }
                } else if (mapCameraMessage$Type == MapCameraMessage$Type.newCameraPosition) {
                    CameraPosition cameraPosition = mapCameraMessage.cameraPosition;
                    if (cameraPosition != null) {
                        LatLng latLng = cameraPosition.target;
                        this.a.i().a(new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d)), cameraPosition.zoom);
                    }
                } else if (mapCameraMessage$Type == MapCameraMessage$Type.changeCenter) {
                    LatLng latLng2 = mapCameraMessage.cameraPosition.target;
                    this.a.i().a(new w((int) (latLng2.latitude * 1000000.0d), (int) (latLng2.longitude * 1000000.0d)));
                } else if (mapCameraMessage$Type == MapCameraMessage$Type.newLatLngBounds || mapCameraMessage$Type == MapCameraMessage$Type.newLatLngBoundsWithSize) {
                    this.a.a(mapCameraMessage, false, -1L);
                } else {
                    mapCameraMessage.isChangeFinished = true;
                }
                if (zoomLevel != this.b && this.a.c().isScaleControlsEnabled()) {
                    this.a.s();
                }
                l.a().b();
            }
        } catch (Exception e) {
            cm.a(e, "AMapCallback", "runCameraUpdate");
        }
    }
}
