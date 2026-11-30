package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.interfaces.IPoiSearchV2;
import com.amap.api.services.poisearch.PoiResultV2;
import com.amap.api.services.poisearch.PoiSearchV2$OnPoiSearchListener;
import com.amap.api.services.poisearch.PoiSearchV2$Query;
import com.amap.api.services.poisearch.PoiSearchV2$SearchBound;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bk implements IPoiSearchV2 {
    private static HashMap<Integer, PoiResultV2> i;
    private PoiSearchV2$SearchBound a;
    private PoiSearchV2$Query b;
    private Context c;
    private PoiSearchV2$OnPoiSearchListener d;
    private String e = "zh-CN";
    private PoiSearchV2$Query f;
    private PoiSearchV2$SearchBound g;
    private int h;
    private Handler j;

    public bk(Context context, PoiSearchV2$Query poiSearchV2$Query) throws AMapException {
        this.j = null;
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.c = context.getApplicationContext();
        setQuery(poiSearchV2$Query);
        this.j = u.a();
    }

    private void a(PoiResultV2 poiResultV2) {
        int i2;
        i = new HashMap<>();
        PoiSearchV2$Query poiSearchV2$Query = this.b;
        if (poiSearchV2$Query == null || poiResultV2 == null || (i2 = this.h) <= 0 || i2 <= poiSearchV2$Query.getPageNum()) {
            return;
        }
        i.put(Integer.valueOf(this.b.getPageNum()), poiResultV2);
    }

    private boolean b() {
        PoiSearchV2$SearchBound bound = getBound();
        return bound != null && bound.getShape().equals("Bound");
    }

    private boolean c() {
        PoiSearchV2$SearchBound bound = getBound();
        if (bound == null) {
            return true;
        }
        if (bound.getShape().equals("Bound")) {
            return bound.getCenter() != null;
        }
        if (!bound.getShape().equals("Polygon")) {
            if (!bound.getShape().equals("Rectangle")) {
                return true;
            }
            LatLonPoint lowerLeft = bound.getLowerLeft();
            LatLonPoint upperRight = bound.getUpperRight();
            return lowerLeft != null && upperRight != null && lowerLeft.getLatitude() < upperRight.getLatitude() && lowerLeft.getLongitude() < upperRight.getLongitude();
        }
        List<LatLonPoint> polyGonList = bound.getPolyGonList();
        if (polyGonList == null || polyGonList.size() == 0) {
            return false;
        }
        for (int i2 = 0; i2 < polyGonList.size(); i2++) {
            if (polyGonList.get(i2) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiSearchV2$SearchBound getBound() {
        return this.a;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final String getLanguage() {
        return this.e;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiSearchV2$Query getQuery() {
        return this.b;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiResultV2 searchPOI() throws AMapException {
        try {
            s.a(this.c);
            if (!b() && !a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!c()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            PoiSearchV2$Query poiSearchV2$Query = this.b;
            if (poiSearchV2$Query == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if ((!poiSearchV2$Query.queryEquals(this.f) && this.a == null) || (!this.b.queryEquals(this.f) && !this.a.equals(this.g))) {
                this.h = 0;
                this.f = this.b.clone();
                PoiSearchV2$SearchBound poiSearchV2$SearchBound = this.a;
                if (poiSearchV2$SearchBound != null) {
                    this.g = poiSearchV2$SearchBound.clone();
                }
                HashMap<Integer, PoiResultV2> map = i;
                if (map != null) {
                    map.clear();
                }
            }
            PoiSearchV2$SearchBound poiSearchV2$SearchBound2 = this.a;
            PoiSearchV2$SearchBound poiSearchV2$SearchBoundClone = poiSearchV2$SearchBound2 != null ? poiSearchV2$SearchBound2.clone() : null;
            al.a().a(this.b.getQueryString());
            this.b.setPageNum(al.a().k(this.b.getPageNum()));
            this.b.setPageSize(al.a().l(this.b.getPageSize()));
            if (this.h == 0) {
                PoiResultV2 poiResultV2B = new ac(this.c, new ag(this.b.clone(), poiSearchV2$SearchBoundClone)).b();
                a(poiResultV2B);
                return poiResultV2B;
            }
            PoiResultV2 poiResultV2A = a(this.b.getPageNum());
            if (poiResultV2A != null) {
                return poiResultV2A;
            }
            PoiResultV2 poiResultV2B2 = new ac(this.c, new ag(this.b.clone(), poiSearchV2$SearchBoundClone)).b();
            i.put(Integer.valueOf(this.b.getPageNum()), poiResultV2B2);
            return poiResultV2B2;
        } catch (AMapException e) {
            j.a(e, "PoiSearch", "searchPOI");
            throw new AMapException(e.getErrorMessage());
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void searchPOIAsyn() {
        try {
            at.a().a(new bk$1(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final PoiItemV2 searchPOIId(String str) throws AMapException {
        s.a(this.c);
        PoiSearchV2$Query poiSearchV2$Query = this.b;
        return new aa(this.c, str, poiSearchV2$Query != null ? poiSearchV2$Query.clone() : null).b();
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void searchPOIIdAsyn(String str) {
        at.a().a(new bk$2(this, str));
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setBound(PoiSearchV2$SearchBound poiSearchV2$SearchBound) {
        this.a = poiSearchV2$SearchBound;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setLanguage(String str) {
        if ("en".equals(str)) {
            this.e = "en";
        } else {
            this.e = "zh-CN";
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setOnPoiSearchListener(PoiSearchV2$OnPoiSearchListener poiSearchV2$OnPoiSearchListener) {
        this.d = poiSearchV2$OnPoiSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearchV2
    public final void setQuery(PoiSearchV2$Query poiSearchV2$Query) {
        this.b = poiSearchV2$Query;
    }

    public static /* synthetic */ PoiSearchV2$OnPoiSearchListener b(bk bkVar) {
        return bkVar.d;
    }

    private boolean b(int i2) {
        return i2 <= this.h && i2 >= 0;
    }

    private boolean a() {
        PoiSearchV2$Query poiSearchV2$Query = this.b;
        if (poiSearchV2$Query == null) {
            return false;
        }
        return (j.a(poiSearchV2$Query.getQueryString()) && j.a(this.b.getCategory())) ? false : true;
    }

    public static /* synthetic */ Handler a(bk bkVar) {
        return bkVar.j;
    }

    private PoiResultV2 a(int i2) {
        if (b(i2)) {
            return i.get(Integer.valueOf(i2));
        }
        xm5.a("page out of range");
        return null;
    }
}
