package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearch$OnDistrictSearchListener;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.interfaces.IDistrictSearch;
import defpackage.zi5;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bf implements IDistrictSearch {
    private static HashMap<Integer, DistrictResult> f;
    private Context a;
    private DistrictSearchQuery b;
    private DistrictSearch$OnDistrictSearchListener c;
    private DistrictSearchQuery d;
    private int e;
    private Handler g;

    public bf(Context context) throws AMapException {
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.a = context.getApplicationContext();
        this.g = u.a();
    }

    private void a(DistrictResult districtResult) {
        int i;
        f = new HashMap<>();
        DistrictSearchQuery districtSearchQuery = this.b;
        if (districtSearchQuery == null || districtResult == null || (i = this.e) <= 0 || i <= districtSearchQuery.getPageNum()) {
            return;
        }
        f.put(Integer.valueOf(this.b.getPageNum()), districtResult);
    }

    private boolean b(int i) {
        return i < this.e && i >= 0;
    }

    public static /* synthetic */ Handler c(bf bfVar) {
        return bfVar.g;
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final DistrictSearchQuery getQuery() {
        return this.b;
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final DistrictResult searchDistrict() throws AMapException {
        int i;
        try {
            DistrictResult districtResult = new DistrictResult();
            s.a(this.a);
            if (!a()) {
                this.b = new DistrictSearchQuery();
            }
            districtResult.setQuery(this.b.clone());
            if (!this.b.weakEquals(this.d)) {
                this.e = 0;
                this.d = this.b.clone();
                HashMap<Integer, DistrictResult> map = f;
                if (map != null) {
                    map.clear();
                }
            }
            if (this.e == 0) {
                DistrictResult districtResultB = new l(this.a, this.b.clone()).b();
                if (districtResultB == null) {
                    return districtResultB;
                }
                this.e = districtResultB.getPageCount();
                a(districtResultB);
                return districtResultB;
            }
            DistrictResult districtResultA = a(this.b.getPageNum());
            if (districtResultA == null) {
                districtResultA = new l(this.a, this.b.clone()).b();
                DistrictSearchQuery districtSearchQuery = this.b;
                if (districtSearchQuery != null && districtResultA != null && (i = this.e) > 0 && i > districtSearchQuery.getPageNum()) {
                    f.put(Integer.valueOf(this.b.getPageNum()), districtResultA);
                }
            }
            return districtResultA;
        } catch (AMapException e) {
            j.a(e, "DistrictSearch", "searchDistrict");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void searchDistrictAnsy() {
        searchDistrictAsyn();
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void searchDistrictAsyn() {
        try {
            at.a().a(new bf$1(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void setOnDistrictSearchListener(DistrictSearch$OnDistrictSearchListener districtSearch$OnDistrictSearchListener) {
        this.c = districtSearch$OnDistrictSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IDistrictSearch
    public final void setQuery(DistrictSearchQuery districtSearchQuery) {
        this.b = districtSearchQuery;
    }

    public static /* synthetic */ DistrictSearch$OnDistrictSearchListener b(bf bfVar) {
        return bfVar.c;
    }

    public static /* synthetic */ DistrictSearchQuery a(bf bfVar) {
        return bfVar.b;
    }

    private boolean a() {
        return this.b != null;
    }

    private DistrictResult a(int i) throws AMapException {
        if (b(i)) {
            return f.get(Integer.valueOf(i));
        }
        zi5.a("无效的参数 - IllegalArgumentException");
        return null;
    }
}
