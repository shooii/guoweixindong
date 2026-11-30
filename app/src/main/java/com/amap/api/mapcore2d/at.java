package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Handler;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Marker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class at extends View {
    b a;
    at$a b;
    private ArrayList<aj> c;
    private ArrayList<ab> d;
    private volatile int e;
    private Handler f;
    private Runnable g;
    private ae h;
    private ab i;
    private ab j;
    private float k;
    private CopyOnWriteArrayList<Integer> l;

    public at(Context context, AttributeSet attributeSet, b bVar) {
        super(context, attributeSet);
        this.c = new ArrayList<>(8);
        this.d = new ArrayList<>(8);
        this.e = 0;
        this.b = new at$a();
        this.f = new Handler();
        this.g = new at$1(this);
        this.j = null;
        this.k = BitmapDescriptorFactory.HUE_RED;
        this.l = new CopyOnWriteArrayList<>();
        this.a = bVar;
    }

    private int h() {
        int i = this.e;
        this.e = i + 1;
        return i;
    }

    private void i() {
        ab abVar;
        ArrayList<ab> arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ab abVar2 = arrayList.get(i);
            i++;
            ab abVar3 = abVar2;
            if (abVar3 != null && (abVar = this.i) != null && abVar.getId().equals(abVar3.getId())) {
                try {
                    if (this.i.isViewMode()) {
                        return;
                    }
                } catch (RemoteException e) {
                    cm.a(e, "MapOverlayImageView", "redrawInfoWindow");
                }
                Rect rectA = abVar3.a();
                this.h = new ae(rectA.left + (abVar3.getWidth() / 2), rectA.top);
                this.a.redrawInfoWindow();
            }
        }
    }

    public synchronized void a(Canvas canvas) {
        try {
            i();
            Rect rect = new Rect(0, 0, this.a.getMapWidth(), this.a.getMapHeight());
            ae aeVar = new ae();
            Iterator<ab> it = this.d.iterator();
            Iterator<aj> it2 = this.c.iterator();
            ab abVarB = b(it, rect, aeVar);
            aj ajVarA = a(it2, rect, aeVar);
            while (true) {
                if (abVarB != null || ajVarA != null) {
                    if (abVarB == null) {
                        ajVarA.draw(canvas);
                        ajVarA = a(it2, rect, aeVar);
                    } else if (ajVarA == null) {
                        abVarB.a(canvas, this.a);
                        abVarB = b(it, rect, aeVar);
                    } else if (abVarB.getZIndex() < ajVarA.getZIndex() || (abVarB.getZIndex() == ajVarA.getZIndex() && abVarB.getAddIndex() < ajVarA.getAddIndex())) {
                        abVarB.a(canvas, this.a);
                        abVarB = b(it, rect, aeVar);
                    } else {
                        ajVarA.draw(canvas);
                        ajVarA = a(it2, rect, aeVar);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean b(MotionEvent motionEvent) {
        boolean zA;
        Rect rectA;
        for (int size = this.d.size() - 1; size >= 0; size--) {
            ab abVar = this.d.get(size);
            if (abVar != null && (zA = a((rectA = abVar.a()), (int) motionEvent.getX(), (int) motionEvent.getY()))) {
                this.h = new ae(rectA.left + (abVar.getWidth() / 2), rectA.top);
                this.i = abVar;
            }
        }
        zA = false;
        return zA;
    }

    public synchronized void c() {
        try {
            ArrayList<ab> arrayList = this.d;
            if (arrayList != null) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    ab abVar = arrayList.get(i);
                    i++;
                    abVar.destroy();
                }
                this.d.clear();
            }
            ArrayList<aj> arrayList2 = this.c;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            this.a.postInvalidate();
        } catch (Throwable th) {
            cm.a(th, "MapOverlayImageView", "clear");
        }
    }

    public void d(ab abVar) {
        if (abVar == null) {
            return;
        }
        if (this.h == null) {
            this.h = new ae();
        }
        Rect rectA = abVar.a();
        this.h = new ae(rectA.left + (abVar.getWidth() / 2), rectA.top);
        this.i = abVar;
        try {
            this.a.getMainHandler().post(new at$2(this));
        } catch (Throwable th) {
            cm.a(th, "MapOverlayImageView", "showInfoWindow");
        }
    }

    public void e(ab abVar) {
        if (f(abVar)) {
            this.a.e();
        }
    }

    public void f() {
        try {
            Handler handler = this.f;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            c();
        } catch (Exception e) {
            cm.a(e, "MapOverlayImageView", "destory");
            e.getMessage();
        }
    }

    public synchronized List<Marker> g() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        int i = 0;
        Rect rect = new Rect(0, 0, this.a.getMapWidth(), this.a.getMapHeight());
        ae aeVar = new ae();
        ArrayList<ab> arrayList2 = this.d;
        int size = arrayList2.size();
        while (i < size) {
            ab abVar = arrayList2.get(i);
            i++;
            ab abVar2 = abVar;
            LatLng realPosition = abVar2.getRealPosition();
            if (realPosition == null) {
                break;
            }
            this.a.b(realPosition.latitude, realPosition.longitude, aeVar);
            if (a(rect, aeVar.a, aeVar.b)) {
                arrayList.add(new Marker(abVar2));
            }
        }
        return arrayList;
    }

    public ab e() {
        return this.i;
    }

    public boolean f(ab abVar) {
        return this.a.b(abVar);
    }

    public synchronized void c(ab abVar) {
        if (abVar != null) {
            try {
                ab abVar2 = this.j;
                if (abVar2 != abVar) {
                    if (abVar2 != null && abVar2.getZIndex() == 2.1474836E9f) {
                        this.j.setZIndex(this.k);
                    }
                    this.k = abVar.getZIndex();
                    this.j = abVar;
                    abVar.setZIndex(2.1474836E9f);
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d() {
        this.f.removeCallbacks(this.g);
        this.f.postDelayed(this.g, 5L);
    }

    public int b() {
        return this.d.size();
    }

    public synchronized void b(aj ajVar) {
        this.c.remove(ajVar);
        postInvalidate();
    }

    public synchronized boolean b(ab abVar) {
        boolean zRemove;
        e(abVar);
        zRemove = this.d.remove(abVar);
        postInvalidate();
        this.a.postInvalidate();
        return zRemove;
    }

    private ab b(Iterator<ab> it, Rect rect, ae aeVar) {
        while (it.hasNext()) {
            ab next = it.next();
            LatLng realPosition = next.getRealPosition();
            if (realPosition != null) {
                ae aeVar2 = aeVar;
                this.a.b(realPosition.latitude, realPosition.longitude, aeVar2);
                if (a(rect, aeVar2.a, aeVar2.b)) {
                    return next;
                }
                aeVar = aeVar2;
            }
        }
        return null;
    }

    public static /* synthetic */ ArrayList b(at atVar) {
        return atVar.c;
    }

    public b a() {
        return this.a;
    }

    public synchronized ab a(String str) throws RemoteException {
        ArrayList<ab> arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ab abVar = arrayList.get(i);
            i++;
            ab abVar2 = abVar;
            if (abVar2 != null && abVar2.getId().equals(str)) {
                return abVar2;
            }
        }
        return null;
    }

    public synchronized void a(ab abVar) {
        try {
            e(abVar);
            abVar.setAddIndex(h());
            this.d.remove(abVar);
            this.d.add(abVar);
            Collections.sort(this.d, this.b);
        } catch (Throwable th) {
            cm.a(th, "MapOverlayImageView", "addMarker");
        }
    }

    public synchronized void a(aj ajVar) throws RemoteException {
        this.c.remove(ajVar);
        ajVar.setAddIndex(h());
        this.c.add(ajVar);
        Collections.sort(this.c, this.b);
    }

    public static /* synthetic */ ArrayList a(at atVar) {
        return atVar.d;
    }

    private aj a(Iterator<aj> it, Rect rect, ae aeVar) {
        while (it.hasNext()) {
            aj next = it.next();
            LatLng position = next.getPosition();
            if (position != null) {
                ae aeVar2 = aeVar;
                this.a.b(position.latitude, position.longitude, aeVar2);
                if (a(rect, aeVar2.a, aeVar2.b)) {
                    return next;
                }
                aeVar = aeVar2;
            }
        }
        return null;
    }

    public synchronized ab a(MotionEvent motionEvent) {
        for (int size = this.d.size() - 1; size >= 0; size--) {
            ab abVar = this.d.get(size);
            if (abVar != null && a(abVar.a(), (int) motionEvent.getX(), (int) motionEvent.getY())) {
                return abVar;
            }
        }
        return null;
    }

    public boolean a(Rect rect, int i, int i2) {
        return rect.contains(i, i2);
    }
}
