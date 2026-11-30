package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.interfaces.INearbySearch;
import com.amap.api.services.nearby.NearbySearch$NearbyListener;
import com.amap.api.services.nearby.NearbySearch$NearbyQuery;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.nearby.UploadInfo;
import com.amap.api.services.nearby.UploadInfoCallback;
import defpackage.zi5;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bi implements INearbySearch {
    private static long e;
    private String b;
    private Context c;
    private u d;
    private ExecutorService f;
    private UploadInfoCallback k;
    private TimerTask l;
    private List<NearbySearch$NearbyListener> a = new ArrayList();
    private LatLonPoint g = null;
    private String h = null;
    private boolean i = false;
    private Timer j = new Timer();

    public bi(Context context) throws AMapException {
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.c = context.getApplicationContext();
        this.d = u.a();
    }

    private int a() throws AMapException {
        try {
            if (this.i) {
                throw new AMapException(AMapException.AMAP_CLIENT_UPLOADAUTO_STARTED_ERROR);
            }
            if (!a(this.b)) {
                throw new AMapException(AMapException.AMAP_CLIENT_USERID_ILLEGAL);
            }
            s.a(this.c);
            return new v(this.c, this.b).b().intValue();
        } catch (AMapException e2) {
            throw e2;
        } catch (Throwable unused) {
            zi5.a(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
            return 0;
        }
    }

    private int b(UploadInfo uploadInfo) {
        try {
            s.a(this.c);
            if (uploadInfo == null) {
                return AMapException.CODE_AMAP_CLIENT_NEARBY_NULL_RESULT;
            }
            long time = new Date().getTime();
            if (time - e < 6500) {
                return AMapException.CODE_AMAP_CLIENT_UPLOAD_TOO_FREQUENT;
            }
            e = time;
            String userID = uploadInfo.getUserID();
            if (!a(userID)) {
                return AMapException.CODE_AMAP_CLIENT_USERID_ILLEGAL;
            }
            if (TextUtils.isEmpty(this.h)) {
                this.h = userID;
            }
            if (!userID.equals(this.h)) {
                return AMapException.CODE_AMAP_CLIENT_USERID_ILLEGAL;
            }
            LatLonPoint point = uploadInfo.getPoint();
            if (point != null && !point.equals(this.g)) {
                new x(this.c, uploadInfo).b();
                this.g = point.copy();
                return 1000;
            }
            return AMapException.CODE_AMAP_CLIENT_UPLOAD_LOCATION_ERROR;
        } catch (AMapException e2) {
            return e2.getErrorCode();
        } catch (Throwable unused) {
            return AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR;
        }
    }

    public static /* synthetic */ int c(bi biVar) throws AMapException {
        return biVar.a();
    }

    public static /* synthetic */ UploadInfoCallback d(bi biVar) {
        return biVar.k;
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void addNearbyListener(NearbySearch$NearbyListener nearbySearch$NearbyListener) {
        try {
            this.a.add(nearbySearch$NearbyListener);
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "addNearbyListener");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void clearUserInfoAsyn() {
        try {
            at.a().a(new bi$1(this));
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "clearUserInfoAsynThrowable");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void destroy() {
        try {
            this.j.cancel();
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "destryoy");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void removeNearbyListener(NearbySearch$NearbyListener nearbySearch$NearbyListener) {
        if (nearbySearch$NearbyListener == null) {
            return;
        }
        try {
            this.a.remove(nearbySearch$NearbyListener);
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "removeNearbyListener");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final NearbySearchResult searchNearbyInfo(NearbySearch$NearbyQuery nearbySearch$NearbyQuery) throws AMapException {
        try {
            s.a(this.c);
            if (a(nearbySearch$NearbyQuery)) {
                return new w(this.c, nearbySearch$NearbyQuery).b();
            }
            throw new AMapException("无效的参数 - IllegalArgumentException");
        } catch (AMapException e2) {
            throw e2;
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "searchNearbyInfo");
            zi5.a(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
            return null;
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void searchNearbyInfoAsyn(NearbySearch$NearbyQuery nearbySearch$NearbyQuery) {
        try {
            at.a().a(new bi$3(this, nearbySearch$NearbyQuery));
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "searchNearbyInfoAsynThrowable");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void setUserID(String str) {
        this.b = str;
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void startUploadNearbyInfoAuto(UploadInfoCallback uploadInfoCallback, int i) {
        TimerTask timerTask;
        if (i < 7000) {
            i = 7000;
        }
        try {
            this.k = uploadInfoCallback;
            if (this.i && (timerTask = this.l) != null) {
                timerTask.cancel();
            }
            this.i = true;
            bi$a bi_a = new bi$a(this, (byte) 0);
            this.l = bi_a;
            this.j.schedule(bi_a, 0L, i);
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "startUploadNearbyInfoAuto");
        }
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final synchronized void stopUploadNearbyInfoAuto() {
        try {
            TimerTask timerTask = this.l;
            if (timerTask != null) {
                timerTask.cancel();
            }
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "stopUploadNearbyInfoAuto");
        }
        this.i = false;
        this.l = null;
    }

    @Override // com.amap.api.services.interfaces.INearbySearch
    public final void uploadNearbyInfoAsyn(UploadInfo uploadInfo) {
        ExecutorService executorServiceNewSingleThreadExecutor = this.f;
        if (executorServiceNewSingleThreadExecutor == null) {
            executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            this.f = executorServiceNewSingleThreadExecutor;
        }
        executorServiceNewSingleThreadExecutor.submit(new bi$2(this, uploadInfo));
    }

    public static /* synthetic */ u a(bi biVar) {
        return biVar.d;
    }

    public static /* synthetic */ int a(bi biVar, UploadInfo uploadInfo) {
        return biVar.a(uploadInfo);
    }

    private int a(UploadInfo uploadInfo) {
        return this.i ? AMapException.CODE_AMAP_CLIENT_UPLOADAUTO_STARTED_ERROR : b(uploadInfo);
    }

    private static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.compile("^[a-z0-9A-Z_-]{1,32}$").matcher(str).find();
    }

    private static boolean a(NearbySearch$NearbyQuery nearbySearch$NearbyQuery) {
        return (nearbySearch$NearbyQuery == null || nearbySearch$NearbyQuery.getCenterPoint() == null) ? false : true;
    }

    public static /* synthetic */ List b(bi biVar) {
        return biVar.a;
    }

    public static /* synthetic */ int b(bi biVar, UploadInfo uploadInfo) {
        return biVar.b(uploadInfo);
    }
}
