package com.amap.api.maps2d.model;

import android.os.RemoteException;
import com.amap.api.interfaces.IMarker;
import com.amap.api.mapcore2d.cm;
import defpackage.o;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class Marker {
    IMarker a;

    public Marker(IMarker iMarker) {
        this.a = iMarker;
    }

    public void destroy() {
        try {
            IMarker iMarker = this.a;
            if (iMarker != null) {
                iMarker.destroy();
            }
        } catch (Exception e) {
            cm.a(e, "Marker", "destroy");
        }
    }

    public boolean equals(Object obj) {
        IMarker iMarker;
        if ((obj instanceof Marker) && (iMarker = this.a) != null) {
            return iMarker.equalsRemote(((Marker) obj).a);
        }
        return false;
    }

    public ArrayList<BitmapDescriptor> getIcons() {
        try {
            return this.a.getIcons();
        } catch (RemoteException e) {
            cm.a(e, "Marker", "getIcons");
            o.a(e);
            return null;
        }
    }

    public String getId() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return null;
        }
        return iMarker.getId();
    }

    public Object getObject() {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            return iMarker.getObject();
        }
        return null;
    }

    public int getPeriod() {
        try {
            return this.a.getPeriod();
        } catch (RemoteException e) {
            cm.a(e, "Marker", "getPeriod");
            o.a(e);
            return 0;
        }
    }

    public LatLng getPosition() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return null;
        }
        return iMarker.getPosition();
    }

    public String getSnippet() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return null;
        }
        return iMarker.getSnippet();
    }

    public String getTitle() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return null;
        }
        return iMarker.getTitle();
    }

    public float getZIndex() {
        IMarker iMarker = this.a;
        return iMarker == null ? BitmapDescriptorFactory.HUE_RED : iMarker.getZIndex();
    }

    public int hashCode() {
        IMarker iMarker = this.a;
        return iMarker == null ? super.hashCode() : iMarker.hashCodeRemote();
    }

    public void hideInfoWindow() {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.hideInfoWindow();
        }
    }

    public boolean isDraggable() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return false;
        }
        return iMarker.isDraggable();
    }

    public boolean isInfoWindowShown() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return false;
        }
        return iMarker.isInfoWindowShown();
    }

    public boolean isVisible() {
        IMarker iMarker = this.a;
        if (iMarker == null) {
            return false;
        }
        return iMarker.isVisible();
    }

    public void remove() {
        try {
            IMarker iMarker = this.a;
            if (iMarker != null) {
                iMarker.remove();
            }
        } catch (Exception e) {
            cm.a(e, "Marker", "remove");
        }
    }

    public void setAnchor(float f, float f2) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setAnchor(f, f2);
        }
    }

    public void setDraggable(boolean z) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setDraggable(z);
        }
    }

    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        IMarker iMarker = this.a;
        if (iMarker == null || bitmapDescriptor == null) {
            return;
        }
        iMarker.setIcon(bitmapDescriptor);
    }

    public void setIcons(ArrayList<BitmapDescriptor> arrayList) {
        try {
            this.a.setIcons(arrayList);
        } catch (RemoteException e) {
            cm.a(e, "Marker", "setIcons");
            o.a(e);
        }
    }

    public void setObject(Object obj) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setObject(obj);
        }
    }

    public void setPeriod(int i) {
        try {
            IMarker iMarker = this.a;
            if (iMarker != null) {
                iMarker.setPeriod(i);
            }
        } catch (RemoteException e) {
            cm.a(e, "Marker", "setPeriod");
            o.a(e);
        }
    }

    public void setPosition(LatLng latLng) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setPosition(latLng);
        }
    }

    public void setPositionByPixels(int i, int i2) {
        try {
            IMarker iMarker = this.a;
            if (iMarker != null) {
                iMarker.setPositionByPixels(i, i2);
            }
        } catch (RemoteException e) {
            cm.a(e, "Marker", "setPositionByPixels");
            e.printStackTrace();
        }
    }

    public void setRotateAngle(float f) {
        try {
            this.a.setRotateAngle(f);
        } catch (RemoteException e) {
            cm.a(e, "Marker", "setRotateAngle");
            o.a(e);
        }
    }

    public void setSnippet(String str) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setSnippet(str);
        }
    }

    public void setTitle(String str) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setTitle(str);
        }
    }

    public void setVisible(boolean z) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setVisible(z);
        }
    }

    public void setZIndex(float f) {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.setZIndex(f);
        }
    }

    public void showInfoWindow() {
        IMarker iMarker = this.a;
        if (iMarker != null) {
            iMarker.showInfoWindow();
        }
    }

    public Marker(MarkerOptions markerOptions) {
    }
}
