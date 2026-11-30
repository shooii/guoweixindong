package com.amap.api.maps2d.model;

import android.os.RemoteException;
import com.amap.api.interfaces.IPolygon;
import com.amap.api.mapcore2d.af;
import com.amap.api.mapcore2d.cm;
import defpackage.o;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class Polygon {
    private IPolygon a;

    public Polygon(af afVar) {
        this.a = afVar;
    }

    public boolean contains(LatLng latLng) {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return false;
            }
            return iPolygon.contains(latLng);
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "contains");
            o.a(e);
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Polygon)) {
            return false;
        }
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return false;
            }
            return iPolygon.equalsRemote(((Polygon) obj).a);
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "equeals");
            return false;
        }
    }

    public int getFillColor() {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return 0;
            }
            return iPolygon.getFillColor();
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "getFillColor");
            o.a(e);
            return 0;
        }
    }

    public String getId() {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return null;
            }
            return iPolygon.getId();
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "getId");
            o.a(e);
            return null;
        }
    }

    public List<LatLng> getPoints() {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return null;
            }
            return iPolygon.getPoints();
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "getPoints");
            o.a(e);
            return null;
        }
    }

    public int getStrokeColor() {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return 0;
            }
            return iPolygon.getStrokeColor();
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "getStrokeColor");
            o.a(e);
            return 0;
        }
    }

    public float getStrokeWidth() {
        try {
            IPolygon iPolygon = this.a;
            return iPolygon == null ? BitmapDescriptorFactory.HUE_RED : iPolygon.getStrokeWidth();
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "getStrokeWidth");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public float getZIndex() {
        try {
            IPolygon iPolygon = this.a;
            return iPolygon == null ? BitmapDescriptorFactory.HUE_RED : iPolygon.getZIndex();
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "getZIndex");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public int hashCode() {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return 0;
            }
            return iPolygon.hashCodeRemote();
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "hashCode");
            return super.hashCode();
        }
    }

    public boolean isVisible() {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return true;
            }
            return iPolygon.isVisible();
        } catch (RemoteException e) {
            o.a(e);
            return false;
        }
    }

    public void remove() {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return;
            }
            iPolygon.remove();
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "remove");
            o.a(e);
        }
    }

    public void setFillColor(int i) {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return;
            }
            iPolygon.setFillColor(i);
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "setFillColor");
            o.a(e);
        }
    }

    public void setPoints(List<LatLng> list) {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return;
            }
            iPolygon.setPoints(list);
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "setPoints");
            o.a(e);
        }
    }

    public void setStrokeColor(int i) {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return;
            }
            iPolygon.setStrokeColor(i);
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "setStrokeColor");
            o.a(e);
        }
    }

    public void setStrokeWidth(float f) {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return;
            }
            iPolygon.setStrokeWidth(f);
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "setStrokeWidth");
            o.a(e);
        }
    }

    public void setVisible(boolean z) {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return;
            }
            iPolygon.setVisible(z);
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "setVisible");
            o.a(e);
        }
    }

    public void setZIndex(float f) {
        try {
            IPolygon iPolygon = this.a;
            if (iPolygon == null) {
                return;
            }
            iPolygon.setZIndex(f);
        } catch (RemoteException e) {
            cm.a(e, "Polygon", "setZIndex");
            o.a(e);
        }
    }
}
