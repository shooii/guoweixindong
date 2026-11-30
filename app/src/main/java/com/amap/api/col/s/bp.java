package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IWeatherSearch;
import com.amap.api.services.weather.LocalWeatherForecastResult;
import com.amap.api.services.weather.LocalWeatherLiveResult;
import com.amap.api.services.weather.WeatherSearch$OnWeatherSearchListener;
import com.amap.api.services.weather.WeatherSearchQuery;
import defpackage.zi5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bp implements IWeatherSearch {
    private Context a;
    private WeatherSearchQuery b;
    private WeatherSearch$OnWeatherSearchListener c;
    private LocalWeatherLiveResult d;
    private LocalWeatherForecastResult e;
    private Handler f;

    public bp(Context context) throws AMapException {
        this.f = null;
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.a = context.getApplicationContext();
        this.f = u.a();
    }

    private LocalWeatherLiveResult a() throws AMapException {
        s.a(this.a);
        WeatherSearchQuery weatherSearchQuery = this.b;
        if (weatherSearchQuery != null) {
            ay ayVar = new ay(this.a, weatherSearchQuery);
            return LocalWeatherLiveResult.createPagedResult(ayVar.c_(), ayVar.b());
        }
        zi5.a("无效的参数 - IllegalArgumentException");
        return null;
    }

    private LocalWeatherForecastResult b() throws AMapException {
        s.a(this.a);
        WeatherSearchQuery weatherSearchQuery = this.b;
        if (weatherSearchQuery != null) {
            ax axVar = new ax(this.a, weatherSearchQuery);
            return LocalWeatherForecastResult.createPagedResult(axVar.c_(), axVar.b());
        }
        zi5.a("无效的参数 - IllegalArgumentException");
        return null;
    }

    public static /* synthetic */ WeatherSearch$OnWeatherSearchListener c(bp bpVar) {
        return bpVar.c;
    }

    public static /* synthetic */ LocalWeatherLiveResult d(bp bpVar) {
        return bpVar.d;
    }

    public static /* synthetic */ Handler e(bp bpVar) {
        return bpVar.f;
    }

    public static /* synthetic */ LocalWeatherForecastResult f(bp bpVar) throws AMapException {
        return bpVar.b();
    }

    public static /* synthetic */ LocalWeatherForecastResult g(bp bpVar) {
        return bpVar.e;
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final WeatherSearchQuery getQuery() {
        return this.b;
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void searchWeatherAsyn() {
        try {
            at.a().a(new bp$1(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void setOnWeatherSearchListener(WeatherSearch$OnWeatherSearchListener weatherSearch$OnWeatherSearchListener) {
        this.c = weatherSearch$OnWeatherSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IWeatherSearch
    public final void setQuery(WeatherSearchQuery weatherSearchQuery) {
        this.b = weatherSearchQuery;
    }

    public static /* synthetic */ LocalWeatherLiveResult a(bp bpVar, LocalWeatherLiveResult localWeatherLiveResult) {
        bpVar.d = localWeatherLiveResult;
        return localWeatherLiveResult;
    }

    public static /* synthetic */ LocalWeatherLiveResult b(bp bpVar) throws AMapException {
        return bpVar.a();
    }

    public static /* synthetic */ WeatherSearchQuery a(bp bpVar) {
        return bpVar.b;
    }

    public static /* synthetic */ LocalWeatherForecastResult a(bp bpVar, LocalWeatherForecastResult localWeatherForecastResult) {
        bpVar.e = localWeatherForecastResult;
        return localWeatherForecastResult;
    }
}
