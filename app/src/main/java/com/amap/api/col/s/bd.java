package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch$OnCloudSearchListener;
import com.amap.api.services.cloud.CloudSearch$Query;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.ICloudSearch;
import defpackage.zi5;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bd implements ICloudSearch {
    private Context a;
    private CloudSearch$OnCloudSearchListener b;
    private CloudSearch$Query c;
    private int d;
    private HashMap<Integer, CloudResult> e;
    private Handler f;

    public bd(Context context) throws AMapException {
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.a = context.getApplicationContext();
        this.f = u.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    private CloudResult a(CloudSearch$Query cloudSearch$Query) throws AMapException {
        CloudResult cloudResult = 0;
        try {
            if (!b(cloudSearch$Query)) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!cloudSearch$Query.queryEquals(this.c)) {
                this.d = 0;
                this.c = cloudSearch$Query.clone();
                HashMap<Integer, CloudResult> map = this.e;
                if (map != null) {
                    map.clear();
                }
            }
            ?? r1 = this.d;
            try {
                if (r1 == 0) {
                    CloudResult cloudResultB = new h(this.a, cloudSearch$Query).b();
                    a(cloudResultB, cloudSearch$Query);
                    return cloudResultB;
                }
                CloudResult cloudResultA = a(cloudSearch$Query.getPageNum());
                if (cloudResultA != null) {
                    return cloudResultA;
                }
                CloudResult cloudResultB2 = new h(this.a, cloudSearch$Query).b();
                this.e.put(Integer.valueOf(cloudSearch$Query.getPageNum()), cloudResultB2);
                return cloudResultB2;
            } catch (Throwable th) {
                th = th;
                cloudResult = r1;
                j.a(th, "CloudSearch", "searchCloud");
                if (th instanceof AMapException) {
                    throw th;
                }
                th.printStackTrace();
                return cloudResult;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean b(CloudSearch$Query cloudSearch$Query) {
        if (cloudSearch$Query == null || j.a(cloudSearch$Query.getTableID()) || cloudSearch$Query.getBound() == null) {
            return false;
        }
        if (cloudSearch$Query.getBound() != null && cloudSearch$Query.getBound().getShape().equals("Bound") && cloudSearch$Query.getBound().getCenter() == null) {
            return false;
        }
        if (cloudSearch$Query.getBound() != null && cloudSearch$Query.getBound().getShape().equals("Rectangle")) {
            LatLonPoint lowerLeft = cloudSearch$Query.getBound().getLowerLeft();
            LatLonPoint upperRight = cloudSearch$Query.getBound().getUpperRight();
            if (lowerLeft == null || upperRight == null || lowerLeft.getLatitude() >= upperRight.getLatitude() || lowerLeft.getLongitude() >= upperRight.getLongitude()) {
                return false;
            }
        }
        if (cloudSearch$Query.getBound() == null || !cloudSearch$Query.getBound().getShape().equals("Polygon")) {
            return true;
        }
        List<LatLonPoint> polyGonList = cloudSearch$Query.getBound().getPolyGonList();
        for (int i = 0; i < polyGonList.size(); i++) {
            if (polyGonList.get(i) == null) {
                return false;
            }
        }
        return true;
    }

    @Override // com.amap.api.services.interfaces.ICloudSearch
    public final void searchCloudAsyn(CloudSearch$Query cloudSearch$Query) {
        try {
            at.a().a(new bd$1(this, cloudSearch$Query));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.ICloudSearch
    public final void searchCloudDetailAsyn(String str, String str2) {
        try {
            at.a().a(new bd$2(this, str, str2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.ICloudSearch
    public final void setOnCloudSearchListener(CloudSearch$OnCloudSearchListener cloudSearch$OnCloudSearchListener) {
        this.b = cloudSearch$OnCloudSearchListener;
    }

    public static /* synthetic */ CloudResult a(bd bdVar, CloudSearch$Query cloudSearch$Query) throws AMapException {
        return bdVar.a(cloudSearch$Query);
    }

    public static /* synthetic */ CloudSearch$OnCloudSearchListener a(bd bdVar) {
        return bdVar.b;
    }

    public static /* synthetic */ CloudItemDetail a(bd bdVar, String str, String str2) throws AMapException {
        return bdVar.a(str, str2);
    }

    private CloudItemDetail a(String str, String str2) throws AMapException {
        if (str != null && !str.trim().equals("")) {
            if (str2 != null && !str2.trim().equals("")) {
                try {
                    return new g(this.a, new ae(str, str2)).b();
                } catch (Throwable th) {
                    j.a(th, "CloudSearch", "searchCloudDetail");
                    if (!(th instanceof AMapException)) {
                        th.printStackTrace();
                        return null;
                    }
                    throw th;
                }
            }
            zi5.a("无效的参数 - IllegalArgumentException");
            return null;
        }
        zi5.a("无效的参数 - IllegalArgumentException");
        return null;
    }

    private void a(CloudResult cloudResult, CloudSearch$Query cloudSearch$Query) {
        HashMap<Integer, CloudResult> map = new HashMap<>();
        this.e = map;
        if (this.d > 0) {
            map.put(Integer.valueOf(cloudSearch$Query.getPageNum()), cloudResult);
        }
    }

    private CloudResult a(int i) {
        if (b(i)) {
            return this.e.get(Integer.valueOf(i));
        }
        xm5.a("page out of range");
        return null;
    }

    private boolean b(int i) {
        return i <= this.d && i > 0;
    }

    public static /* synthetic */ Handler b(bd bdVar) {
        return bdVar.f;
    }
}
