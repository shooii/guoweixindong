package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.GestureDetector;
import android.view.GestureDetector$OnDoubleTapListener;
import android.view.GestureDetector$OnGestureListener;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup$LayoutParams;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import com.amap.api.interfaces.MapCameraMessage;
import com.amap.api.interfaces.MapCameraMessage$Type;
import com.amap.api.maps2d.AMap$CancelableCallback;
import com.amap.api.maps2d.AMap$InfoWindowAdapter;
import com.amap.api.maps2d.AMap$OnCacheRemoveListener;
import com.amap.api.maps2d.AMap$OnCameraChangeListener;
import com.amap.api.maps2d.AMap$OnInfoWindowClickListener;
import com.amap.api.maps2d.AMap$OnMapClickListener;
import com.amap.api.maps2d.AMap$OnMapLoadedListener;
import com.amap.api.maps2d.AMap$OnMapLongClickListener;
import com.amap.api.maps2d.AMap$OnMapScreenShotListener;
import com.amap.api.maps2d.AMap$OnMapTouchListener;
import com.amap.api.maps2d.AMap$OnMarkerClickListener;
import com.amap.api.maps2d.AMap$OnMarkerDragListener;
import com.amap.api.maps2d.AMap$OnMyLocationChangeListener;
import com.amap.api.maps2d.CameraUpdate;
import com.amap.api.maps2d.LocationSource;
import com.amap.api.maps2d.Projection;
import com.amap.api.maps2d.UiSettings;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.Circle;
import com.amap.api.maps2d.model.CircleOptions;
import com.amap.api.maps2d.model.GroundOverlay;
import com.amap.api.maps2d.model.GroundOverlayOptions;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.LatLngBounds;
import com.amap.api.maps2d.model.Marker;
import com.amap.api.maps2d.model.MarkerOptions;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.maps2d.model.Polygon;
import com.amap.api.maps2d.model.PolygonOptions;
import com.amap.api.maps2d.model.Polyline;
import com.amap.api.maps2d.model.PolylineOptions;
import com.amap.api.maps2d.model.Text;
import com.amap.api.maps2d.model.TextOptions;
import com.amap.api.maps2d.model.TileOverlay;
import com.amap.api.maps2d.model.TileOverlayOptions;
import defpackage.wt3;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class b extends View implements GestureDetector$OnDoubleTapListener, GestureDetector$OnGestureListener, bb$b, bm$a, l$a, n$a, y {
    private static int aH = Color.rgb(222, 215, 214);
    private static Paint aI = null;
    private static Bitmap aJ = null;
    private d A;
    private AMap$OnMyLocationChangeListener B;
    private boolean C;
    private bc D;
    private cd E;
    private bk F;
    private LocationSource G;
    private p H;
    private a I;
    private boolean J;
    private boolean K;
    private AMap$OnCameraChangeListener L;
    private k M;
    private AMap$CancelableCallback N;
    private av O;
    private boolean P;
    private boolean Q;
    private View R;
    private AMap$OnInfoWindowClickListener S;
    private AMap$InfoWindowAdapter T;
    private ay U;
    private AMap$OnMarkerClickListener V;
    private Drawable W;
    private ah Z;
    az a;
    private float aA;
    private float aB;
    private int aC;
    private int aD;
    private long aE;
    private int aF;
    private int aG;
    private int aK;
    private boolean aL;
    private b$a aM;
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private AMap$OnMarkerDragListener ad;
    private AMap$OnMapTouchListener ae;
    private AMap$OnMapLongClickListener af;
    private AMap$OnMapLoadedListener ag;
    private AMap$OnMapClickListener ah;
    private boolean ai;
    private AMap$OnMapScreenShotListener aj;
    private Timer ak;
    private Thread al;
    private TimerTask am;
    private Handler an;
    private Handler ao;
    private Point ap;
    private GestureDetector aq;
    private bb$a ar;
    private ArrayList<GestureDetector$OnGestureListener> as;
    private ArrayList<bb$b> at;
    private Scroller au;
    private int av;
    private int aw;
    private Matrix ax;
    private float ay;
    private boolean az;
    public aq b;
    float[] c;
    boolean d;
    as e;
    ce f;
    public au g;
    protected al h;
    public bu i;
    public at j;
    final Handler k;
    int l;
    float m;
    private Context n;
    private boolean o;
    private boolean p;
    private Marker q;
    private ab r;
    private final int[] s;
    private boolean t;
    private int u;
    private CameraUpdate v;
    private long w;
    private AMap$CancelableCallback x;
    private ap y;
    private Location z;

    public b(Context context) {
        super(context);
        this.o = false;
        this.p = true;
        this.s = new int[]{10000000, 5000000, 2000000, wt3.CUSTOM_ERROR_CODE_BASE, 500000, 200000, 100000, 50000, 30000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 25, 10, 5};
        this.t = true;
        this.u = 1;
        this.c = new float[2];
        this.d = false;
        this.e = new as(this);
        this.C = true;
        this.I = null;
        this.J = false;
        this.K = false;
        this.N = null;
        this.P = false;
        this.Q = false;
        this.W = null;
        this.aa = false;
        this.ab = false;
        this.ac = false;
        this.ai = false;
        this.aj = null;
        this.ak = null;
        this.al = null;
        this.am = new b$1(this);
        this.an = new Handler();
        this.ao = new b$2(this);
        this.k = new b$3(this);
        this.l = 0;
        this.as = new ArrayList<>();
        this.at = new ArrayList<>();
        this.av = 0;
        this.aw = 0;
        this.ax = new Matrix();
        this.ay = 1.0f;
        this.az = false;
        this.aE = 0L;
        this.aF = 0;
        this.aG = 0;
        this.aK = 0;
        this.aL = false;
        this.aM = null;
        this.m = -1.0f;
        x();
        setClickable(true);
        a(context, (AttributeSet) null);
    }

    private void A() {
        if (this.P) {
            this.P = false;
        }
        if (this.ac) {
            this.ac = false;
            m mVarA = m.a();
            mVarA.isChangeFinished = true;
            this.e.a(mVarA);
        }
        if (this.Q) {
            this.Q = false;
            m mVarA2 = m.a();
            mVarA2.isChangeFinished = true;
            this.e.a(mVarA2);
        }
        this.ab = false;
        Marker marker = this.q;
        if (marker != null) {
            AMap$OnMarkerDragListener aMap$OnMarkerDragListener = this.ad;
            if (aMap$OnMarkerDragListener != null) {
                aMap$OnMarkerDragListener.onMarkerDragEnd(marker);
            }
            this.q = null;
            this.r = null;
        }
    }

    private void B() {
        Point point = this.ap;
        if (point == null) {
            return;
        }
        int i = point.x;
        int i2 = this.aF;
        int i3 = point.y;
        int i4 = this.aG;
        point.x = i2;
        point.y = i4;
        this.b.d(i - i2, i3 - i4);
    }

    private CameraPosition C() {
        w wVarH = h();
        if (wVarH == null) {
            return null;
        }
        return CameraPosition.fromLatLngZoom(new LatLng(((double) wVarH.b()) / 1000000.0d, ((double) wVarH.a()) / 1000000.0d), getZoomLevel());
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    private void D() {
        if (this.F == null) {
            return;
        }
        if (this.m == -1.0f) {
            int width = getWidth();
            int height = getHeight();
            int i = this.n.getResources().getDisplayMetrics().densityDpi;
            int i2 = 120;
            if (i <= 120) {
                i2 = 100;
            } else if (i <= 160) {
                if (Math.max(width, height) > 480) {
                    i2 = 100;
                }
            } else if (i <= 240) {
                i2 = Math.min(width, height) >= 1000 ? 60 : 70;
            } else {
                i2 = 50;
                if (i > 320 && i > 480) {
                    i2 = 40;
                }
            }
            this.m = i2 / 100.0f;
        }
        LatLng latLngE = E();
        if (latLngE == null) {
            return;
        }
        float zoomLevel = getZoomLevel();
        float f = this.m;
        double dCos = (float) ((((Math.cos((latLngE.latitude * 3.141592653589793d) / 180.0d) * 2.0d) * 3.141592653589793d) * 6378137.0d) / (Math.pow(2.0d, zoomLevel) * 256.0d));
        int i3 = this.s[(int) zoomLevel];
        int i4 = (int) (((double) i3) / (dCos * ((double) f)));
        String strA = cm.a(i3);
        this.F.a(i4);
        this.F.a(strA);
        this.F.postInvalidate();
    }

    private LatLng E() {
        w wVarH = h();
        if (wVarH == null) {
            return null;
        }
        return new LatLng(r.a(wVarH.b()), r.a(wVarH.a()));
    }

    private ae F() {
        w wVarH = h();
        if (wVarH == null) {
            return null;
        }
        ae aeVar = new ae();
        aeVar.a = (int) wVarH.e();
        aeVar.b = (int) wVarH.f();
        return aeVar;
    }

    private void a(Context context, AttributeSet attributeSet) {
        q.b = cq.c(context);
        this.n = context;
        try {
            this.al = new g(this.n, this);
            this.Z = new bi(this);
            setBackgroundColor(Color.rgb(222, 215, 214));
            n.a().a(this);
            l.a().a(this);
            this.I = new a(this);
            this.A = new d(this);
            this.M = new k(context);
            this.i = new bu(this.n, this);
            this.a = new az(this.n, this, q.j);
            this.i.a(true);
            az azVar = this.a;
            this.O = azVar.h;
            this.b = new aq(azVar);
            this.h = new ca(this);
            this.f = new ce(this.n, this.b, this);
            this.g = new au(this.n, this);
            this.y = new ap(this.n, this.e, this);
            this.E = new cd(this.n, this);
            this.F = new bk(this.n, this);
            this.H = new p(this.n, this.e, this);
            this.j = new at(this.n, attributeSet, this);
            ViewGroup$LayoutParams viewGroup$LayoutParams = new ViewGroup$LayoutParams(-1, -1);
            y();
            this.g.addView(this.i, viewGroup$LayoutParams);
            this.g.addView(this.E, viewGroup$LayoutParams);
            this.g.addView(this.F, viewGroup$LayoutParams);
            this.g.addView(this.j, new au$a(viewGroup$LayoutParams));
            this.g.addView(this.f, new au$a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 83));
            this.g.addView(this.y, new au$a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 83));
            try {
                if (!c().isMyLocationButtonEnabled()) {
                    this.y.setVisibility(8);
                }
            } catch (RemoteException e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "initEnviornment");
            }
            this.H.setVisibility(8);
            this.g.addView(this.H, new au$a(-2, -2, new LatLng(0.0d, 0.0d), 0, 0, 51));
            this.D = new bc(this, this.n);
            this.f.setId(h.a);
            this.al.setName("AuthThread");
            this.al.start();
            if (this.ak == null) {
                Timer timer = new Timer();
                this.ak = timer;
                timer.schedule(this.am, 10000L, 1000L);
            }
            this.G = new c(this.n);
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "initEnviornment");
        }
    }

    public static /* synthetic */ ay g(b bVar) {
        return bVar.U;
    }

    public static /* synthetic */ CameraPosition i(b bVar) {
        return bVar.C();
    }

    public static /* synthetic */ boolean l(b bVar) {
        return bVar.K;
    }

    public static /* synthetic */ LatLng m(b bVar) {
        return bVar.E();
    }

    public static synchronized Paint n() {
        try {
            if (aI == null) {
                Paint paint = new Paint();
                aI = paint;
                paint.setColor(-7829368);
                aI.setAlpha(90);
                aI.setPathEffect(new DashPathEffect(new float[]{2.0f, 2.5f}, 1.0f));
            }
        } catch (Throwable th) {
            throw th;
        }
        return aI;
    }

    private void w() {
        try {
            CameraUpdate cameraUpdate = this.v;
            if (cameraUpdate != null) {
                animateCameraWithDurationAndCallback(cameraUpdate, this.w, this.x);
                this.v = null;
                this.w = 0L;
                this.x = null;
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "handleUnHandleMessage");
        }
    }

    private void x() {
        Method method;
        Method[] methods = View.class.getMethods();
        int length = methods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = methods[i];
            if (method != null && method.getName().equals("setLayerType")) {
                break;
            } else {
                i++;
            }
        }
        if (method != null) {
            try {
                method.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(null)), null);
            } catch (Exception e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "setLayerType");
            }
        }
    }

    private void y() {
        a(this.n);
        this.g.addView(this, 0, new ViewGroup$LayoutParams(-1, -1));
    }

    private void z() {
        this.a.a();
        aq aqVar = this.b;
        if (aqVar != null) {
            aqVar.b(true);
            this.b.e();
        }
        this.b = null;
        this.a = null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void AMapInvalidate() {
        postInvalidate();
        this.g.postInvalidate();
    }

    @Override // com.amap.api.interfaces.IAMap
    public Circle addCircle(CircleOptions circleOptions) throws RemoteException {
        try {
            az azVar = this.a;
            if (azVar == null) {
                return null;
            }
            z zVarA = azVar.f.a(circleOptions);
            postInvalidate();
            if (zVarA != null) {
                return new Circle(zVarA);
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addCircle");
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public GroundOverlay addGroundOverlay(GroundOverlayOptions groundOverlayOptions) throws RemoteException {
        try {
            az azVar = this.a;
            if (azVar == null) {
                return null;
            }
            aa aaVarA = azVar.f.a(groundOverlayOptions);
            postInvalidate();
            if (aaVarA != null) {
                return new GroundOverlay(aaVarA);
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addGroundOverlay");
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Marker addMarker(MarkerOptions markerOptions) throws RemoteException {
        if (markerOptions == null) {
            return null;
        }
        try {
            ay ayVar = new ay(markerOptions, this.j);
            this.j.a(ayVar);
            postInvalidate();
            return new Marker(ayVar);
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addMarker");
            return null;
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public Polygon addPolygon(PolygonOptions polygonOptions) throws RemoteException {
        v vVar;
        try {
            az azVar = this.a;
            if (azVar != null && (vVar = azVar.f) != null) {
                af afVarA = vVar.a(polygonOptions);
                postInvalidate();
                if (afVarA != null) {
                    return new Polygon(afVarA);
                }
                return null;
            }
            return null;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addPolygon");
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public Polyline addPolyline(PolylineOptions polylineOptions) throws RemoteException {
        try {
            if (this.a == null) {
                return null;
            }
            ag agVarA = a().f.a(polylineOptions);
            postInvalidate();
            if (agVarA != null) {
                return new Polyline(agVarA);
            }
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "addPolyline");
        }
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public Text addText(TextOptions textOptions) throws RemoteException {
        bp bpVar = new bp(this, textOptions, this.j);
        this.j.a(bpVar);
        postInvalidate();
        return new Text(bpVar);
    }

    @Override // com.amap.api.interfaces.IAMap
    public TileOverlay addTileOverlay(TileOverlayOptions tileOverlayOptions) throws RemoteException {
        if (this.a == null) {
            return null;
        }
        bu buVar = this.i;
        az azVar = this.a;
        bt btVar = new bt(tileOverlayOptions, buVar, azVar.h, azVar, this.n);
        this.i.a(btVar);
        postInvalidate();
        return new TileOverlay(btVar);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void animateCamera(CameraUpdate cameraUpdate) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        animateCameraWithCallback(cameraUpdate, null);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void animateCameraWithCallback(CameraUpdate cameraUpdate, AMap$CancelableCallback aMap$CancelableCallback) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        try {
            animateCameraWithDurationAndCallback(cameraUpdate, 250L, aMap$CancelableCallback);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void animateCameraWithDurationAndCallback(CameraUpdate cameraUpdate, long j, AMap$CancelableCallback aMap$CancelableCallback) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        MapCameraMessage cameraUpdateFactoryDelegate = cameraUpdate.getCameraUpdateFactoryDelegate();
        MapCameraMessage$Type mapCameraMessage$Type = cameraUpdateFactoryDelegate.nowType;
        MapCameraMessage$Type mapCameraMessage$Type2 = MapCameraMessage$Type.newLatLngBounds;
        if (mapCameraMessage$Type == mapCameraMessage$Type2 && !cm.a(getWidth(), getHeight())) {
            this.v = cameraUpdate;
            this.w = j;
            this.x = aMap$CancelableCallback;
            return;
        }
        aq aqVar = this.b;
        if (aqVar == null) {
            return;
        }
        if (aMap$CancelableCallback != null) {
            try {
                this.N = aMap$CancelableCallback;
            } catch (Throwable th) {
                cm.a(th, "AMapDelegateImpGLSurfaceView", "animateCameraWithDurationAndCallback");
                return;
            }
        }
        if (aqVar.f()) {
            this.b.g();
        }
        if (aMap$CancelableCallback != null) {
            this.N = aMap$CancelableCallback;
        }
        if (this.J) {
            this.K = true;
        }
        MapCameraMessage$Type mapCameraMessage$Type3 = cameraUpdateFactoryDelegate.nowType;
        if (mapCameraMessage$Type3 == MapCameraMessage$Type.scrollBy) {
            r();
            if (this.a != null && this.o) {
                this.b.a((int) cameraUpdateFactoryDelegate.xPixel, (int) cameraUpdateFactoryDelegate.yPixel, (int) j);
                postInvalidate();
                return;
            }
            return;
        }
        if (mapCameraMessage$Type3 == MapCameraMessage$Type.zoomIn) {
            this.b.a((int) j);
            return;
        }
        if (mapCameraMessage$Type3 == MapCameraMessage$Type.zoomOut) {
            this.b.b((int) j);
            return;
        }
        if (mapCameraMessage$Type3 == MapCameraMessage$Type.zoomTo) {
            this.b.a(cameraUpdateFactoryDelegate.zoom, (int) j);
            return;
        }
        if (mapCameraMessage$Type3 == MapCameraMessage$Type.zoomBy) {
            float f = cameraUpdateFactoryDelegate.amount;
            Point point = cameraUpdateFactoryDelegate.focus;
            if (point == null) {
                point = new Point(this.a.c.c() / 2, this.a.c.d() / 2);
            }
            a(f, point, true, j);
            return;
        }
        if (mapCameraMessage$Type3 == MapCameraMessage$Type.newCameraPosition) {
            CameraPosition cameraPosition = cameraUpdateFactoryDelegate.cameraPosition;
            this.b.c(cameraPosition.zoom);
            LatLng latLng = cameraPosition.target;
            this.b.a(new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d)), (int) j);
            return;
        }
        if (mapCameraMessage$Type3 == MapCameraMessage$Type.changeCenter) {
            LatLng latLng2 = cameraUpdateFactoryDelegate.cameraPosition.target;
            this.b.a(new w((int) (latLng2.latitude * 1000000.0d), (int) (latLng2.longitude * 1000000.0d)), (int) j);
            return;
        }
        if (mapCameraMessage$Type3 != mapCameraMessage$Type2 && mapCameraMessage$Type3 != MapCameraMessage$Type.newLatLngBoundsWithSize) {
            cameraUpdateFactoryDelegate.isChangeFinished = true;
            this.e.a((m) cameraUpdateFactoryDelegate);
            return;
        }
        r();
        a(cameraUpdateFactoryDelegate, true, j);
    }

    public void b(boolean z) {
        if (z == k() || this.a == null) {
            return;
        }
        String str = a().e.i;
        if (!z) {
            a().e.a(str, false);
            a().c.a(false, false);
            return;
        }
        if (a().e.b(str) != null) {
            a().e.a(str, true);
            a().c.a(false, false);
            return;
        }
        an anVar = new an(this.O);
        anVar.q = new bv(this.a, anVar);
        anVar.g = true;
        anVar.i = 120000L;
        anVar.j = new b$5(this);
        anVar.b = str;
        anVar.e = false;
        anVar.a(true);
        anVar.f = false;
        anVar.c = 18;
        anVar.d = 9;
        a().e.a(anVar, getContext());
        a().e.a(str, true);
        a().c.a(false, false);
    }

    public PointF c(PointF pointF) {
        PointF pointF2 = new PointF();
        int width = getWidth();
        int height = getHeight();
        int i = width >> 1;
        float f = pointF.x - i;
        int i2 = height >> 1;
        double d = pointF.y - i2;
        double d2 = f;
        double dAtan2 = Math.atan2(d, d2);
        double dSqrt = Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d));
        double dQ = dAtan2 + ((((double) q()) * 3.141592653589793d) / 180.0d);
        pointF2.x = (float) ((Math.cos(dQ) * dSqrt) + ((double) i));
        pointF2.y = (float) ((dSqrt * Math.sin(dQ)) + ((double) i2));
        return pointF2;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void clear() throws RemoteException {
        try {
            e();
            az azVar = this.a;
            if (azVar == null) {
                return;
            }
            azVar.f.a();
            this.j.c();
            this.i.b();
            bc bcVar = this.D;
            if (bcVar != null) {
                bcVar.a();
            }
            postInvalidate();
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "clear");
            e.getMessage();
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "clear");
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.au.computeScrollOffset() || !this.au.isFinished()) {
            super.computeScroll();
            return;
        }
        int currX = this.au.getCurrX() - this.av;
        int currY = this.au.getCurrY() - this.aw;
        this.av = this.au.getCurrX();
        this.aw = this.au.getCurrY();
        az azVar = this.a;
        az$d az_d = azVar.b;
        Point point = azVar.h.n;
        w wVarA = az_d.a(point.x + currX, point.y + currY);
        if (!this.au.isFinished()) {
            this.a.c.b(wVarA);
            return;
        }
        l.a().b();
        if (this.L != null) {
            a(true, C());
        }
        this.a.c.a(false, false);
    }

    @Override // com.amap.api.mapcore2d.y
    public bh d() {
        az azVar = this.a;
        if (azVar == null) {
            return null;
        }
        return azVar.b;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void destroy() {
        try {
            Timer timer = this.ak;
            if (timer != null) {
                timer.cancel();
                this.ak = null;
            }
            TimerTask timerTask = this.am;
            if (timerTask != null) {
                timerTask.cancel();
                this.am = null;
            }
            Handler handler = this.ao;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            Handler handler2 = this.k;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages(null);
            }
            Thread thread = this.al;
            if (thread != null) {
                thread.interrupt();
                this.al = null;
            }
            LocationSource locationSource = this.G;
            if (locationSource != null) {
                locationSource.deactivate();
                this.G = null;
            }
            n.a().b(this);
            bm.a().a(this);
            l.a().b(this);
            this.f.a();
            this.F.a();
            this.E.b();
            this.y.a();
            this.H.a();
            this.a.f.b();
            this.j.f();
            Drawable drawable = this.W;
            if (drawable != null) {
                drawable.setCallback(null);
            }
            this.g.removeAllViews();
            e();
            bu buVar = this.i;
            if (buVar != null) {
                buVar.f();
            }
            az azVar = this.a;
            if (azVar != null) {
                azVar.d.b();
                z();
            }
            this.G = null;
            this.ah = null;
            q.h = null;
            q.g = null;
            Cdo.b();
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "destroy");
        }
    }

    public void e() {
        View view = this.R;
        if (view != null) {
            view.clearFocus();
            this.R.destroyDrawingCache();
            au auVar = this.g;
            if (auVar != null) {
                auVar.removeView(this.R);
            }
            Drawable background = this.R.getBackground();
            if (background != null) {
                background.setCallback(null);
            }
            this.R = null;
        }
        this.U = null;
    }

    public Point f() {
        return this.E.d();
    }

    @Override // com.amap.api.interfaces.IAMap
    public Projection getAMapProjection() throws RemoteException {
        return new Projection(this.Z);
    }

    @Override // com.amap.api.interfaces.IAMap
    public UiSettings getAMapUiSettings() throws RemoteException {
        return new UiSettings(this.h);
    }

    @Override // com.amap.api.interfaces.IAMap
    public CameraPosition getCameraPosition() throws RemoteException {
        LatLng latLngE = E();
        if (latLngE == null) {
            return null;
        }
        return CameraPosition.builder().target(latLngE).zoom(getZoomLevel()).build();
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getLogoPosition() {
        return this.E.a();
    }

    @Override // com.amap.api.interfaces.IAMap
    public Handler getMainHandler() {
        return this.k;
    }

    @Override // com.amap.api.interfaces.IAMap
    public LatLngBounds getMapBounds() {
        return null;
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getMapHeight() {
        az$c az_c;
        az azVar = this.a;
        if (azVar == null || (az_c = azVar.c) == null) {
            return 0;
        }
        return az_c.d();
    }

    @Override // com.amap.api.interfaces.IAMap
    public List<Marker> getMapScreenMarkers() {
        return !cm.a(getWidth(), getHeight()) ? new ArrayList() : this.j.g();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void getMapScreenShot(AMap$OnMapScreenShotListener aMap$OnMapScreenShotListener) {
        this.aj = aMap$OnMapScreenShotListener;
        this.aa = true;
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getMapType() throws RemoteException {
        return this.u;
    }

    @Override // com.amap.api.interfaces.IAMap
    public int getMapWidth() {
        az$c az_c;
        az azVar = this.a;
        if (azVar == null || (az_c = azVar.c) == null) {
            return 0;
        }
        return az_c.c();
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getMaxZoomLevel() {
        az$c az_c;
        az azVar = this.a;
        return (azVar == null || (az_c = azVar.c) == null) ? q.c : az_c.a();
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getMinZoomLevel() {
        az$c az_c;
        az azVar = this.a;
        return (azVar == null || (az_c = azVar.c) == null) ? q.d : az_c.b();
    }

    @Override // com.amap.api.interfaces.IAMap
    public Location getMyLocation() throws RemoteException {
        d dVar;
        if (this.G == null || (dVar = this.A) == null) {
            return null;
        }
        return dVar.a;
    }

    @Override // com.amap.api.interfaces.IAMap
    public AMap$OnCameraChangeListener getOnCameraChangeListener() throws RemoteException {
        return this.L;
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getScalePerPixel() {
        int width = getWidth();
        s sVar = new s();
        s sVar2 = new s();
        a(0, 0, sVar);
        a(width, 0, sVar2);
        return (float) (cm.a(new LatLng(sVar.b, sVar.a), new LatLng(sVar2.b, sVar2.a)) / ((double) width));
    }

    @Override // com.amap.api.interfaces.IAMap
    public View getView() throws RemoteException {
        return this.g;
    }

    @Override // com.amap.api.interfaces.IAMap
    public float getZoomLevel() {
        az$c az_c;
        az azVar = this.a;
        if (azVar != null && (az_c = azVar.c) != null) {
            try {
                return az_c.e();
            } catch (Exception e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "getZoomLevel");
            }
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    public w h() {
        az$c az_c;
        az azVar = this.a;
        if (azVar == null || (az_c = azVar.c) == null) {
            return null;
        }
        return az_c.f();
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean isMyLocationEnabled() throws RemoteException {
        return this.C;
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean isTrafficEnabled() throws RemoteException {
        return k();
    }

    public boolean j() {
        an anVarB;
        az azVar = this.a;
        if (azVar == null || azVar.e == null || (anVarB = a().e.b(a().e.h)) == null) {
            return false;
        }
        return anVarB.a();
    }

    public boolean k() {
        if (a() == null) {
            return false;
        }
        an anVarB = a().e.b(a().e.i);
        if (anVarB != null) {
            return anVarB.a();
        }
        return false;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void moveCamera(CameraUpdate cameraUpdate) throws RemoteException {
        if (cameraUpdate == null) {
            return;
        }
        this.I.a(cameraUpdate.getCameraUpdateFactoryDelegate());
    }

    public float o() {
        return this.ay;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.GestureDetector$OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        az$c az_c;
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return true;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onDoubleTap");
        }
        if (this.t) {
            boolean zIsZoomInByScreenCenter = this.h.isZoomInByScreenCenter();
            aq aqVar = this.b;
            if (zIsZoomInByScreenCenter) {
                aqVar.c();
            } else {
                aqVar.c((int) motionEvent.getX(), (int) motionEvent.getY());
            }
        }
        if (this.aK > 1) {
            return true;
        }
        this.aL = true;
        az azVar = this.a;
        if (azVar != null && (az_c = azVar.c) != null) {
            this.f.a(az_c.e() + 1.0f);
        }
        return true;
    }

    @Override // android.view.GestureDetector$OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector$OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        this.ac = false;
        if (!this.aL && !this.M.a()) {
            this.M.a(true);
            AMap$CancelableCallback aMap$CancelableCallback = this.N;
            if (aMap$CancelableCallback != null) {
                aMap$CancelableCallback.onCancel();
            }
            this.N = null;
        }
        this.aL = false;
        this.aK = 0;
        Point point = this.ap;
        if (point == null) {
            this.ap = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
        } else {
            point.set((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        az$a az_a;
        az$c az_c;
        try {
            Paint paintN = n();
            canvas.drawColor(m());
            int width = getWidth();
            int height = getHeight();
            int i = width > height ? width : height;
            float left = getLeft();
            float top = getTop();
            int i2 = 0;
            while (i2 < i) {
                float f = i2;
                Canvas canvas2 = canvas;
                canvas2.drawLine(left, f, left + getWidth(), f, paintN);
                float f2 = top;
                canvas2.drawLine(f, f2, f, top + getHeight(), paintN);
                i2 += 256;
                left = left;
                canvas = canvas2;
                top = f2;
            }
            Canvas canvas3 = canvas;
            if (this.aa) {
                setDrawingCacheEnabled(true);
                buildDrawingCache();
                Bitmap drawingCache = getDrawingCache();
                Message messageObtainMessage = this.k.obtainMessage();
                messageObtainMessage.what = 16;
                messageObtainMessage.obj = drawingCache;
                this.k.sendMessage(messageObtainMessage);
                this.aa = false;
            }
            az azVar = this.a;
            if (azVar != null && (az_c = azVar.c) != null) {
                az_c.a(getWidth(), getHeight());
            }
            az azVar2 = this.a;
            if (azVar2 != null && (az_a = azVar2.e) != null) {
                az_a.a(canvas3, this.ax, this.aA, this.aB);
            }
            if (!this.M.a()) {
                this.k.sendEmptyMessage(13);
            }
            if (this.ai) {
                return;
            }
            this.k.sendEmptyMessage(11);
            this.ai = true;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "onDraw");
        }
    }

    @Override // android.view.GestureDetector$OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.ar.k && motionEvent.getEventTime() - this.ar.o >= 30) {
            postInvalidate();
            this.ac = false;
            try {
                if (!this.h.isScrollGesturesEnabled()) {
                    return true;
                }
            } catch (RemoteException e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "onFling");
            }
            this.N = null;
            int i = this.aC;
            int i2 = this.aD;
            this.au.fling(this.av, this.aw, (((int) (-f)) * 3) / 5, (((int) (-f2)) * 3) / 5, -i, i, -i2, i2);
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent$Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        az azVar = this.a;
        if (azVar == null) {
            return true;
        }
        if (this.o) {
            return azVar.e.a(i, keyEvent) || this.b.onKey(this, i, keyEvent);
        }
        return false;
    }

    @Override // android.view.View, android.view.KeyEvent$Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        az azVar = this.a;
        if (azVar == null) {
            return true;
        }
        if (this.o) {
            return azVar.e.b(i, keyEvent) || this.b.onKey(this, i, keyEvent);
        }
        return false;
    }

    @Override // android.view.GestureDetector$OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        try {
            this.ac = false;
            if (this.af != null) {
                s sVar = new s();
                a((int) motionEvent.getX(), (int) motionEvent.getY(), sVar);
                this.af.onMapLongClick(new LatLng(sVar.b, sVar.a));
                this.P = true;
            }
            ab abVarA = this.j.a(motionEvent);
            this.r = abVarA;
            if (abVarA == null) {
                return;
            }
            this.q = new Marker(abVarA);
            ab abVar = this.r;
            if (abVar == null || !abVar.isDraggable()) {
                return;
            }
            this.r.a(a(this.r.getRealPosition()));
            this.j.c(this.r);
            AMap$OnMarkerDragListener aMap$OnMarkerDragListener = this.ad;
            if (aMap$OnMarkerDragListener != null) {
                aMap$OnMarkerDragListener.onMarkerDragStart(this.q);
            }
            this.ab = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void onPause() {
        az$b az_b;
        az azVar = this.a;
        if (azVar != null && (az_b = azVar.d) != null) {
            az_b.d();
        }
        bu buVar = this.i;
        if (buVar != null) {
            buVar.d();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void onResume() {
        az$b az_b;
        az azVar = this.a;
        if (azVar != null && (az_b = azVar.d) != null) {
            az_b.c();
        }
        bu buVar = this.i;
        if (buVar != null) {
            buVar.e();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return super.onSaveInstanceState();
    }

    @Override // android.view.GestureDetector$OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (!this.ar.k && motionEvent2.getEventTime() - this.ar.o >= 30) {
            try {
                if (!this.h.isScrollGesturesEnabled()) {
                    this.ac = false;
                    return true;
                }
            } catch (RemoteException e) {
                cm.a(e, "AMapDelegateImpGLSurfaceView", "onScroll");
            }
            if (this.aK > 1) {
                this.ac = false;
                return true;
            }
            this.ac = true;
            b((int) motionEvent2.getX(), (int) motionEvent2.getY());
            postInvalidate();
            r();
        }
        return true;
    }

    @Override // android.view.GestureDetector$OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        az azVar;
        LatLng realPosition;
        if (this.b == null || (azVar = this.a) == null) {
            return false;
        }
        azVar.e.b(motionEvent);
        ArrayList<GestureDetector$OnGestureListener> arrayList = this.as;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            GestureDetector$OnGestureListener gestureDetector$OnGestureListener = arrayList.get(i);
            i++;
            gestureDetector$OnGestureListener.onSingleTapUp(motionEvent);
        }
        this.ac = false;
        if (this.P) {
            this.P = false;
            return true;
        }
        try {
            if (this.R != null) {
                if (this.j.a(new Rect(this.R.getLeft(), this.R.getTop(), this.R.getRight(), this.R.getBottom()), (int) motionEvent.getX(), (int) motionEvent.getY()) && this.S != null) {
                    ab abVarE = this.j.e();
                    if (!abVarE.isVisible()) {
                        return true;
                    }
                    this.S.onInfoWindowClick(new Marker(abVarE));
                    return true;
                }
            }
            if (!this.j.b(motionEvent)) {
                if (this.ah != null) {
                    s sVar = new s();
                    a((int) motionEvent.getX(), (int) motionEvent.getY(), sVar);
                    this.ah.onMapClick(new LatLng(sVar.b, sVar.a));
                }
                return true;
            }
            ab abVarE2 = this.j.e();
            if (abVarE2 != null && abVarE2.isVisible()) {
                Marker marker = new Marker(abVarE2);
                AMap$OnMarkerClickListener aMap$OnMarkerClickListener = this.V;
                if (aMap$OnMarkerClickListener != null) {
                    if (aMap$OnMarkerClickListener.onMarkerClick(marker) || this.j.b() <= 0) {
                        this.j.c(abVarE2);
                        return true;
                    }
                    try {
                        if (this.j.e() != null && !abVarE2.isViewMode() && (realPosition = abVarE2.getRealPosition()) != null) {
                            this.b.a(cm.a(realPosition));
                            l.a().b();
                        }
                    } catch (Throwable th) {
                        cm.a(th, "AMapDelegateImpGLSurfaceView", "onSingleTapConfirmed");
                    }
                }
                a(abVarE2);
                this.j.c(abVarE2);
            }
            return true;
        } catch (Throwable th2) {
            cm.a(th2, "AMapDelegateImpGLSurfaceView", "onSingleTapConfirmed");
            return true;
        }
    }

    @Override // android.view.GestureDetector$OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.h.a(new Point(i / 2, i2 / 2));
        this.a.c.a(i, i2);
        if (this.b.a() != BitmapDescriptorFactory.HUE_RED && this.b.b() != BitmapDescriptorFactory.HUE_RED) {
            aq aqVar = this.b;
            aqVar.a(aqVar.a(), this.b.b());
            this.b.a(BitmapDescriptorFactory.HUE_RED);
            this.b.b(BitmapDescriptorFactory.HUE_RED);
        }
        redrawInfoWindow();
        b$a b_a = this.aM;
        if (b_a != null) {
            b_a.a(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!q.r || this.a == null) {
            return true;
        }
        if (!this.o) {
            return false;
        }
        if (this.ae != null) {
            this.ao.removeMessages(1);
            Message messageObtainMessage = this.ao.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = MotionEvent.obtain(motionEvent);
            messageObtainMessage.sendToTarget();
        }
        if (this.a.e.a(motionEvent)) {
            return true;
        }
        b(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void p() {
        this.aA = BitmapDescriptorFactory.HUE_RED;
        this.aB = BitmapDescriptorFactory.HUE_RED;
    }

    public int q() {
        return 0;
    }

    public void r() {
        this.k.sendEmptyMessage(10);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void redrawInfoWindow() {
        View view = this.R;
        if (view == null || this.U == null) {
            return;
        }
        au$a au_a = (au$a) view.getLayoutParams();
        if (au_a != null) {
            au_a.b = this.U.getRealPosition();
        }
        this.g.a();
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean removeGLOverlay(String str) throws RemoteException {
        az azVar = this.a;
        if (azVar == null) {
            return false;
        }
        try {
            return azVar.f.b(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public boolean removeMarker(String str) {
        ab abVarA;
        try {
            abVarA = this.j.a(str);
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "removeMarker");
            abVarA = null;
        }
        if (abVarA != null) {
            return this.j.b(abVarA);
        }
        return false;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void removecache(AMap$OnCacheRemoveListener aMap$OnCacheRemoveListener) {
        if (this.an != null) {
            try {
                b$b b_b = new b$b(this, this.n, aMap$OnCacheRemoveListener);
                this.an.removeCallbacks(b_b);
                this.an.post(b_b);
            } catch (Throwable th) {
                Cdo.c(th, "AMapDelegateImpGLSurfaceView", "removecache");
                th.printStackTrace();
            }
        }
    }

    public void s() {
        this.k.sendEmptyMessage(15);
    }

    @Override // android.view.View
    public void setClickable(boolean z) {
        this.o = z;
        super.setClickable(z);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setInfoWindowAdapter(AMap$InfoWindowAdapter aMap$InfoWindowAdapter) throws RemoteException {
        this.T = aMap$InfoWindowAdapter;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setLocationSource(LocationSource locationSource) throws RemoteException {
        if (this.y == null) {
            return;
        }
        LocationSource locationSource2 = this.G;
        if (locationSource2 != null && (locationSource2 instanceof c)) {
            locationSource2.deactivate();
        }
        this.G = locationSource;
        ap apVar = this.y;
        if (locationSource != null) {
            apVar.a(true);
        } else {
            apVar.a(false);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setLogoPosition(int i) {
        cd cdVar = this.E;
        if (cdVar != null) {
            cdVar.a(i);
            this.E.postInvalidate();
            if (this.F.getVisibility() == 0) {
                this.F.postInvalidate();
            }
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMapLanguage(String str) throws RemoteException {
        az azVar = this.a;
        if (azVar == null || azVar.e == null || j()) {
            return;
        }
        this.a.e.a(str);
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMapType(int i) throws RemoteException {
        if (i == 2) {
            this.u = 2;
            a(true);
            this.E.a(true);
        } else {
            this.u = 1;
            a(false);
            this.E.a(false);
        }
        postInvalidate();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationEnabled(boolean z) throws RemoteException {
        try {
            LocationSource locationSource = this.G;
            if (locationSource == null) {
                this.y.a(false);
            } else if (z) {
                locationSource.activate(this.A);
                this.y.a(true);
                if (this.D == null) {
                    this.D = new bc(this, this.n);
                }
            } else {
                bc bcVar = this.D;
                if (bcVar != null) {
                    bcVar.a();
                    this.D = null;
                }
                this.G.deactivate();
                this.y.a(false);
            }
            if (!z) {
                this.h.setMyLocationButtonEnabled(z);
            }
            this.C = z;
        } catch (Throwable th) {
            Cdo.c(th, "AMapDelegateImpGLSurfaceView", "setMyLocationEnabled");
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationRotateAngle(float f) throws RemoteException {
        bc bcVar = this.D;
        if (bcVar != null) {
            bcVar.a(f);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationStyle(MyLocationStyle myLocationStyle) throws RemoteException {
        if (b() == null) {
            this.D = new bc(this, this.n);
        }
        if (this.D != null) {
            if (myLocationStyle.getInterval() < 1000) {
                myLocationStyle.interval(1000L);
            }
            LocationSource locationSource = this.G;
            if (locationSource != null && (locationSource instanceof c)) {
                ((c) locationSource).a(myLocationStyle.getInterval());
                ((c) this.G).a(myLocationStyle.getMyLocationType());
            }
            this.D.a(myLocationStyle);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setMyLocationType(int i) {
        bc bcVar = this.D;
        if (bcVar != null) {
            bcVar.a(i);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnCameraChangeListener(AMap$OnCameraChangeListener aMap$OnCameraChangeListener) throws RemoteException {
        this.L = aMap$OnCameraChangeListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnInfoWindowClickListener(AMap$OnInfoWindowClickListener aMap$OnInfoWindowClickListener) throws RemoteException {
        this.S = aMap$OnInfoWindowClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMapClickListener(AMap$OnMapClickListener aMap$OnMapClickListener) throws RemoteException {
        this.ah = aMap$OnMapClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMapLongClickListener(AMap$OnMapLongClickListener aMap$OnMapLongClickListener) throws RemoteException {
        this.af = aMap$OnMapLongClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMapTouchListener(AMap$OnMapTouchListener aMap$OnMapTouchListener) throws RemoteException {
        this.ae = aMap$OnMapTouchListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMaploadedListener(AMap$OnMapLoadedListener aMap$OnMapLoadedListener) throws RemoteException {
        this.ag = aMap$OnMapLoadedListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMarkerClickListener(AMap$OnMarkerClickListener aMap$OnMarkerClickListener) throws RemoteException {
        this.V = aMap$OnMarkerClickListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMarkerDragListener(AMap$OnMarkerDragListener aMap$OnMarkerDragListener) throws RemoteException {
        this.ad = aMap$OnMarkerDragListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setOnMyLocationChangeListener(AMap$OnMyLocationChangeListener aMap$OnMyLocationChangeListener) throws RemoteException {
        this.B = aMap$OnMyLocationChangeListener;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setTrafficEnabled(boolean z) throws RemoteException {
        b(z);
        postInvalidate();
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setZoomPosition(int i) {
        ce ceVar = this.f;
        if (ceVar != null) {
            ceVar.a(i);
            this.f.postInvalidate();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showCompassEnabled(boolean z) {
        p pVar = this.H;
        if (z) {
            pVar.setVisibility(0);
        } else {
            pVar.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showMyLocationButtonEnabled(boolean z) {
        ap apVar = this.y;
        if (z) {
            apVar.setVisibility(0);
        } else {
            apVar.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showMyLocationOverlay(Location location) {
        if (location == null) {
            return;
        }
        try {
            if (isMyLocationEnabled() && this.G != null) {
                bc bcVar = this.D;
                if (bcVar == null) {
                    bcVar = new bc(this, this.n);
                    this.D = bcVar;
                }
                if (bcVar != null && location.getLongitude() != 0.0d && location.getLatitude() != 0.0d) {
                    this.D.a(location);
                }
                AMap$OnMyLocationChangeListener aMap$OnMyLocationChangeListener = this.B;
                if (aMap$OnMyLocationChangeListener != null) {
                    aMap$OnMyLocationChangeListener.onMyLocationChange(location);
                }
                this.z = new Location(location);
                return;
            }
            bc bcVar2 = this.D;
            if (bcVar2 != null) {
                bcVar2.a();
            }
            this.D = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showScaleEnabled(boolean z) {
        bk bkVar = this.F;
        if (z) {
            bkVar.setVisibility(0);
            s();
        } else {
            bkVar.a("");
            this.F.a(0);
            this.F.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void showZoomControlsEnabled(boolean z) {
        ce ceVar = this.f;
        if (z) {
            ceVar.setVisibility(0);
        } else {
            ceVar.setVisibility(8);
        }
    }

    @Override // com.amap.api.interfaces.IAMap
    public void stopAnimation() throws RemoteException {
        if (this.b == null) {
            return;
        }
        if (!this.M.a()) {
            this.M.a(true);
            l.a().b();
            AMap$CancelableCallback aMap$CancelableCallback = this.N;
            if (aMap$CancelableCallback != null) {
                aMap$CancelableCallback.onCancel();
            }
            this.N = null;
        }
        this.b.b(true);
    }

    @Override // com.amap.api.mapcore2d.n$a
    public void t() {
        AMap$CancelableCallback aMap$CancelableCallback = this.N;
        if (aMap$CancelableCallback != null) {
            aMap$CancelableCallback.onCancel();
            this.N = null;
        }
    }

    @Override // com.amap.api.mapcore2d.l$a
    public void v() {
        this.k.sendEmptyMessage(17);
    }

    public boolean g() {
        return this.p;
    }

    public bb l() {
        return this.ar;
    }

    public static int m() {
        return aH;
    }

    public aq i() {
        return this.b;
    }

    public static /* synthetic */ View f(b bVar) {
        return bVar.R;
    }

    public static /* synthetic */ void d(b bVar) {
        bVar.w();
    }

    public static /* synthetic */ AMap$OnMapScreenShotListener h(b bVar) {
        return bVar.aj;
    }

    @Override // com.amap.api.mapcore2d.bm$a
    public void u() {
    }

    @Override // android.view.GestureDetector$OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // com.amap.api.interfaces.IAMap
    public void setZOrderOnTop(boolean z) throws RemoteException {
    }

    public static /* synthetic */ AMap$CancelableCallback k(b bVar) {
        return bVar.N;
    }

    @Override // com.amap.api.interfaces.IAMap
    public void removecache() {
        removecache(null);
    }

    public static /* synthetic */ AMap$OnCameraChangeListener j(b bVar) {
        return bVar.L;
    }

    public static /* synthetic */ cd e(b bVar) {
        return bVar.E;
    }

    public static /* synthetic */ k n(b bVar) {
        return bVar.M;
    }

    public al c() throws RemoteException {
        return this.h;
    }

    public boolean c(float f) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        b(f);
        return false;
    }

    public static /* synthetic */ AMap$OnMapLoadedListener c(b bVar) {
        return bVar.ag;
    }

    public static /* synthetic */ boolean b(b bVar, boolean z) {
        bVar.K = z;
        return z;
    }

    public bc b() {
        return this.D;
    }

    public boolean b(ab abVar) {
        ay ayVar = this.U;
        if (ayVar == null || this.R == null || abVar == null) {
            return false;
        }
        return ayVar.getId().equals(abVar.getId());
    }

    public static /* synthetic */ void b(b bVar) {
        bVar.D();
    }

    public void b(float f) {
        this.ay = f;
    }

    private void b(int i, int i2) {
        if (this.ap == null) {
            return;
        }
        this.aF = i;
        this.aG = i2;
        B();
    }

    private boolean b(MotionEvent motionEvent) {
        boolean zA = false;
        try {
            zA = this.ar.a(motionEvent, getWidth(), getHeight());
            if (!zA) {
                zA = this.aq.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 1 && this.ac) {
                l.a().b();
            }
            if (motionEvent.getAction() == 2) {
                a(motionEvent);
            }
            if (motionEvent.getAction() == 1) {
                A();
            }
            return zA;
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "handleTouch");
            return zA;
        }
    }

    public boolean b(Matrix matrix) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        this.ax.set(matrix);
        postInvalidate();
        return true;
    }

    @Override // com.amap.api.mapcore2d.bb$b
    public boolean b(float f, PointF pointF) {
        this.az = false;
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "endScale");
        }
        l.a().b();
        return true;
    }

    public PointF b(PointF pointF) {
        PointF pointF2 = new PointF();
        int width = getWidth();
        int height = getHeight();
        int i = width >> 1;
        float f = pointF.x - i;
        int i2 = height >> 1;
        double d = pointF.y - i2;
        double d2 = f;
        double dAtan2 = Math.atan2(d, d2);
        double dSqrt = Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d, 2.0d));
        double dQ = dAtan2 - ((((double) q()) * 3.141592653589793d) / 180.0d);
        pointF2.x = (float) ((Math.cos(dQ) * dSqrt) + ((double) i));
        pointF2.y = (float) ((dSqrt * Math.sin(dQ)) + ((double) i2));
        return pointF2;
    }

    @Override // com.amap.api.mapcore2d.y
    public void b(int i, int i2, s sVar) {
        if (sVar != null) {
            sVar.a = r.a(i);
            sVar.b = r.a(i2);
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void b(double d, double d2, ae aeVar) {
        if (this.O == null) {
            return;
        }
        getZoomLevel();
        w wVar = new w((int) r.a(d), (int) r.a(d2));
        av avVar = this.O;
        PointF pointFB = avVar.b(wVar, avVar.l, avVar.n, avVar.k);
        if (aeVar != null) {
            aeVar.a = (int) pointFB.x;
            aeVar.b = (int) pointFB.y;
        }
    }

    public static /* synthetic */ AMap$CancelableCallback a(b bVar, AMap$CancelableCallback aMap$CancelableCallback) {
        bVar.N = aMap$CancelableCallback;
        return aMap$CancelableCallback;
    }

    public static /* synthetic */ AMap$OnMapScreenShotListener a(b bVar, AMap$OnMapScreenShotListener aMap$OnMapScreenShotListener) {
        bVar.aj = aMap$OnMapScreenShotListener;
        return aMap$OnMapScreenShotListener;
    }

    public static /* synthetic */ AMap$OnMapTouchListener a(b bVar) {
        return bVar.ae;
    }

    public static /* synthetic */ void a(b bVar, boolean z, CameraPosition cameraPosition) {
        bVar.a(z, cameraPosition);
    }

    public static /* synthetic */ boolean a(b bVar, boolean z) {
        bVar.J = z;
        return z;
    }

    @Override // com.amap.api.mapcore2d.y
    public az a() {
        return this.a;
    }

    public float a(float f) {
        az$c az_c;
        az azVar = this.a;
        if (azVar != null && (az_c = azVar.c) != null) {
            if (f < az_c.b()) {
                f = this.a.c.b();
            }
            if (f > this.a.c.a()) {
                return this.a.c.a();
            }
        }
        return f;
    }

    public void a(float f, Point point, boolean z, long j) {
        if (this.b == null || this.a == null) {
            return;
        }
        float zoomLevel = getZoomLevel();
        float fB = cm.b(zoomLevel + f);
        if (fB - zoomLevel <= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        new ae();
        ae aeVarF = F();
        if (point == null || aeVarF == null) {
            return;
        }
        ae aeVar = new ae();
        a(point.x, point.y, aeVar);
        int i = aeVarF.a - aeVar.a;
        int i2 = aeVarF.b - aeVar.b;
        double d = i;
        double d2 = f;
        int iPow = (int) ((d / Math.pow(2.0d, d2)) - d);
        double d3 = i2;
        int iPow2 = (int) ((d3 / Math.pow(2.0d, d2)) - d3);
        int i3 = aeVar.a + iPow;
        aeVarF.a = i3;
        int i4 = aeVar.b + iPow2;
        aeVarF.b = i4;
        w wVarB = this.a.h.b(new w(i4, i3, false));
        aq aqVar = this.b;
        if (z) {
            aqVar.a(fB, point.x, point.y, (int) j);
        } else {
            aqVar.a(wVarB);
            l.a().b();
        }
    }

    public void a(ab abVar) throws RemoteException {
        int i;
        int i2;
        AMap$InfoWindowAdapter aMap$InfoWindowAdapter;
        if (abVar == null) {
            return;
        }
        if (abVar.getTitle() == null && abVar.getSnippet() == null) {
            return;
        }
        e();
        Marker marker = new Marker(abVar);
        AMap$InfoWindowAdapter aMap$InfoWindowAdapter2 = this.T;
        if (aMap$InfoWindowAdapter2 != null) {
            this.R = aMap$InfoWindowAdapter2.getInfoWindow(marker);
        }
        try {
            if (this.W == null) {
                this.W = bd.a(this.n, "infowindow_bg2d.9.png");
            }
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "showInfoWindow");
        }
        View infoContents = this.R;
        if (infoContents == null && (aMap$InfoWindowAdapter = this.T) != null) {
            infoContents = aMap$InfoWindowAdapter.getInfoContents(marker);
            this.R = infoContents;
        }
        if (infoContents != null) {
            if (infoContents.getBackground() == null) {
                this.R.setBackgroundDrawable(this.W);
            }
        } else {
            LinearLayout linearLayout = new LinearLayout(this.n);
            linearLayout.setBackgroundDrawable(this.W);
            TextView textView = new TextView(this.n);
            textView.setText(abVar.getTitle());
            textView.setTextColor(-16777216);
            TextView textView2 = new TextView(this.n);
            textView2.setTextColor(-16777216);
            textView2.setText(abVar.getSnippet());
            linearLayout.setOrientation(1);
            linearLayout.addView(textView);
            linearLayout.addView(textView2);
            this.R = linearLayout;
        }
        ViewGroup$LayoutParams layoutParams = this.R.getLayoutParams();
        this.R.setDrawingCacheEnabled(true);
        this.R.setDrawingCacheQuality(0);
        s sVarB = abVar.b();
        if (layoutParams != null) {
            int i3 = layoutParams.width;
            i2 = layoutParams.height;
            i = i3;
        } else {
            i = -2;
            i2 = -2;
        }
        au$a au_a = new au$a(i, i2, abVar.getRealPosition(), (-((int) sVarB.a)) + (abVar.getWidth() / 2), (-((int) sVarB.b)) + 2, 81);
        this.U = (ay) abVar;
        au auVar = this.g;
        if (auVar != null) {
            auVar.addView(this.R, au_a);
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(int i, int i2) {
        cd cdVar = this.E;
        if (cdVar != null) {
            cdVar.a(i, i2, getMapWidth(), getMapHeight());
            this.E.postInvalidate();
            if (this.F.getVisibility() == 0) {
                this.F.postInvalidate();
            }
        }
    }

    @Override // com.amap.api.mapcore2d.bb$b
    public boolean a(Matrix matrix) {
        return false;
    }

    public void a(boolean z) {
        if (j() == z || this.a == null) {
            return;
        }
        if (!z) {
            a().e.a(a().e.h, false);
            a().e.a(a().e.g, true);
            a().c.a(false, false);
            return;
        }
        if (a().e.b(a().e.h) != null) {
            a().e.a(a().e.h, true);
            a().c.a(false, false);
            return;
        }
        an anVar = new an(this.O);
        anVar.q = new bv(this.a, anVar);
        anVar.j = new b$4(this);
        anVar.b = a().e.h;
        anVar.e = true;
        anVar.a(true);
        anVar.f = true;
        anVar.c = q.c;
        anVar.d = q.d;
        a().e.a(anVar, this.n);
        a().e.a(a().e.h, true);
        a().c.a(false, false);
    }

    private void a(MotionEvent motionEvent) {
        if (!this.ab || this.r == null || this.q == null) {
            return;
        }
        int x = (int) motionEvent.getX();
        int y = (int) (motionEvent.getY() - 60.0f);
        s sVar = new s();
        a(x, y, sVar);
        LatLng latLng = new LatLng(sVar.b, sVar.a);
        ab abVar = this.r;
        if (abVar == null || !abVar.isDraggable()) {
            return;
        }
        this.r.a(latLng);
        AMap$OnMarkerDragListener aMap$OnMarkerDragListener = this.ad;
        if (aMap$OnMarkerDragListener != null) {
            aMap$OnMarkerDragListener.onMarkerDrag(this.q);
        }
    }

    private void a(Context context) {
        this.ap = null;
        this.aq = new GestureDetector(context, this);
        this.ar = bb.a(context, this);
        this.au = new Scroller(context);
        new DisplayMetrics();
        DisplayMetrics displayMetrics = context.getApplicationContext().getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.aC = i;
        int i2 = displayMetrics.heightPixels;
        this.aD = i2;
        this.av = i / 2;
        this.aw = i2 / 2;
    }

    private LatLng a(LatLng latLng) {
        ae aeVar = new ae();
        b(latLng.latitude, latLng.longitude, aeVar);
        aeVar.b -= 60;
        s sVar = new s();
        a(aeVar.a, aeVar.b, sVar);
        return new LatLng(sVar.b, sVar.a);
    }

    @Override // com.amap.api.mapcore2d.bb$b
    public boolean a(float f, float f2) {
        aq aqVar = this.b;
        if (aqVar != null) {
            aqVar.b(true);
        }
        if (this.az) {
            this.aA += f;
            this.aB += f2;
        }
        postInvalidate();
        return this.az;
    }

    @Override // com.amap.api.mapcore2d.bb$b
    public boolean a(float f, PointF pointF) {
        az$a az_a;
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "onScale");
        }
        az azVar = this.a;
        if (azVar != null && (az_a = azVar.e) != null) {
            az_a.c = false;
        }
        r();
        a(f, pointF, this.aA, this.aB);
        this.az = false;
        postInvalidateDelayed(8L);
        this.a.a(true);
        return true;
    }

    @Override // com.amap.api.mapcore2d.bb$b
    public boolean a(PointF pointF) {
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "startScale");
        }
        try {
            if (!c().isZoomGesturesEnabled()) {
                return false;
            }
        } catch (RemoteException e2) {
            cm.a(e2, "AMapDelegateImpGLSurfaceView", "startScale");
        }
        az azVar = this.a;
        if (azVar != null && azVar.e != null) {
            azVar.a(this.p);
            this.a.e.a(true);
            this.a.e.c = true;
        }
        this.az = true;
        return true;
    }

    private void a(float f, PointF pointF, float f2, float f3) {
        az$c az_c;
        try {
            if (!this.h.isZoomGesturesEnabled()) {
                return;
            }
        } catch (RemoteException e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "doScale");
        }
        az azVar = this.a;
        if (azVar == null || (az_c = azVar.c) == null) {
            return;
        }
        this.aK = 2;
        int iC = az_c.c() / 2;
        int iD = this.a.c.d() / 2;
        float fA = a((float) (((double) this.a.c.e()) + (Math.log(f) / Math.log(2.0d))));
        if (fA != this.a.c.e()) {
            float[] fArr = this.c;
            float f4 = fArr[1];
            fArr[0] = f4;
            fArr[1] = fA;
            if (f4 != fA) {
                w wVarA = this.a.b.a(iC, iD);
                this.a.c.a(fA);
                this.a.c.a(wVarA);
                D();
            }
        }
    }

    private void a(boolean z, CameraPosition cameraPosition) {
        if (this.L != null && this.M.a() && isEnabled()) {
            if (cameraPosition == null) {
                try {
                    cameraPosition = getCameraPosition();
                } catch (RemoteException e) {
                    cm.a(e, "AMapDelegateImpGLSurfaceView", "cameraChangeFinish");
                }
            }
            try {
                this.L.onCameraChangeFinish(cameraPosition);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(int i, int i2, s sVar) {
        PointF pointF = new PointF(i, i2);
        av avVar = this.O;
        w wVarA = avVar.a(pointF, avVar.l, avVar.n, avVar.k, avVar.o);
        if (sVar != null) {
            double dA = r.a(wVarA.b());
            double dA2 = r.a(wVarA.a());
            sVar.b = dA;
            sVar.a = dA2;
        }
    }

    private void a(int i, int i2, ae aeVar) {
        getZoomLevel();
        PointF pointF = new PointF(i, i2);
        av avVar = this.O;
        w wVarA = avVar.a(pointF, avVar.l, avVar.n, avVar.k, avVar.o);
        if (aeVar != null) {
            aeVar.a = (int) wVarA.e();
            aeVar.b = (int) wVarA.f();
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(double d, double d2, s sVar) {
        getZoomLevel();
        w wVar = new w((int) r.a(d), (int) r.a(d2));
        av avVar = this.O;
        PointF pointFB = avVar.b(wVar, avVar.l, avVar.n, avVar.k);
        if (sVar != null) {
            sVar.a = pointFB.x;
            sVar.b = pointFB.y;
        }
    }

    @Override // com.amap.api.mapcore2d.y
    public void a(double d, double d2, ae aeVar) {
        av avVar = this.O;
        if (avVar == null) {
            return;
        }
        w wVarB = avVar.b(new w((int) (d * 1000000.0d), (int) (d2 * 1000000.0d)));
        aeVar.a = wVarB.a();
        aeVar.b = wVarB.b();
    }

    public void a(MapCameraMessage mapCameraMessage, boolean z, long j) {
        int i;
        int i2;
        float fFloatValue;
        b bVar = this;
        if (bVar.b == null) {
            return;
        }
        try {
            LatLngBounds latLngBounds = mapCameraMessage.bounds;
            if (latLngBounds != null && latLngBounds.northeast != null && latLngBounds.southwest != null) {
                if (mapCameraMessage.width == 0) {
                    mapCameraMessage.width = bVar.a.c.c();
                }
                int iD = mapCameraMessage.height;
                if (iD == 0) {
                    iD = bVar.a.c.d();
                    mapCameraMessage.height = iD;
                }
                int i3 = iD;
                LatLng latLng = latLngBounds.northeast;
                double d = latLng.latitude * 1000000.0d;
                LatLng latLng2 = latLngBounds.southwest;
                float f = (float) (d - (latLng2.latitude * 1000000.0d));
                float f2 = (float) ((latLng.longitude * 1000000.0d) - (latLng2.longitude * 1000000.0d));
                float f3 = f == BitmapDescriptorFactory.HUE_RED ? 1.0f : f;
                float f4 = f2 == BitmapDescriptorFactory.HUE_RED ? 1.0f : f2;
                Pair<Float, Boolean> pairA = bVar.b.a(f3, f4, mapCameraMessage.width, i3, mapCameraMessage.paddingLeft + mapCameraMessage.paddingRight, mapCameraMessage.paddingTop + mapCameraMessage.paddingBottom);
                if (pairA != null) {
                    fFloatValue = ((Float) pairA.first).floatValue();
                    ((Boolean) pairA.second).getClass();
                    ae aeVar = new ae();
                    LatLng latLng3 = latLngBounds.northeast;
                    bVar.b(latLng3.latitude, latLng3.longitude, aeVar);
                    ae aeVar2 = new ae();
                    LatLng latLng4 = latLngBounds.southwest;
                    double d2 = latLng4.latitude;
                    double d3 = latLng4.longitude;
                    bVar = this;
                    bVar.b(d2, d3, aeVar2);
                    int iAbs = Math.abs(aeVar.a - aeVar2.a);
                    int iAbs2 = Math.abs(aeVar2.b - aeVar.b);
                    if (iAbs2 == 0) {
                        iAbs2 = 1;
                    }
                    if (iAbs == 0) {
                        iAbs = 1;
                    }
                    int iA = (int) a(bVar.getZoomLevel(), fFloatValue, iAbs);
                    int iA2 = (int) a(bVar.getZoomLevel(), fFloatValue, iAbs2);
                    LatLng latLng5 = latLngBounds.southwest;
                    i = (int) ((latLng5.latitude * 1000000.0d) + ((double) ((((mapCameraMessage.paddingTop - mapCameraMessage.paddingBottom) + iA2) * f3) / (iA2 * 2))));
                    i2 = (int) ((latLng5.longitude * 1000000.0d) + ((double) ((((mapCameraMessage.paddingRight - mapCameraMessage.paddingLeft) + iA) * f4) / (iA * 2))));
                } else {
                    LatLng latLng6 = latLngBounds.northeast;
                    double d4 = latLng6.latitude * 1000000.0d;
                    LatLng latLng7 = latLngBounds.southwest;
                    i = (int) ((d4 + (latLng7.latitude * 1000000.0d)) / 2.0d);
                    i2 = (int) (((latLng6.longitude * 1000000.0d) + (latLng7.longitude * 1000000.0d)) / 2.0d);
                    fFloatValue = -1.0f;
                }
                w wVar = new w(i, i2);
                aq aqVar = bVar.b;
                if (z) {
                    aqVar.a(wVar, (int) j);
                } else {
                    aqVar.a(wVar);
                }
                if (fFloatValue != -1.0f) {
                    bVar.b.c(fFloatValue);
                }
            }
        } catch (Exception e) {
            cm.a(e, "AMapDelegateImpGLSurfaceView", "newLatLngBoundsWithSize");
        }
    }

    private static float a(float f, float f2, double d) {
        return (float) (d / Math.pow(2.0d, f - f2));
    }
}
