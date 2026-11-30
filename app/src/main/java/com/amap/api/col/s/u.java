package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.busline.BusLineSearch$OnBusLineSearchListener;
import com.amap.api.services.busline.BusStationSearch$OnBusStationSearchListener;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearch$OnDistrictSearchListener;
import com.amap.api.services.geocoder.GeocodeSearch$OnGeocodeSearchListener;
import com.amap.api.services.help.Inputtips$InputtipsListener;
import com.amap.api.services.nearby.NearbySearch$NearbyListener;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.poisearch.PoiSearch$OnPoiSearchListener;
import com.amap.api.services.poisearch.PoiSearchV2$OnPoiSearchListener;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.BusRouteResultV2;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch$OnDistanceSearchListener;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RideRouteResultV2;
import com.amap.api.services.route.RouteSearch$OnRoutePlanSearchListener;
import com.amap.api.services.route.RouteSearch$OnRouteSearchListener;
import com.amap.api.services.route.RouteSearch$OnTruckRouteSearchListener;
import com.amap.api.services.route.RouteSearchV2$OnRouteSearchListener;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;
import com.amap.api.services.route.WalkRouteResultV2;
import com.amap.api.services.routepoisearch.RoutePOISearch$OnRoutePOISearchListener;
import com.amap.api.services.share.ShareSearch$OnShareSearchListener;
import com.amap.api.services.weather.WeatherSearch$OnWeatherSearchListener;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u extends Handler {
    private static u a;

    public u() {
    }

    private static void a(Message message) {
        int i = message.arg2;
        ShareSearch$OnShareSearchListener shareSearch$OnShareSearchListener = (ShareSearch$OnShareSearchListener) message.obj;
        String string = message.getData().getString("shareurlkey");
        if (shareSearch$OnShareSearchListener == null) {
            return;
        }
        switch (message.what) {
            case AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR /* 1100 */:
                shareSearch$OnShareSearchListener.onPoiShareUrlSearched(string, i);
                break;
            case AMapException.CODE_AMAP_ENGINE_RESPONSE_DATA_ERROR /* 1101 */:
                shareSearch$OnShareSearchListener.onLocationShareUrlSearched(string, i);
                break;
            case AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT /* 1102 */:
                shareSearch$OnShareSearchListener.onNaviShareUrlSearched(string, i);
                break;
            case AMapException.CODE_AMAP_ENGINE_RETURN_TIMEOUT /* 1103 */:
                shareSearch$OnShareSearchListener.onBusRouteShareUrlSearched(string, i);
                break;
            case 1104:
                shareSearch$OnShareSearchListener.onDrivingRouteShareUrlSearched(string, i);
                break;
            case 1105:
                shareSearch$OnShareSearchListener.onWalkRouteShareUrlSearched(string, i);
                break;
        }
    }

    private static void b(Message message) {
        List list = (List) message.obj;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((NearbySearch$NearbyListener) it.next()).onNearbyInfoUploaded(message.what);
        }
    }

    private static void c(Message message) {
        List<NearbySearch$NearbyListener> list;
        u$f u_f = (u$f) message.obj;
        if (u_f == null || (list = u_f.a) == null || list.size() == 0) {
            return;
        }
        NearbySearchResult nearbySearchResult = message.what == 1000 ? u_f.b : null;
        Iterator<NearbySearch$NearbyListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onNearbyInfoSearched(nearbySearchResult, message.what);
        }
    }

    private static void d(Message message) {
        List list = (List) message.obj;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((NearbySearch$NearbyListener) it.next()).onUserInfoCleared(message.what);
        }
    }

    private static void e(Message message) {
        BusStationSearch$OnBusStationSearchListener busStationSearch$OnBusStationSearchListener;
        u$b u_b = (u$b) message.obj;
        if (u_b == null || (busStationSearch$OnBusStationSearchListener = u_b.b) == null) {
            return;
        }
        int i = message.what;
        busStationSearch$OnBusStationSearchListener.onBusStationSearched(i == 1000 ? u_b.a : null, i);
    }

    private static void f(Message message) {
        u$g u_g;
        PoiSearch$OnPoiSearchListener poiSearch$OnPoiSearchListener;
        Bundle data;
        int i = message.what;
        if (i == 600) {
            u$i u_i = (u$i) message.obj;
            if (u_i == null || (poiSearch$OnPoiSearchListener = u_i.b) == null || (data = message.getData()) == null) {
                return;
            }
            poiSearch$OnPoiSearchListener.onPoiSearched(u_i.a, data.getInt(MyLocationStyle.ERROR_CODE));
            return;
        }
        if (i != 602 || (u_g = (u$g) message.obj) == null) {
            return;
        }
        PoiSearch$OnPoiSearchListener poiSearch$OnPoiSearchListener2 = u_g.b;
        Bundle data2 = message.getData();
        if (data2 != null) {
            poiSearch$OnPoiSearchListener2.onPoiItemSearched(u_g.a, data2.getInt(MyLocationStyle.ERROR_CODE));
        }
    }

    private static void g(Message message) {
        u$h u_h;
        PoiSearchV2$OnPoiSearchListener poiSearchV2$OnPoiSearchListener;
        Bundle data;
        int i = message.what;
        if (i == 603) {
            u$j u_j = (u$j) message.obj;
            if (u_j == null || (poiSearchV2$OnPoiSearchListener = u_j.b) == null || (data = message.getData()) == null) {
                return;
            }
            poiSearchV2$OnPoiSearchListener.onPoiSearched(u_j.a, data.getInt(MyLocationStyle.ERROR_CODE));
            return;
        }
        if (i != 604 || (u_h = (u$h) message.obj) == null) {
            return;
        }
        PoiSearchV2$OnPoiSearchListener poiSearchV2$OnPoiSearchListener2 = u_h.b;
        Bundle data2 = message.getData();
        if (data2 != null) {
            poiSearchV2$OnPoiSearchListener2.onPoiItemSearched(u_h.a, data2.getInt(MyLocationStyle.ERROR_CODE));
        }
    }

    private static void h(Message message) {
        Inputtips$InputtipsListener inputtips$InputtipsListener = (Inputtips$InputtipsListener) message.obj;
        if (inputtips$InputtipsListener == null) {
            return;
        }
        inputtips$InputtipsListener.onGetInputtips(message.what == 1000 ? message.getData().getParcelableArrayList("result") : null, message.what);
    }

    private static void i(Message message) {
        u$e u_e;
        GeocodeSearch$OnGeocodeSearchListener geocodeSearch$OnGeocodeSearchListener;
        GeocodeSearch$OnGeocodeSearchListener geocodeSearch$OnGeocodeSearchListener2;
        int i = message.what;
        if (i == 201) {
            u$k u_k = (u$k) message.obj;
            if (u_k == null || (geocodeSearch$OnGeocodeSearchListener2 = u_k.b) == null) {
                return;
            }
            geocodeSearch$OnGeocodeSearchListener2.onRegeocodeSearched(u_k.a, message.arg2);
            return;
        }
        if (i != 200 || (u_e = (u$e) message.obj) == null || (geocodeSearch$OnGeocodeSearchListener = u_e.b) == null) {
            return;
        }
        geocodeSearch$OnGeocodeSearchListener.onGeocodeSearched(u_e.a, message.arg2);
    }

    private static void j(Message message) {
        DistrictSearch$OnDistrictSearchListener districtSearch$OnDistrictSearchListener = (DistrictSearch$OnDistrictSearchListener) message.obj;
        if (districtSearch$OnDistrictSearchListener == null) {
            return;
        }
        districtSearch$OnDistrictSearchListener.onDistrictSearched((DistrictResult) message.getData().getParcelable("result"));
    }

    private static void k(Message message) {
        BusLineSearch$OnBusLineSearchListener busLineSearch$OnBusLineSearchListener;
        u$a u_a = (u$a) message.obj;
        if (u_a == null || (busLineSearch$OnBusLineSearchListener = u_a.b) == null) {
            return;
        }
        int i = message.what;
        busLineSearch$OnBusLineSearchListener.onBusLineSearched(i == 1000 ? u_a.a : null, i);
    }

    private static void l(Message message) {
        Bundle data;
        RouteSearch$OnRouteSearchListener routeSearch$OnRouteSearchListener = (RouteSearch$OnRouteSearchListener) message.obj;
        if (routeSearch$OnRouteSearchListener == null) {
            return;
        }
        int i = message.what;
        if (i == 100) {
            Bundle data2 = message.getData();
            if (data2 != null) {
                routeSearch$OnRouteSearchListener.onBusRouteSearched((BusRouteResult) message.getData().getParcelable("result"), data2.getInt(MyLocationStyle.ERROR_CODE));
                return;
            }
            return;
        }
        if (i == 101) {
            Bundle data3 = message.getData();
            if (data3 != null) {
                routeSearch$OnRouteSearchListener.onDriveRouteSearched((DriveRouteResult) message.getData().getParcelable("result"), data3.getInt(MyLocationStyle.ERROR_CODE));
                return;
            }
            return;
        }
        if (i == 102) {
            Bundle data4 = message.getData();
            if (data4 != null) {
                routeSearch$OnRouteSearchListener.onWalkRouteSearched((WalkRouteResult) message.getData().getParcelable("result"), data4.getInt(MyLocationStyle.ERROR_CODE));
                return;
            }
            return;
        }
        if (i == 103) {
            Bundle data5 = message.getData();
            if (data5 != null) {
                routeSearch$OnRouteSearchListener.onRideRouteSearched((RideRouteResult) message.getData().getParcelable("result"), data5.getInt(MyLocationStyle.ERROR_CODE));
                return;
            }
            return;
        }
        if (i != 104 || (data = message.getData()) == null) {
            return;
        }
        routeSearch$OnRouteSearchListener.onRideRouteSearched((RideRouteResult) message.getData().getParcelable("result"), data.getInt(MyLocationStyle.ERROR_CODE));
    }

    private static void m(Message message) {
        Bundle data;
        RouteSearchV2$OnRouteSearchListener routeSearchV2$OnRouteSearchListener = (RouteSearchV2$OnRouteSearchListener) message.obj;
        if (routeSearchV2$OnRouteSearchListener == null) {
            return;
        }
        int i = message.what;
        if (i == 101) {
            Bundle data2 = message.getData();
            if (data2 != null) {
                routeSearchV2$OnRouteSearchListener.onDriveRouteSearched((DriveRouteResultV2) message.getData().getParcelable("result"), data2.getInt(MyLocationStyle.ERROR_CODE));
                return;
            }
            return;
        }
        if (i == 100) {
            Bundle data3 = message.getData();
            if (data3 != null) {
                routeSearchV2$OnRouteSearchListener.onBusRouteSearched((BusRouteResultV2) message.getData().getParcelable("result"), data3.getInt(MyLocationStyle.ERROR_CODE));
                return;
            }
            return;
        }
        if (i == 102) {
            Bundle data4 = message.getData();
            if (data4 != null) {
                routeSearchV2$OnRouteSearchListener.onWalkRouteSearched((WalkRouteResultV2) message.getData().getParcelable("result"), data4.getInt(MyLocationStyle.ERROR_CODE));
                return;
            }
            return;
        }
        if (i != 103 || (data = message.getData()) == null) {
            return;
        }
        routeSearchV2$OnRouteSearchListener.onRideRouteSearched((RideRouteResultV2) message.getData().getParcelable("result"), data.getInt(MyLocationStyle.ERROR_CODE));
    }

    private static void n(Message message) {
        Bundle data;
        RouteSearch$OnTruckRouteSearchListener routeSearch$OnTruckRouteSearchListener = (RouteSearch$OnTruckRouteSearchListener) message.obj;
        if (routeSearch$OnTruckRouteSearchListener == null || message.what != 104 || (data = message.getData()) == null) {
            return;
        }
        routeSearch$OnTruckRouteSearchListener.onTruckRouteSearched((TruckRouteRestult) message.getData().getParcelable("result"), data.getInt(MyLocationStyle.ERROR_CODE));
    }

    private static void o(Message message) {
        Bundle data;
        RouteSearch$OnRoutePlanSearchListener routeSearch$OnRoutePlanSearchListener = (RouteSearch$OnRoutePlanSearchListener) message.obj;
        if (routeSearch$OnRoutePlanSearchListener == null || message.what != 105 || (data = message.getData()) == null) {
            return;
        }
        routeSearch$OnRoutePlanSearchListener.onDriveRoutePlanSearched((DriveRoutePlanResult) message.getData().getParcelable("result"), data.getInt(MyLocationStyle.ERROR_CODE));
    }

    private static void p(Message message) {
        u$c u_c;
        int i = message.what;
        if (i == 700) {
            u$d u_d = (u$d) message.obj;
            if (u_d == null) {
                return;
            }
            u_d.b.onCloudSearched(u_d.a, message.arg2);
            return;
        }
        if (i != 701 || (u_c = (u$c) message.obj) == null) {
            return;
        }
        u_c.b.onCloudItemDetailSearched(u_c.a, message.arg2);
    }

    private static void q(Message message) {
        u$m u_m;
        WeatherSearch$OnWeatherSearchListener weatherSearch$OnWeatherSearchListener;
        Bundle data;
        WeatherSearch$OnWeatherSearchListener weatherSearch$OnWeatherSearchListener2;
        Bundle data2;
        int i = message.what;
        if (i == 1301) {
            u$n u_n = (u$n) message.obj;
            if (u_n == null || (weatherSearch$OnWeatherSearchListener2 = u_n.b) == null || (data2 = message.getData()) == null) {
                return;
            }
            weatherSearch$OnWeatherSearchListener2.onWeatherLiveSearched(u_n.a, data2.getInt(MyLocationStyle.ERROR_CODE));
            return;
        }
        if (i != 1302 || (u_m = (u$m) message.obj) == null || (weatherSearch$OnWeatherSearchListener = u_m.b) == null || (data = message.getData()) == null) {
            return;
        }
        weatherSearch$OnWeatherSearchListener.onWeatherForecastSearched(u_m.a, data.getInt(MyLocationStyle.ERROR_CODE));
    }

    private static void r(Message message) {
        RoutePOISearch$OnRoutePOISearchListener routePOISearch$OnRoutePOISearchListener;
        Bundle data;
        u$l u_l = (u$l) message.obj;
        if (u_l == null || (routePOISearch$OnRoutePOISearchListener = u_l.b) == null || (data = message.getData()) == null) {
            return;
        }
        routePOISearch$OnRoutePOISearchListener.onRoutePoiSearched(u_l.a, data.getInt(MyLocationStyle.ERROR_CODE));
    }

    private static void s(Message message) {
        Bundle data;
        DistanceSearch$OnDistanceSearchListener distanceSearch$OnDistanceSearchListener = (DistanceSearch$OnDistanceSearchListener) message.obj;
        if (distanceSearch$OnDistanceSearchListener == null || message.what != 400 || (data = message.getData()) == null) {
            return;
        }
        distanceSearch$OnDistanceSearchListener.onDistanceSearched((DistanceResult) message.getData().getParcelable("result"), data.getInt(MyLocationStyle.ERROR_CODE));
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            int i = message.arg1;
            if (i == 101) {
                m(message);
                return;
            }
            switch (i) {
                case 1:
                    l(message);
                    return;
                case 2:
                    i(message);
                    return;
                case 3:
                    k(message);
                    return;
                case 4:
                    j(message);
                    return;
                case 5:
                    h(message);
                    return;
                case 6:
                    f(message);
                    return;
                case 7:
                    break;
                case 8:
                    d(message);
                    return;
                case 9:
                    c(message);
                    return;
                case 10:
                    b(message);
                    return;
                case 11:
                    a(message);
                    return;
                case 12:
                    p(message);
                    return;
                case 13:
                    q(message);
                    return;
                case 14:
                    r(message);
                    return;
                default:
                    switch (i) {
                        case 16:
                            s(message);
                            return;
                        case 17:
                            n(message);
                            return;
                        case 18:
                            o(message);
                            return;
                        case 19:
                            g(message);
                            break;
                        default:
                            return;
                    }
                    break;
            }
            e(message);
        } catch (Throwable th) {
            j.a(th, "MessageHandler", "handleMessage");
        }
    }

    private u(Looper looper) {
        super(looper);
    }

    public static synchronized u a() {
        u uVar;
        try {
            uVar = a;
            if (uVar == null) {
                if (Looper.myLooper() != null && Looper.myLooper() == Looper.getMainLooper()) {
                    uVar = new u();
                    a = uVar;
                } else {
                    uVar = new u(Looper.getMainLooper());
                    a = uVar;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return uVar;
    }
}
