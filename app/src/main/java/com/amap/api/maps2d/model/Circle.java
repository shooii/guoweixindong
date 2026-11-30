package com.amap.api.maps2d.model;

import android.os.RemoteException;
import com.amap.api.interfaces.ICircle;
import com.amap.api.mapcore2d.cm;
import defpackage.o;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class Circle {
    private final ICircle a;

    public Circle(ICircle iCircle) {
        this.a = iCircle;
    }

    public boolean contains(LatLng latLng) {
        try {
            ICircle iCircle = this.a;
            if (iCircle != null && latLng != null) {
                return iCircle.contains(latLng);
            }
            return false;
        } catch (RemoteException e) {
            cm.a(e, "Circle", "contains");
            o.a(e);
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Circle)) {
            return false;
        }
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return false;
            }
            return iCircle.equalsRemote(((Circle) obj).a);
        } catch (RemoteException e) {
            cm.a(e, "Circle", "equals");
            o.a(e);
            return false;
        }
    }

    public LatLng getCenter() {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return null;
            }
            return iCircle.getCenter();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "getCenter");
            o.a(e);
            return null;
        }
    }

    public int getFillColor() {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return 0;
            }
            return iCircle.getFillColor();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "getFillColor");
            o.a(e);
            return 0;
        }
    }

    public String getId() {
        try {
            ICircle iCircle = this.a;
            return iCircle == null ? "" : iCircle.getId();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "getId");
            o.a(e);
            return null;
        }
    }

    public double getRadius() {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return 0.0d;
            }
            return iCircle.getRadius();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "getRadius");
            o.a(e);
            return 0.0d;
        }
    }

    public int getStrokeColor() {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return 0;
            }
            return iCircle.getStrokeColor();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "getStrokeColor");
            o.a(e);
            return 0;
        }
    }

    public float getStrokeWidth() {
        try {
            ICircle iCircle = this.a;
            return iCircle == null ? BitmapDescriptorFactory.HUE_RED : iCircle.getStrokeWidth();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "getStrokeWidth");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public float getZIndex() {
        try {
            ICircle iCircle = this.a;
            return iCircle == null ? BitmapDescriptorFactory.HUE_RED : iCircle.getZIndex();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "getZIndex");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public int hashCode() {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return 0;
            }
            return iCircle.hashCodeRemote();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "hashCode");
            o.a(e);
            return 0;
        }
    }

    public boolean isVisible() {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return false;
            }
            return iCircle.isVisible();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "isVisible");
            o.a(e);
            return false;
        }
    }

    public void remove() {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return;
            }
            iCircle.remove();
        } catch (RemoteException e) {
            cm.a(e, "Circle", "remove");
            o.a(e);
        }
    }

    public void setCenter(LatLng latLng) {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return;
            }
            iCircle.setCenter(latLng);
        } catch (RemoteException e) {
            cm.a(e, "Circle", "setCenter");
            o.a(e);
        }
    }

    public void setFillColor(int i) {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return;
            }
            iCircle.setFillColor(i);
        } catch (RemoteException e) {
            cm.a(e, "Circle", "setFillColor");
            o.a(e);
        }
    }

    public void setRadius(double d) {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return;
            }
            iCircle.setRadius(d);
        } catch (RemoteException e) {
            cm.a(e, "Circle", "setRadius");
            o.a(e);
        }
    }

    public void setStrokeColor(int i) {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return;
            }
            iCircle.setStrokeColor(i);
        } catch (RemoteException e) {
            cm.a(e, "Circle", "setStrokeColor");
            o.a(e);
        }
    }

    public void setStrokeWidth(float f) {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return;
            }
            iCircle.setStrokeWidth(f);
        } catch (RemoteException e) {
            cm.a(e, "Circle", "setStrokeWidth");
            o.a(e);
        }
    }

    public void setVisible(boolean z) {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return;
            }
            iCircle.setVisible(z);
        } catch (RemoteException e) {
            cm.a(e, "Circle", "setVisible");
            o.a(e);
        }
    }

    public void setZIndex(float f) {
        try {
            ICircle iCircle = this.a;
            if (iCircle == null) {
                return;
            }
            iCircle.setZIndex(f);
        } catch (RemoteException e) {
            cm.a(e, "Circle", "setZIndex");
            o.a(e);
        }
    }
}
