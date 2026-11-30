package com.amap.api.mapcore2d;

import android.graphics.Canvas;
import android.os.Handler;
import android.os.RemoteException;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.GroundOverlayOptions;
import com.amap.api.maps2d.model.PolygonOptions;
import com.amap.api.maps2d.model.PolylineOptions;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class v {
    private static int b;
    y a;
    private CopyOnWriteArrayList<ad> c = new CopyOnWriteArrayList<>();
    private v$a d = new v$a(this, null);
    private Handler e = new Handler();
    private Runnable f = new v$1(this);

    public v(y yVar) {
        this.a = yVar;
    }

    private ad c(String str) throws RemoteException {
        for (ad adVar : this.c) {
            if (adVar != null && adVar.getId().equals(str)) {
                return adVar;
            }
        }
        return null;
    }

    public void a(Canvas canvas) {
        Object[] array = this.c.toArray();
        Arrays.sort(array, this.d);
        this.c.clear();
        for (Object obj : array) {
            try {
                this.c.add((ad) obj);
            } catch (Throwable th) {
                cm.a(th, "GLOverlayLayer", "draw");
            }
        }
        int size = this.c.size();
        for (ad adVar : this.c) {
            try {
                if (adVar.isVisible()) {
                    if (size <= 20) {
                        adVar.a(canvas);
                    } else if (adVar.a()) {
                        adVar.a(canvas);
                    }
                }
            } catch (RemoteException e) {
                cm.a(e, "GLOverlayLayer", "draw");
            }
        }
    }

    public void b() {
        try {
            Iterator<ad> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().destroy();
            }
            a();
        } catch (Exception e) {
            cm.a(e, "GLOverlayLayer", "destory");
            e.getMessage();
        }
    }

    private void c() {
        this.e.removeCallbacks(this.f);
        this.e.postDelayed(this.f, 10L);
    }

    public static /* synthetic */ v$a b(v vVar) {
        return vVar.d;
    }

    public boolean b(String str) throws RemoteException {
        try {
            ad adVarC = c(str);
            if (adVarC != null) {
                return this.c.remove(adVarC);
            }
            return false;
        } catch (Throwable th) {
            cm.a(th, "GLOverlayLayer", "removeOverlay");
            return false;
        }
    }

    public static synchronized String a(String str) {
        b++;
        return str + b;
    }

    public void a() {
        Iterator<ad> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        try {
            Iterator<ad> it2 = this.c.iterator();
            while (it2.hasNext()) {
                it2.next().destroy();
            }
            this.c.clear();
        } catch (Exception e) {
            cm.a(e, "GLOverlayLayer", "clear");
            e.getMessage();
        }
    }

    public void a(ad adVar) throws RemoteException {
        try {
            b(adVar.getId());
            this.c.add(adVar);
            c();
        } catch (Throwable th) {
            cm.a(th, "GLOverlayLayer", "addOverlay");
        }
    }

    public static /* synthetic */ CopyOnWriteArrayList a(v vVar) {
        return vVar.c;
    }

    public synchronized ag a(PolylineOptions polylineOptions) throws RemoteException {
        if (polylineOptions == null) {
            return null;
        }
        bf bfVar = new bf(this.a);
        bfVar.setColor(polylineOptions.getColor());
        bfVar.setDottedLine(polylineOptions.isDottedLine());
        bfVar.setGeodesic(polylineOptions.isGeodesic());
        bfVar.setPoints(polylineOptions.getPoints());
        bfVar.setVisible(polylineOptions.isVisible());
        bfVar.setWidth(polylineOptions.getWidth());
        bfVar.setZIndex(polylineOptions.getZIndex());
        a(bfVar);
        return bfVar;
    }

    public synchronized af a(PolygonOptions polygonOptions) throws RemoteException {
        if (polygonOptions == null) {
            return null;
        }
        be beVar = new be(this.a);
        beVar.setFillColor(polygonOptions.getFillColor());
        beVar.setPoints(polygonOptions.getPoints());
        beVar.setVisible(polygonOptions.isVisible());
        beVar.setStrokeWidth(polygonOptions.getStrokeWidth());
        beVar.setZIndex(polygonOptions.getZIndex());
        beVar.setStrokeColor(polygonOptions.getStrokeColor());
        a(beVar);
        return beVar;
    }

    public synchronized z a(CircleOptions circleOptions) throws RemoteException {
        if (circleOptions == null) {
            return null;
        }
        o oVar = new o(this.a);
        oVar.setFillColor(circleOptions.getFillColor());
        oVar.setCenter(circleOptions.getCenter());
        oVar.setVisible(circleOptions.isVisible());
        oVar.setStrokeWidth(circleOptions.getStrokeWidth());
        oVar.setZIndex(circleOptions.getZIndex());
        oVar.setStrokeColor(circleOptions.getStrokeColor());
        oVar.setRadius(circleOptions.getRadius());
        a(oVar);
        return oVar;
    }

    public synchronized aa a(GroundOverlayOptions groundOverlayOptions) throws RemoteException {
        if (groundOverlayOptions == null) {
            return null;
        }
        x xVar = new x(this.a);
        xVar.setAnchor(groundOverlayOptions.getAnchorU(), groundOverlayOptions.getAnchorV());
        xVar.setDimensions(groundOverlayOptions.getWidth(), groundOverlayOptions.getHeight());
        xVar.setImage(groundOverlayOptions.getImage());
        xVar.setPosition(groundOverlayOptions.getLocation());
        xVar.setPositionFromBounds(groundOverlayOptions.getBounds());
        xVar.setBearing(groundOverlayOptions.getBearing());
        xVar.setTransparency(groundOverlayOptions.getTransparency());
        xVar.setVisible(groundOverlayOptions.isVisible());
        xVar.setZIndex(groundOverlayOptions.getZIndex());
        a(xVar);
        return xVar;
    }
}
