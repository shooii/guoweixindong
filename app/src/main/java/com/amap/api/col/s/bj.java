package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IPoiSearch;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch$OnPoiSearchListener;
import com.amap.api.services.poisearch.PoiSearch$Query;
import com.amap.api.services.poisearch.PoiSearch$SearchBound;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bj implements IPoiSearch {
    private static HashMap<Integer, PoiResult> i;
    private PoiSearch$SearchBound a;
    private PoiSearch$Query b;
    private Context c;
    private PoiSearch$OnPoiSearchListener d;
    private String e = "zh-CN";
    private PoiSearch$Query f;
    private PoiSearch$SearchBound g;
    private int h;
    private Handler j;

    public bj(Context context, PoiSearch$Query poiSearch$Query) throws AMapException {
        this.j = null;
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.c = context.getApplicationContext();
        setQuery(poiSearch$Query);
        this.j = u.a();
    }

    private void a(PoiResult poiResult) {
        int i2;
        i = new HashMap<>();
        PoiSearch$Query poiSearch$Query = this.b;
        if (poiSearch$Query == null || poiResult == null || (i2 = this.h) <= 0 || i2 <= poiSearch$Query.getPageNum()) {
            return;
        }
        i.put(Integer.valueOf(this.b.getPageNum()), poiResult);
    }

    private boolean b() {
        PoiSearch$SearchBound bound = getBound();
        return bound != null && bound.getShape().equals("Bound");
    }

    private boolean c() {
        PoiSearch$SearchBound bound = getBound();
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

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiSearch$SearchBound getBound() {
        return this.a;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final String getLanguage() {
        return this.e;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiSearch$Query getQuery() {
        return this.b;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiResult searchPOI() throws AMapException {
        try {
            s.a(this.c);
            if (!b() && !a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!c()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            PoiSearch$Query poiSearch$Query = this.b;
            if (poiSearch$Query == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if ((!poiSearch$Query.queryEquals(this.f) && this.a == null) || (!this.b.queryEquals(this.f) && !this.a.equals(this.g))) {
                this.h = 0;
                this.f = this.b.clone();
                PoiSearch$SearchBound poiSearch$SearchBound = this.a;
                if (poiSearch$SearchBound != null) {
                    this.g = poiSearch$SearchBound.clone();
                }
                HashMap<Integer, PoiResult> map = i;
                if (map != null) {
                    map.clear();
                }
            }
            PoiSearch$SearchBound poiSearch$SearchBound2 = this.a;
            PoiSearch$SearchBound poiSearch$SearchBoundClone = poiSearch$SearchBound2 != null ? poiSearch$SearchBound2.clone() : null;
            al.a().a(this.b.getQueryString());
            this.b.setPageNum(al.a().k(this.b.getPageNum()));
            this.b.setPageSize(al.a().l(this.b.getPageSize()));
            if (this.h == 0) {
                PoiResult poiResultB = new ab(this.c, new af(this.b.clone(), poiSearch$SearchBoundClone)).b();
                a(poiResultB);
                return poiResultB;
            }
            PoiResult poiResultA = a(this.b.getPageNum());
            if (poiResultA != null) {
                return poiResultA;
            }
            PoiResult poiResultB2 = new ab(this.c, new af(this.b.clone(), poiSearch$SearchBoundClone)).b();
            i.put(Integer.valueOf(this.b.getPageNum()), poiResultB2);
            return poiResultB2;
        } catch (AMapException e) {
            j.a(e, "PoiSearch", "searchPOI");
            throw new AMapException(e.getErrorMessage());
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void searchPOIAsyn() {
        try {
            at.a().a(new bj$1(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final PoiItem searchPOIId(String str) throws AMapException {
        s.a(this.c);
        PoiSearch$Query poiSearch$Query = this.b;
        return new z(this.c, str, poiSearch$Query != null ? poiSearch$Query.clone() : null).b();
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void searchPOIIdAsyn(String str) {
        at.a().a(new bj$2(this, str));
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setBound(PoiSearch$SearchBound poiSearch$SearchBound) {
        this.a = poiSearch$SearchBound;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setLanguage(String str) {
        if ("en".equals(str)) {
            this.e = "en";
        } else {
            this.e = "zh-CN";
        }
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setOnPoiSearchListener(PoiSearch$OnPoiSearchListener poiSearch$OnPoiSearchListener) {
        this.d = poiSearch$OnPoiSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IPoiSearch
    public final void setQuery(PoiSearch$Query poiSearch$Query) {
        this.b = poiSearch$Query;
    }

    public static /* synthetic */ PoiSearch$OnPoiSearchListener b(bj bjVar) {
        return bjVar.d;
    }

    private boolean b(int i2) {
        return i2 <= this.h && i2 >= 0;
    }

    private boolean a() {
        PoiSearch$Query poiSearch$Query = this.b;
        if (poiSearch$Query == null) {
            return false;
        }
        return (j.a(poiSearch$Query.getQueryString()) && j.a(this.b.getCategory())) ? false : true;
    }

    public static /* synthetic */ Handler a(bj bjVar) {
        return bjVar.j;
    }

    private PoiResult a(int i2) {
        if (b(i2)) {
            return i.get(Integer.valueOf(i2));
        }
        xm5.a("page out of range");
        return null;
    }
}
