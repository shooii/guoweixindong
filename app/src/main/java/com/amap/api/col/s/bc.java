package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.busline.BusStationQuery;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.busline.BusStationSearch$OnBusStationSearchListener;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusStationSearch;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bc implements IBusStationSearch {
    private Context a;
    private BusStationSearch$OnBusStationSearchListener b;
    private BusStationQuery c;
    private BusStationQuery d;
    private ArrayList<BusStationResult> e = new ArrayList<>();
    private int f;
    private Handler g;

    public bc(Context context, BusStationQuery busStationQuery) throws AMapException {
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.a = context.getApplicationContext();
        this.c = busStationQuery;
        this.g = u.a();
    }

    private void a(BusStationResult busStationResult) {
        int i;
        this.e = new ArrayList<>();
        int i2 = 0;
        while (true) {
            i = this.f;
            if (i2 > i) {
                break;
            }
            this.e.add(null);
            i2++;
        }
        if (i > 0) {
            this.e.set(this.c.getPageNumber(), busStationResult);
        }
    }

    private BusStationResult b(int i) {
        if (a(i)) {
            return this.e.get(i);
        }
        xm5.a("page out of range");
        return null;
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final BusStationQuery getQuery() {
        return this.c;
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final BusStationResult searchBusStation() throws AMapException {
        try {
            s.a(this.a);
            if (!a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!this.c.weakEquals(this.d)) {
                this.d = this.c.clone();
                this.f = 0;
                ArrayList<BusStationResult> arrayList = this.e;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
            if (this.f == 0) {
                BusStationResult busStationResult = (BusStationResult) new e(this.a, this.c).b();
                this.f = busStationResult.getPageCount();
                a(busStationResult);
                return busStationResult;
            }
            BusStationResult busStationResultB = b(this.c.getPageNumber());
            if (busStationResultB != null) {
                return busStationResultB;
            }
            BusStationResult busStationResult2 = (BusStationResult) new e(this.a, this.c).b();
            this.e.set(this.c.getPageNumber(), busStationResult2);
            return busStationResult2;
        } catch (AMapException e) {
            j.a(e, "BusStationSearch", "searchBusStation");
            throw new AMapException(e.getErrorMessage());
        } catch (Throwable th) {
            j.a(th, "BusStationSearch", "searchBusStation");
            return null;
        }
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final void searchBusStationAsyn() {
        try {
            at.a().a(new bc$1(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final void setOnBusStationSearchListener(BusStationSearch$OnBusStationSearchListener busStationSearch$OnBusStationSearchListener) {
        this.b = busStationSearch$OnBusStationSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IBusStationSearch
    public final void setQuery(BusStationQuery busStationQuery) {
        if (busStationQuery.weakEquals(this.c)) {
            return;
        }
        this.c = busStationQuery;
    }

    public static /* synthetic */ Handler b(bc bcVar) {
        return bcVar.g;
    }

    public static /* synthetic */ BusStationSearch$OnBusStationSearchListener a(bc bcVar) {
        return bcVar.b;
    }

    private boolean a(int i) {
        return i <= this.f && i >= 0;
    }

    private boolean a() {
        BusStationQuery busStationQuery = this.c;
        return (busStationQuery == null || j.a(busStationQuery.getQueryString())) ? false : true;
    }
}
