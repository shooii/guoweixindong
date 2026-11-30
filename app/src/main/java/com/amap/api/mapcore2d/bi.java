package com.amap.api.mapcore2d;

import android.graphics.Point;
import android.graphics.PointF;
import android.os.RemoteException;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.VisibleRegion;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class bi implements ah {
    private String a = "ProjectionDelegateImp";
    private y b;

    public bi(y yVar) {
        this.b = yVar;
    }

    @Override // com.amap.api.interfaces.IProjection
    public LatLng fromScreenLocation(Point point) throws RemoteException {
        s sVar = new s();
        this.b.a(point.x, point.y, sVar);
        return new LatLng(sVar.b, sVar.a);
    }

    @Override // com.amap.api.interfaces.IProjection
    public VisibleRegion getVisibleRegion() throws RemoteException {
        LatLng latLngFromScreenLocation;
        LatLng latLngFromScreenLocation2;
        LatLng latLngFromScreenLocation3;
        LatLng latLngFromScreenLocation4;
        LatLngBounds latLngBoundsBuild = null;
        try {
            int mapWidth = this.b.getMapWidth();
            int mapHeight = this.b.getMapHeight();
            latLngFromScreenLocation2 = fromScreenLocation(new Point(0, 0));
            try {
                latLngFromScreenLocation4 = fromScreenLocation(new Point(mapWidth, 0));
                try {
                    latLngFromScreenLocation3 = fromScreenLocation(new Point(0, mapHeight));
                    try {
                        latLngFromScreenLocation = fromScreenLocation(new Point(mapWidth, mapHeight));
                        try {
                            latLngBoundsBuild = LatLngBounds.builder().include(latLngFromScreenLocation3).include(latLngFromScreenLocation).include(latLngFromScreenLocation2).include(latLngFromScreenLocation4).build();
                        } catch (Throwable th) {
                            th = th;
                            cm.a(th, this.a, "getVisibleRegion");
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        latLngFromScreenLocation = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    latLngFromScreenLocation = null;
                    latLngFromScreenLocation3 = null;
                }
            } catch (Throwable th4) {
                th = th4;
                latLngFromScreenLocation = null;
                latLngFromScreenLocation3 = null;
                latLngFromScreenLocation4 = latLngFromScreenLocation3;
                cm.a(th, this.a, "getVisibleRegion");
                return new VisibleRegion(latLngFromScreenLocation3, latLngFromScreenLocation, latLngFromScreenLocation2, latLngFromScreenLocation4, latLngBoundsBuild);
            }
        } catch (Throwable th5) {
            th = th5;
            latLngFromScreenLocation = null;
            latLngFromScreenLocation2 = null;
            latLngFromScreenLocation3 = null;
        }
        return new VisibleRegion(latLngFromScreenLocation3, latLngFromScreenLocation, latLngFromScreenLocation2, latLngFromScreenLocation4, latLngBoundsBuild);
    }

    @Override // com.amap.api.interfaces.IProjection
    public PointF toMapLocation(LatLng latLng) throws RemoteException {
        s sVar = new s();
        this.b.a(latLng.latitude, latLng.longitude, sVar);
        return new PointF((float) sVar.a, (float) sVar.b);
    }

    @Override // com.amap.api.interfaces.IProjection
    public Point toScreenLocation(LatLng latLng) throws RemoteException {
        if (latLng == null) {
            return null;
        }
        ae aeVar = new ae();
        this.b.b(latLng.latitude, latLng.longitude, aeVar);
        return new Point(aeVar.a, aeVar.b);
    }
}
