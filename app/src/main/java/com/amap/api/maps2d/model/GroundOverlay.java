package com.amap.api.maps2d.model;

import android.os.RemoteException;
import com.amap.api.mapcore2d.aa;
import com.amap.api.mapcore2d.cm;
import defpackage.o;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class GroundOverlay {
    private aa a;

    public GroundOverlay(aa aaVar) {
        this.a = aaVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GroundOverlay)) {
            return false;
        }
        try {
            throw new RemoteException();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "equals");
            o.a(e);
            return false;
        }
    }

    public float getBearing() {
        try {
            aa aaVar = this.a;
            return aaVar == null ? BitmapDescriptorFactory.HUE_RED : aaVar.getBearing();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "getBearing");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public LatLngBounds getBounds() {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return null;
            }
            return aaVar.getBounds();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "getBounds");
            o.a(e);
            return null;
        }
    }

    public float getHeight() {
        try {
            aa aaVar = this.a;
            return aaVar == null ? BitmapDescriptorFactory.HUE_RED : aaVar.getHeight();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "getHeight");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public String getId() {
        try {
            aa aaVar = this.a;
            return aaVar == null ? "" : aaVar.getId();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "getId");
            o.a(e);
            return null;
        }
    }

    public LatLng getPosition() {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return null;
            }
            return aaVar.getPosition();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "getPosition");
            o.a(e);
            return null;
        }
    }

    public float getTransparency() {
        try {
            aa aaVar = this.a;
            return aaVar == null ? BitmapDescriptorFactory.HUE_RED : aaVar.getTransparency();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "getTransparency");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public float getWidth() {
        try {
            aa aaVar = this.a;
            return aaVar == null ? BitmapDescriptorFactory.HUE_RED : aaVar.getWidth();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "getWidth");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public float getZIndex() {
        try {
            aa aaVar = this.a;
            return aaVar == null ? BitmapDescriptorFactory.HUE_RED : aaVar.getZIndex();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "getZIndex");
            o.a(e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public int hashCode() {
        aa aaVar = this.a;
        if (aaVar == null) {
            return 0;
        }
        return aaVar.hashCode();
    }

    public boolean isVisible() {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return false;
            }
            return aaVar.isVisible();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "isVisible");
            o.a(e);
            return false;
        }
    }

    public void remove() {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.remove();
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "remove");
            o.a(e);
        }
    }

    public void setBearing(float f) {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.setBearing(f);
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "setBearing");
            o.a(e);
        }
    }

    public void setDimensions(float f) {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.setDimensions(f);
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "setDimensions");
            o.a(e);
        }
    }

    public void setImage(BitmapDescriptor bitmapDescriptor) {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.setImage(bitmapDescriptor);
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "setImage");
            o.a(e);
        }
    }

    public void setPosition(LatLng latLng) {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.setPosition(latLng);
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "setPosition");
            o.a(e);
        }
    }

    public void setPositionFromBounds(LatLngBounds latLngBounds) {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.setPositionFromBounds(latLngBounds);
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "setPositionFromBounds");
            o.a(e);
        }
    }

    public void setTransparency(float f) {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.setTransparency(f);
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "setTransparency");
            o.a(e);
        }
    }

    public void setVisible(boolean z) {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.setVisible(z);
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "setVisible");
            o.a(e);
        }
    }

    public void setZIndex(float f) {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.setZIndex(f);
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "setZIndex");
            o.a(e);
        }
    }

    public void setDimensions(float f, float f2) {
        try {
            aa aaVar = this.a;
            if (aaVar == null) {
                return;
            }
            aaVar.setDimensions(f, f2);
        } catch (RemoteException e) {
            cm.a(e, "GroundOverlay", "setDimensions");
            o.a(e);
        }
    }
}
