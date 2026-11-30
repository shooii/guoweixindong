package com.amap.api.maps2d.model;

import android.os.RemoteException;
import com.amap.api.interfaces.IPolyline;
import com.amap.api.mapcore2d.cm;
import defpackage.o;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Polyline {
    private final IPolyline a;

    public Polyline(IPolyline iPolyline) {
        this.a = iPolyline;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Polyline)) {
            return false;
        }
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return false;
            }
            return iPolyline.equalsRemote(((Polyline) obj).a);
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "equals");
            o.a(e);
            return false;
        }
    }

    public int getColor() {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return 0;
            }
            return iPolyline.getColor();
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "getColor");
            o.a(e);
            return 0;
        }
    }

    public String getId() {
        try {
            IPolyline iPolyline = this.a;
            return iPolyline == null ? "" : iPolyline.getId();
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "getId");
            o.a(e);
            return null;
        }
    }

    public List<LatLng> getPoints() {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return null;
            }
            return iPolyline.getPoints();
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "getPoints");
            o.a(e);
            return null;
        }
    }

    public float getWidth() {
        try {
            IPolyline iPolyline = this.a;
            return iPolyline == null ? BitmapDescriptorFactory.HUE_RED : iPolyline.getWidth();
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "getWidth");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public float getZIndex() {
        try {
            IPolyline iPolyline = this.a;
            return iPolyline == null ? BitmapDescriptorFactory.HUE_RED : iPolyline.getZIndex();
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "getZIndex");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public int hashCode() {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return 0;
            }
            return iPolyline.hashCodeRemote();
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "hashCode");
            o.a(e);
            return 0;
        }
    }

    public boolean isDottedLine() {
        IPolyline iPolyline = this.a;
        if (iPolyline == null) {
            return false;
        }
        return iPolyline.isDottedLine();
    }

    public boolean isGeodesic() {
        IPolyline iPolyline = this.a;
        if (iPolyline == null) {
            return false;
        }
        return iPolyline.isGeodesic();
    }

    public boolean isVisible() {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return false;
            }
            return iPolyline.isVisible();
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "isVisible");
            o.a(e);
            return false;
        }
    }

    public void remove() {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return;
            }
            iPolyline.remove();
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "remove");
            o.a(e);
        }
    }

    public void setColor(int i) {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return;
            }
            iPolyline.setColor(i);
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "setColor");
            o.a(e);
        }
    }

    public void setDottedLine(boolean z) {
        IPolyline iPolyline = this.a;
        if (iPolyline == null) {
            return;
        }
        iPolyline.setDottedLine(z);
    }

    public void setGeodesic(boolean z) {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null || iPolyline.isGeodesic() == z) {
                return;
            }
            List<LatLng> points = getPoints();
            this.a.setGeodesic(z);
            setPoints(points);
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "setGeodesic");
            o.a(e);
        }
    }

    public void setPoints(List<LatLng> list) {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return;
            }
            iPolyline.setPoints(list);
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "setPoints");
            o.a(e);
        }
    }

    public void setVisible(boolean z) {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return;
            }
            iPolyline.setVisible(z);
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "setVisible");
            o.a(e);
        }
    }

    public void setWidth(float f) {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return;
            }
            iPolyline.setWidth(f);
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "setWidth");
            o.a(e);
        }
    }

    public void setZIndex(float f) {
        try {
            IPolyline iPolyline = this.a;
            if (iPolyline == null) {
                return;
            }
            iPolyline.setZIndex(f);
        } catch (RemoteException e) {
            cm.a(e, "Polyline", "setZIndex");
            o.a(e);
        }
    }
}
