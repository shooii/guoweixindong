package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.weather.LocalWeatherLive;
import com.amap.api.services.weather.WeatherSearchQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ay extends az<WeatherSearchQuery, LocalWeatherLive> {
    private LocalWeatherLive k;

    public ay(Context context, WeatherSearchQuery weatherSearchQuery) {
        super(context, weatherSearchQuery);
        this.k = new LocalWeatherLive();
    }

    private LocalWeatherLive c(String str) throws AMapException {
        LocalWeatherLive localWeatherLiveG = r.g(str);
        this.k = localWeatherLiveG;
        return localWeatherLiveG;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("output=json");
        String city = ((WeatherSearchQuery) ((a) this).b).getCity();
        if (!r.i(city)) {
            String strB = b.b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(strB);
        }
        stringBuffer.append("&extensions=base");
        stringBuffer.append("&key=" + br.f(((a) this).e));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.az, com.amap.api.col.s.dm
    public final /* bridge */ /* synthetic */ String h() {
        return super.h();
    }
}
