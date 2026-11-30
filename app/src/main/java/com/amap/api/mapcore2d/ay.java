package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.RemoteException;
import com.amap.api.interfaces.IMarker;
import com.amap.api.maps2d.model.BitmapDescriptor;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.MarkerOptions;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class ay implements ab {
    private static int a;
    private int e;
    private String f;
    private LatLng g;
    private LatLng h;
    private String i;
    private String j;
    private float k;
    private float l;
    private boolean m;
    private boolean n;
    private at o;
    private Object p;
    private boolean q;
    private ay$a r;
    private int t;
    private int u;
    private float v;
    private int w;
    private int b = 0;
    private float c = BitmapDescriptorFactory.HUE_RED;
    private CopyOnWriteArrayList<BitmapDescriptor> d = null;
    private boolean s = false;

    public ay(MarkerOptions markerOptions, at atVar) {
        this.e = 20;
        this.k = 0.5f;
        this.l = 1.0f;
        this.m = false;
        this.n = true;
        this.q = false;
        this.o = atVar;
        this.q = markerOptions.isGps();
        this.v = markerOptions.getZIndex();
        if (markerOptions.getPosition() != null) {
            if (this.q) {
                try {
                    double[] dArrA = fy.a(markerOptions.getPosition().longitude, markerOptions.getPosition().latitude);
                    this.h = new LatLng(dArrA[1], dArrA[0]);
                } catch (Exception e) {
                    cm.a(e, "MarkerDelegateImp", "MarkerDelegateImp");
                    this.h = markerOptions.getPosition();
                }
            }
            this.g = markerOptions.getPosition();
        }
        this.k = markerOptions.getAnchorU();
        this.l = markerOptions.getAnchorV();
        this.n = markerOptions.isVisible();
        this.j = markerOptions.getSnippet();
        this.i = markerOptions.getTitle();
        this.m = markerOptions.isDraggable();
        this.e = markerOptions.getPeriod();
        this.f = getId();
        a(markerOptions.getIcons());
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() != 0) {
            return;
        }
        a(markerOptions.getIcon());
    }

    @Override // com.amap.api.mapcore2d.ab
    public Rect a() {
        ae aeVarE = e();
        if (aeVarE == null) {
            return new Rect(0, 0, 0, 0);
        }
        try {
            int width = getWidth();
            int height = getHeight();
            Rect rect = new Rect();
            if (this.c == BitmapDescriptorFactory.HUE_RED) {
                int i = aeVarE.b;
                float f = height;
                float f2 = this.l;
                rect.top = (int) (i - (f * f2));
                int i2 = aeVarE.a;
                float f3 = this.k;
                float f4 = width;
                rect.left = (int) (i2 - (f3 * f4));
                rect.bottom = (int) (i + (f * (1.0f - f2)));
                rect.right = (int) (i2 + ((1.0f - f3) * f4));
                return rect;
            }
            float f5 = width;
            float f6 = height;
            ae aeVarA = a((-this.k) * f5, (this.l - 1.0f) * f6);
            ae aeVarA2 = a((-this.k) * f5, this.l * f6);
            ae aeVarA3 = a((1.0f - this.k) * f5, this.l * f6);
            ae aeVarA4 = a((1.0f - this.k) * f5, (this.l - 1.0f) * f6);
            rect.top = aeVarE.b - Math.max(aeVarA.b, Math.max(aeVarA2.b, Math.max(aeVarA3.b, aeVarA4.b)));
            rect.left = aeVarE.a + Math.min(aeVarA.a, Math.min(aeVarA2.a, Math.min(aeVarA3.a, aeVarA4.a)));
            rect.bottom = aeVarE.b - Math.min(aeVarA.b, Math.min(aeVarA2.b, Math.min(aeVarA3.b, aeVarA4.b)));
            rect.right = aeVarE.a + Math.max(aeVarA.a, Math.max(aeVarA2.a, Math.max(aeVarA3.a, aeVarA4.a)));
            return rect;
        } catch (Throwable th) {
            cm.a(th, "MarkerDelegateImp", "getRect");
            return new Rect(0, 0, 0, 0);
        }
    }

    @Override // com.amap.api.mapcore2d.ab
    public s b() {
        s sVar = new s();
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() != 0) {
            sVar.a = getWidth() * this.k;
            sVar.b = getHeight() * this.l;
        }
        return sVar;
    }

    public void c() {
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList == null) {
            this.d = new CopyOnWriteArrayList<>();
        } else {
            copyOnWriteArrayList.clear();
        }
    }

    public ae d() {
        if (getPosition() == null) {
            return null;
        }
        ae aeVar = new ae();
        try {
            w wVar = this.q ? new w((int) (getRealPosition().latitude * 1000000.0d), (int) (getRealPosition().longitude * 1000000.0d)) : new w((int) (getPosition().latitude * 1000000.0d), (int) (getPosition().longitude * 1000000.0d));
            Point point = new Point();
            this.o.a().d().a(wVar, point);
            aeVar.a = point.x;
            aeVar.b = point.y;
            return aeVar;
        } catch (Throwable th) {
            th.printStackTrace();
            return aeVar;
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public void destroy() {
        b bVar;
        Bitmap bitmap;
        try {
            CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
            if (copyOnWriteArrayList == null) {
                this.g = null;
                this.p = null;
                this.r = null;
                return;
            }
            for (BitmapDescriptor bitmapDescriptor : copyOnWriteArrayList) {
                if (bitmapDescriptor != null && (bitmap = bitmapDescriptor.getBitmap()) != null) {
                    bitmap.recycle();
                }
            }
            this.d = null;
            this.g = null;
            this.p = null;
            this.r = null;
            at atVar = this.o;
            if (atVar == null || (bVar = atVar.a) == null) {
                return;
            }
            bVar.postInvalidate();
        } catch (Exception e) {
            cm.a(e, "MarkerDelegateImp", "destroy");
        }
    }

    public ae e() {
        ae aeVarD = d();
        if (aeVarD == null) {
            return null;
        }
        return aeVarD;
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean equalsRemote(IMarker iMarker) {
        if (iMarker != null) {
            return equals(iMarker) || iMarker.getId().equals(getId());
        }
        return false;
    }

    public BitmapDescriptor f() {
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        if (copyOnWriteArrayList.size() == 0) {
            c();
            this.d.add(BitmapDescriptorFactory.defaultMarker());
        } else if (this.d.get(0) == null) {
            this.d.clear();
            return f();
        }
        return this.d.get(0);
    }

    public float g() {
        return this.k;
    }

    @Override // com.amap.api.mapcore2d.ac
    public int getAddIndex() {
        return this.w;
    }

    @Override // com.amap.api.interfaces.IMarker
    public int getHeight() {
        if (f() != null) {
            return f().getHeight();
        }
        return 0;
    }

    @Override // com.amap.api.interfaces.IMarker
    public ArrayList<BitmapDescriptor> getIcons() {
        CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() <= 0) {
            return null;
        }
        ArrayList<BitmapDescriptor> arrayList = new ArrayList<>();
        for (BitmapDescriptor bitmapDescriptor : this.d) {
            if (bitmapDescriptor != null) {
                arrayList.add(bitmapDescriptor);
            }
        }
        return arrayList;
    }

    @Override // com.amap.api.interfaces.IMarker
    public String getId() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        String strA = a("Marker");
        this.f = strA;
        return strA;
    }

    @Override // com.amap.api.interfaces.IMarker
    public Object getObject() {
        return this.p;
    }

    @Override // com.amap.api.interfaces.IMarker
    public int getPeriod() throws RemoteException {
        return this.e;
    }

    @Override // com.amap.api.interfaces.IMarker
    public LatLng getPosition() {
        if (!this.s) {
            return this.g;
        }
        s sVar = new s();
        this.o.a.a(this.t, this.u, sVar);
        return new LatLng(sVar.b, sVar.a);
    }

    @Override // com.amap.api.interfaces.IMarker
    public LatLng getRealPosition() {
        if (!this.s) {
            return this.q ? this.h : this.g;
        }
        s sVar = new s();
        this.o.a.a(this.t, this.u, sVar);
        return new LatLng(sVar.b, sVar.a);
    }

    @Override // com.amap.api.interfaces.IMarker
    public String getSnippet() {
        return this.j;
    }

    @Override // com.amap.api.interfaces.IMarker
    public String getTitle() {
        return this.i;
    }

    @Override // com.amap.api.interfaces.IMarker
    public int getWidth() {
        if (f() != null) {
            return f().getWidth();
        }
        return 0;
    }

    @Override // com.amap.api.interfaces.IMarker, com.amap.api.mapcore2d.ac
    public float getZIndex() {
        return this.v;
    }

    public float h() {
        return this.l;
    }

    @Override // com.amap.api.interfaces.IMarker
    public int hashCodeRemote() {
        return super.hashCode();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void hideInfoWindow() {
        if (isInfoWindowShown()) {
            this.o.e(this);
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean isDraggable() {
        return this.m;
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean isInfoWindowShown() {
        return this.o.f(this);
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean isViewMode() {
        return this.s;
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean isVisible() {
        return this.n;
    }

    @Override // com.amap.api.interfaces.IMarker
    public boolean remove() {
        return this.o.b(this);
    }

    @Override // com.amap.api.mapcore2d.ac
    public void setAddIndex(int i) {
        this.w = i;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setAnchor(float f, float f2) {
        if (this.k == f && this.l == f2) {
            return;
        }
        this.k = f;
        this.l = f2;
        if (isInfoWindowShown()) {
            this.o.e(this);
            this.o.d(this);
        }
        this.o.a().postInvalidate();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setDraggable(boolean z) {
        this.m = z;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setIcon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            try {
                CopyOnWriteArrayList<BitmapDescriptor> copyOnWriteArrayList = this.d;
                if (copyOnWriteArrayList == null) {
                    return;
                }
                copyOnWriteArrayList.clear();
                this.d.add(bitmapDescriptor);
                if (isInfoWindowShown()) {
                    this.o.e(this);
                    this.o.d(this);
                }
                this.o.a().postInvalidate();
            } catch (Throwable th) {
                cm.a(th, "MarkerDelegateImp", "setIcon");
            }
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setIcons(ArrayList<BitmapDescriptor> arrayList) throws RemoteException {
        if (arrayList == null) {
            return;
        }
        a(arrayList);
        if (this.r == null) {
            ay$a ay_a = new ay$a(this, null);
            this.r = ay_a;
            ay_a.start();
        }
        if (isInfoWindowShown()) {
            this.o.e(this);
            this.o.d(this);
        }
        this.o.a().postInvalidate();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setObject(Object obj) {
        this.p = obj;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setPeriod(int i) throws RemoteException {
        if (i <= 1) {
            this.e = 1;
        } else {
            this.e = i;
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setPosition(LatLng latLng) {
        if (latLng == null) {
            return;
        }
        if (this.q) {
            try {
                double[] dArrA = fy.a(latLng.longitude, latLng.latitude);
                this.h = new LatLng(dArrA[1], dArrA[0]);
            } catch (Exception e) {
                cm.a(e, "MarkerDelegateImp", "setPosition");
                this.h = latLng;
            }
        }
        this.s = false;
        this.g = latLng;
        this.o.a().postInvalidate();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setPositionByPixels(int i, int i2) {
        this.t = i;
        this.u = i2;
        this.s = true;
        if (isInfoWindowShown()) {
            showInfoWindow();
        }
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setRotateAngle(float f) {
        this.c = (((-f) % 360.0f) + 360.0f) % 360.0f;
        if (isInfoWindowShown()) {
            this.o.e(this);
            this.o.d(this);
        }
        this.o.a().postInvalidate();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setSnippet(String str) {
        this.j = str;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setTitle(String str) {
        this.i = str;
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setVisible(boolean z) {
        this.n = z;
        if (!z && isInfoWindowShown()) {
            this.o.e(this);
        }
        this.o.a().postInvalidate();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void setZIndex(float f) {
        this.v = f;
        this.o.d();
    }

    @Override // com.amap.api.interfaces.IMarker
    public void showInfoWindow() {
        if (isVisible()) {
            this.o.d(this);
        }
    }

    public static /* synthetic */ int e(ay ayVar) {
        return ayVar.e;
    }

    public static /* synthetic */ int c(ay ayVar) {
        int i = ayVar.b;
        ayVar.b = i + 1;
        return i;
    }

    public static /* synthetic */ int b(ay ayVar) {
        return ayVar.b;
    }

    public static /* synthetic */ at d(ay ayVar) {
        return ayVar.o;
    }

    public static /* synthetic */ CopyOnWriteArrayList a(ay ayVar) {
        return ayVar.d;
    }

    private static String a(String str) {
        a++;
        return str + a;
    }

    public void a(ArrayList<BitmapDescriptor> arrayList) {
        try {
            c();
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    BitmapDescriptor bitmapDescriptor = arrayList.get(i);
                    i++;
                    BitmapDescriptor bitmapDescriptor2 = bitmapDescriptor;
                    if (bitmapDescriptor2 != null) {
                        this.d.add(bitmapDescriptor2.clone());
                    }
                }
                if (arrayList.size() > 1 && this.r == null) {
                    ay$a ay_a = new ay$a(this, null);
                    this.r = ay_a;
                    ay_a.start();
                }
            }
            this.o.a().postInvalidate();
        } catch (Throwable th) {
            cm.a(th, "MarkerDelegateImp", "setBitmapDescriptor");
        }
    }

    private void a(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            c();
            this.d.add(bitmapDescriptor.clone());
        }
        this.o.a().postInvalidate();
    }

    public static /* synthetic */ int a(ay ayVar, int i) {
        ayVar.b = i;
        return i;
    }

    private ae a(float f, float f2) {
        float f3 = (float) ((((double) this.c) * 3.141592653589793d) / 180.0d);
        ae aeVar = new ae();
        double d = f;
        double d2 = f3;
        double d3 = f2;
        aeVar.a = (int) ((Math.cos(d2) * d) + (Math.sin(d2) * d3));
        aeVar.b = (int) ((d3 * Math.cos(d2)) - (d * Math.sin(d2)));
        return aeVar;
    }

    @Override // com.amap.api.mapcore2d.ab
    public void a(LatLng latLng) {
        if (this.q) {
            this.h = latLng;
        } else {
            this.g = latLng;
        }
        try {
            Point screenLocation = this.o.a().getAMapProjection().toScreenLocation(latLng);
            this.t = screenLocation.x;
            this.u = screenLocation.y;
        } catch (Throwable th) {
            cm.a(th, "MarkerDelegateImp", "setOffSetPosition");
        }
    }

    @Override // com.amap.api.mapcore2d.ab
    public void a(Canvas canvas, y yVar) {
        ae aeVarE;
        Bitmap bitmap;
        if (!this.n || getPosition() == null || f() == null) {
            return;
        }
        if (isViewMode()) {
            aeVarE = new ae(this.t, this.u);
        } else {
            aeVarE = e();
        }
        ArrayList<BitmapDescriptor> icons = getIcons();
        if (icons == null) {
            return;
        }
        if (icons.size() > 1) {
            bitmap = icons.get(this.b).getBitmap();
        } else {
            bitmap = icons.size() == 1 ? icons.get(0).getBitmap() : null;
        }
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        canvas.save();
        canvas.rotate(this.c, aeVarE.a, aeVarE.b);
        canvas.drawBitmap(bitmap, aeVarE.a - (g() * bitmap.getWidth()), aeVarE.b - (h() * bitmap.getHeight()), (Paint) null);
        canvas.restore();
    }
}
