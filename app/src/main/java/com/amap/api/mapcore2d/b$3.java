package com.amap.api.mapcore2d;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.amap.api.maps2d.AMap$CancelableCallback;
import com.amap.api.maps2d.AMap$OnMapScreenShotListener;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CameraPosition;
import com.amap.api.maps2d.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$3 extends Handler {
    String a = "handleMessage";
    final /* synthetic */ b b;

    public b$3(b bVar) {
        this.b = bVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0072 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:9:0x0012, B:20:0x0029, B:22:0x002e, B:24:0x003a, B:27:0x0043, B:29:0x0048, B:37:0x007b, B:39:0x0083, B:40:0x0096, B:43:0x00a0, B:44:0x00a5, B:31:0x0052, B:33:0x005a, B:35:0x0066, B:36:0x0072, B:46:0x00aa, B:49:0x00b6, B:54:0x00c4, B:56:0x00d1, B:57:0x00da, B:59:0x00e2, B:61:0x00ea, B:63:0x00f6, B:64:0x0114, B:66:0x011c, B:70:0x0137, B:67:0x0126, B:69:0x012e, B:71:0x0143, B:52:0x00bc, B:72:0x0148, B:74:0x014e, B:75:0x0157, B:76:0x015e, B:78:0x0164, B:80:0x0183, B:82:0x0187, B:83:0x018c, B:85:0x0192, B:87:0x019e, B:90:0x01ac, B:92:0x01f3, B:93:0x01f5, B:94:0x01fd, B:96:0x0206, B:98:0x020f, B:97:0x020a), top: B:102:0x0012, inners: #1 }] */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        b bVar;
        az azVar;
        az$b az_b;
        Bitmap bitmapCreateBitmap;
        Bitmap drawingCache;
        if (message == null || (azVar = (bVar = this.b).a) == null || azVar.c == null) {
            return;
        }
        try {
            int i = message.what;
            if (i == 2) {
                StringBuilder sb = new StringBuilder("Key验证失败：[");
                Object obj = message.obj;
                if (obj != null) {
                    sb.append(obj);
                } else {
                    sb.append(cr.b);
                }
                sb.append("]");
                Log.w("amapsdk", sb.toString());
                return;
            }
            if (i == 13) {
                if (b.n(bVar) != null && b.n(this.b).g() && b.n(this.b).h() == 2) {
                    m mVarA = m.a(new ae(b.n(this.b).b(), b.n(this.b).c()), b.n(this.b).d(), b.n(this.b).e(), b.n(this.b).f());
                    if (b.n(this.b).a()) {
                        mVarA.isChangeFinished = true;
                    }
                    this.b.e.a(mVarA);
                    return;
                }
                return;
            }
            if (i == 19) {
                if (azVar == null || (az_b = azVar.d) == null) {
                    return;
                }
                az_b.a();
                return;
            }
            if (i == 10) {
                if (b.j(bVar) != null) {
                    b.j(this.b).onCameraChange(new CameraPosition(b.m(this.b), this.b.getZoomLevel(), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED));
                    return;
                }
                return;
            }
            if (i == 11) {
                if (b.c(bVar) != null) {
                    b.c(this.b).onMapLoaded();
                }
                b.d(this.b);
                return;
            }
            switch (i) {
                case 15:
                    b.b(bVar);
                    return;
                case 16:
                    try {
                        Bitmap bitmap = (Bitmap) message.obj;
                        if (bitmap.isRecycled()) {
                            return;
                        } else {
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
                        }
                        break;
                    } catch (Exception e) {
                        cm.a(e, "AMapDelegateImpGLSurfaceView", this.a);
                        bitmapCreateBitmap = null;
                    }
                    if (bitmapCreateBitmap != null) {
                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                        if (b.e(this.b) != null) {
                            b.e(this.b).draw(canvas);
                        }
                        if (b.f(this.b) != null && b.g(this.b) != null && (drawingCache = b.f(this.b).getDrawingCache(true)) != null) {
                            canvas.drawBitmap(drawingCache, b.f(this.b).getLeft(), b.f(this.b).getTop(), new Paint());
                        }
                        if (b.h(this.b) != null) {
                            b.h(this.b).onMapScreenShot(bitmapCreateBitmap);
                        }
                    } else if (b.h(this.b) != null) {
                        b.h(this.b).onMapScreenShot(null);
                    }
                    this.b.destroyDrawingCache();
                    b.a(this.b, (AMap$OnMapScreenShotListener) null);
                    return;
                case 17:
                    CameraPosition cameraPositionI = b.i(bVar);
                    if (b.j(this.b) != null) {
                        b.a(this.b, true, cameraPositionI);
                    }
                    String str = q.h;
                    if (str == null || str.trim().length() == 0) {
                        if (cameraPositionI.zoom >= 10.0f) {
                            LatLng latLng = cameraPositionI.target;
                            if (cl.a(latLng.latitude, latLng.longitude)) {
                                b.e(this.b).setVisibility(0);
                            } else {
                                b.e(this.b).setVisibility(8);
                            }
                        } else {
                            b.e(this.b).setVisibility(0);
                        }
                    }
                    if (b.k(this.b) != null) {
                        b.a(this.b, true);
                        b.k(this.b).onFinish();
                        b.a(this.b, false);
                    }
                    boolean zL = b.l(this.b);
                    b bVar2 = this.b;
                    if (zL) {
                        b.b(bVar2, false);
                        return;
                    } else {
                        b.a(bVar2, (AMap$CancelableCallback) null);
                        return;
                    }
                default:
                    return;
            }
            cm.a(th, "AMapDelegateImpGLSurfaceView", "handle_handleMessage");
        } catch (Throwable th) {
            cm.a(th, "AMapDelegateImpGLSurfaceView", "handle_handleMessage");
        }
    }
}
