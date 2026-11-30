package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Point;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.widget.ListView;
import com.amap.api.maps2d.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class au extends ViewGroup {
    private y a;

    public au(Context context, y yVar) {
        super(context);
        this.a = yVar;
        setWillNotDraw(false);
    }

    private void a(View view, int i, int i2, int[] iArr) {
        View view2;
        if ((view instanceof ListView) && (view2 = (View) view.getParent()) != null) {
            iArr[0] = view2.getWidth();
            iArr[1] = view2.getHeight();
        }
        if (i <= 0 || i2 <= 0) {
            view.measure(0, 0);
        }
        if (i == -2) {
            iArr[0] = view.getMeasuredWidth();
        } else if (i == -1) {
            iArr[0] = getMeasuredWidth();
        } else {
            iArr[0] = i;
        }
        if (i2 == -2) {
            iArr[1] = view.getMeasuredHeight();
        } else if (i2 == -1) {
            iArr[1] = getMeasuredHeight();
        } else {
            iArr[1] = i2;
        }
    }

    private void b(View view, au$a au_a) {
        int[] iArr = new int[2];
        a(view, ((ViewGroup$LayoutParams) au_a).width, ((ViewGroup$LayoutParams) au_a).height, iArr);
        if (view instanceof ce) {
            a((ce) view, iArr, au_a.e);
            return;
        }
        if (view instanceof ap) {
            a(view, iArr[0], iArr[1], getWidth() - iArr[0], iArr[1], au_a.e);
            return;
        }
        if (view instanceof p) {
            a(view, iArr[0], iArr[1], 0, 0, au_a.e);
            return;
        }
        LatLng latLng = au_a.b;
        if (latLng != null) {
            Point pointA = null;
            try {
                pointA = this.a.d().a(new w((int) (latLng.latitude * 1000000.0d), (int) (latLng.longitude * 1000000.0d)), (Point) null);
            } catch (RemoteException e) {
                cm.a(e, "MapOverlayViewGroup", "layoutMap");
            }
            if (pointA == null) {
                return;
            }
            int i = pointA.x + au_a.c;
            pointA.x = i;
            int i2 = pointA.y + au_a.d;
            pointA.y = i2;
            a(view, iArr[0], iArr[1], i, i2, au_a.e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt != null) {
                    if (childAt.getLayoutParams() instanceof au$a) {
                        au$a au_a = (au$a) childAt.getLayoutParams();
                        if (au_a.a == 0) {
                            b(childAt, au_a);
                        } else {
                            a(childAt, au_a);
                        }
                    } else {
                        a(childAt, new au$a(childAt.getLayoutParams()));
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void a(View view, au$a au_a) {
        int[] iArr = new int[2];
        a(view, ((ViewGroup$LayoutParams) au_a).width, ((ViewGroup$LayoutParams) au_a).height, iArr);
        a(view, iArr[0], iArr[1], au_a.c, au_a.d, au_a.e);
    }

    private void a(ce ceVar, int[] iArr, int i) {
        int iB = ceVar.b();
        if (iB == 1) {
            a(ceVar, iArr[0], iArr[1], getWidth() - iArr[0], (getHeight() + iArr[1]) / 2, i);
        } else if (iB == 0) {
            a(ceVar, iArr[0], iArr[1], getWidth() - iArr[0], getHeight(), i);
        }
    }

    public void a() {
        onLayout(false, 0, 0, 0, 0);
    }

    private void a(View view, int i, int i2, int i3, int i4, int i5) {
        int i6 = i5 & 7;
        int i7 = i5 & 112;
        if (i6 == 5) {
            i3 -= i;
        } else if (i6 == 1) {
            i3 -= i / 2;
        }
        if (i7 == 80) {
            i4 -= i2;
        } else if (i7 == 16) {
            i4 -= i2 / 2;
        }
        view.layout(i3, i4, i + i3, i2 + i4);
    }
}
