package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.busline.BusLineQuery;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusLineSearch$OnBusLineSearchListener;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IBusLineSearch;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bb implements IBusLineSearch {
    private Context a;
    private BusLineSearch$OnBusLineSearchListener b;
    private BusLineQuery c;
    private BusLineQuery d;
    private int e;
    private ArrayList<BusLineResult> f = new ArrayList<>();
    private Handler g;

    public bb(Context context, BusLineQuery busLineQuery) throws AMapException {
        this.g = null;
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.a = context.getApplicationContext();
        this.c = busLineQuery;
        if (busLineQuery != null) {
            this.d = busLineQuery.clone();
        }
        this.g = u.a();
    }

    private void a(BusLineResult busLineResult) {
        int i;
        this.f = new ArrayList<>();
        int i2 = 0;
        while (true) {
            i = this.e;
            if (i2 >= i) {
                break;
            }
            this.f.add(null);
            i2++;
        }
        if (i < 0 || !a(this.c.getPageNumber())) {
            return;
        }
        this.f.set(this.c.getPageNumber(), busLineResult);
    }

    private BusLineResult b(int i) {
        if (a(i)) {
            return this.f.get(i);
        }
        xm5.a("page out of range");
        return null;
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final BusLineQuery getQuery() {
        return this.c;
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final BusLineResult searchBusLine() throws AMapException {
        try {
            s.a(this.a);
            if (this.d == null || !a()) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!this.c.weakEquals(this.d)) {
                this.d = this.c.clone();
                this.e = 0;
                ArrayList<BusLineResult> arrayList = this.f;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
            if (this.e == 0) {
                BusLineResult busLineResult = (BusLineResult) new e(this.a, this.c.clone()).b();
                a(busLineResult);
                return busLineResult;
            }
            BusLineResult busLineResultB = b(this.c.getPageNumber());
            if (busLineResultB != null) {
                return busLineResultB;
            }
            BusLineResult busLineResult2 = (BusLineResult) new e(this.a, this.c).b();
            this.f.set(this.c.getPageNumber(), busLineResult2);
            return busLineResult2;
        } catch (AMapException e) {
            j.a(e, "BusLineSearch", "searchBusLine");
            throw new AMapException(e.getErrorMessage());
        }
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final void searchBusLineAsyn() {
        try {
            at.a().a(new bb$1(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final void setOnBusLineSearchListener(BusLineSearch$OnBusLineSearchListener busLineSearch$OnBusLineSearchListener) {
        this.b = busLineSearch$OnBusLineSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IBusLineSearch
    public final void setQuery(BusLineQuery busLineQuery) {
        if (this.c.weakEquals(busLineQuery)) {
            return;
        }
        this.c = busLineQuery;
        this.d = busLineQuery.clone();
    }

    public static /* synthetic */ Handler b(bb bbVar) {
        return bbVar.g;
    }

    public static /* synthetic */ BusLineSearch$OnBusLineSearchListener a(bb bbVar) {
        return bbVar.b;
    }

    private boolean a(int i) {
        return i < this.e && i >= 0;
    }

    private boolean a() {
        BusLineQuery busLineQuery = this.c;
        return (busLineQuery == null || j.a(busLineQuery.getQueryString())) ? false : true;
    }
}
