package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.LatLonSharePoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.interfaces.IShareSearch;
import com.amap.api.services.share.ShareSearch$OnShareSearchListener;
import com.amap.api.services.share.ShareSearch$ShareBusRouteQuery;
import com.amap.api.services.share.ShareSearch$ShareDrivingRouteQuery;
import com.amap.api.services.share.ShareSearch$ShareFromAndTo;
import com.amap.api.services.share.ShareSearch$ShareNaviQuery;
import com.amap.api.services.share.ShareSearch$ShareWalkRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bo implements IShareSearch {
    private static String b = "http://wb.amap.com/?r=%f,%f,%s,%f,%f,%s,%d,%d,%d,%s,%s,%s&sourceapplication=openapi/0";
    private static String c = "http://wb.amap.com/?q=%f,%f,%s&sourceapplication=openapi/0";
    private static String d = "http://wb.amap.com/?n=%f,%f,%f,%f,%d&sourceapplication=openapi/0";
    private static String e = "http://wb.amap.com/?p=%s,%f,%f,%s,%s&sourceapplication=openapi/0";
    private static final String f = "";
    private Context a;
    private ShareSearch$OnShareSearchListener g;

    public bo(Context context) throws AMapException {
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a == ca$c.SuccessCode) {
            this.a = context;
        } else {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
    }

    public static /* synthetic */ ShareSearch$OnShareSearchListener a(bo boVar) {
        return boVar.g;
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchBusRouteShareUrl(ShareSearch$ShareBusRouteQuery shareSearch$ShareBusRouteQuery) throws AMapException {
        try {
            if (shareSearch$ShareBusRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            int busMode = shareSearch$ShareBusRouteQuery.getBusMode();
            ShareSearch$ShareFromAndTo shareFromAndTo = shareSearch$ShareBusRouteQuery.getShareFromAndTo();
            if (shareFromAndTo.getFrom() == null || shareFromAndTo.getTo() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            LatLonPoint from = shareFromAndTo.getFrom();
            LatLonPoint to = shareFromAndTo.getTo();
            String fromName = shareFromAndTo.getFromName();
            String toName = shareFromAndTo.getToName();
            String str = b;
            Double dValueOf = Double.valueOf(from.getLatitude());
            Double dValueOf2 = Double.valueOf(from.getLongitude());
            Double dValueOf3 = Double.valueOf(to.getLatitude());
            Double dValueOf4 = Double.valueOf(to.getLongitude());
            Integer numValueOf = Integer.valueOf(busMode);
            String str2 = f;
            return new aq(this.a, String.format(str, dValueOf, dValueOf2, fromName, dValueOf3, dValueOf4, toName, numValueOf, 1, 0, str2, str2, str2)).b();
        } catch (AMapException e2) {
            j.a(e2, "ShareSearch", "searchBusRouteShareUrl");
            throw e2;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchBusRouteShareUrlAsyn(ShareSearch$ShareBusRouteQuery shareSearch$ShareBusRouteQuery) {
        try {
            at.a().a(new bo$2(this, shareSearch$ShareBusRouteQuery));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchDrivingRouteShareUrl(ShareSearch$ShareDrivingRouteQuery shareSearch$ShareDrivingRouteQuery) throws AMapException {
        try {
            if (shareSearch$ShareDrivingRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            int drivingMode = shareSearch$ShareDrivingRouteQuery.getDrivingMode();
            ShareSearch$ShareFromAndTo shareFromAndTo = shareSearch$ShareDrivingRouteQuery.getShareFromAndTo();
            if (shareFromAndTo.getFrom() == null || shareFromAndTo.getTo() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            LatLonPoint from = shareFromAndTo.getFrom();
            LatLonPoint to = shareFromAndTo.getTo();
            String fromName = shareFromAndTo.getFromName();
            String toName = shareFromAndTo.getToName();
            String str = b;
            Double dValueOf = Double.valueOf(from.getLatitude());
            Double dValueOf2 = Double.valueOf(from.getLongitude());
            Double dValueOf3 = Double.valueOf(to.getLatitude());
            Double dValueOf4 = Double.valueOf(to.getLongitude());
            Integer numValueOf = Integer.valueOf(drivingMode);
            String str2 = f;
            return new aq(this.a, String.format(str, dValueOf, dValueOf2, fromName, dValueOf3, dValueOf4, toName, numValueOf, 0, 0, str2, str2, str2)).b();
        } catch (AMapException e2) {
            j.a(e2, "ShareSearch", "searchDrivingRouteShareUrl");
            throw e2;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchDrivingRouteShareUrlAsyn(ShareSearch$ShareDrivingRouteQuery shareSearch$ShareDrivingRouteQuery) {
        try {
            at.a().a(new bo$4(this, shareSearch$ShareDrivingRouteQuery));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchLocationShareUrl(LatLonSharePoint latLonSharePoint) throws AMapException {
        try {
            if (latLonSharePoint == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            return new aq(this.a, String.format(c, Double.valueOf(latLonSharePoint.getLatitude()), Double.valueOf(latLonSharePoint.getLongitude()), latLonSharePoint.getSharePointName())).b();
        } catch (AMapException e2) {
            j.a(e2, "ShareSearch", "searchLocationShareUrl");
            throw e2;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchLocationShareUrlAsyn(LatLonSharePoint latLonSharePoint) {
        try {
            at.a().a(new bo$6(this, latLonSharePoint));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchNaviShareUrl(ShareSearch$ShareNaviQuery shareSearch$ShareNaviQuery) throws AMapException {
        try {
            if (shareSearch$ShareNaviQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            ShareSearch$ShareFromAndTo fromAndTo = shareSearch$ShareNaviQuery.getFromAndTo();
            if (fromAndTo.getTo() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            LatLonPoint from = fromAndTo.getFrom();
            LatLonPoint to = fromAndTo.getTo();
            int naviMode = shareSearch$ShareNaviQuery.getNaviMode();
            return new aq(this.a, fromAndTo.getFrom() == null ? String.format(d, null, null, Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), Integer.valueOf(naviMode)) : String.format(d, Double.valueOf(from.getLatitude()), Double.valueOf(from.getLongitude()), Double.valueOf(to.getLatitude()), Double.valueOf(to.getLongitude()), Integer.valueOf(naviMode))).b();
        } catch (AMapException e2) {
            j.a(e2, "ShareSearch", "searchNaviShareUrl");
            throw e2;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchNaviShareUrlAsyn(ShareSearch$ShareNaviQuery shareSearch$ShareNaviQuery) {
        try {
            at.a().a(new bo$5(this, shareSearch$ShareNaviQuery));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchPoiShareUrl(PoiItem poiItem) throws AMapException {
        if (poiItem != null) {
            try {
                if (poiItem.getLatLonPoint() != null) {
                    LatLonPoint latLonPoint = poiItem.getLatLonPoint();
                    return new aq(this.a, String.format(e, poiItem.getPoiId(), Double.valueOf(latLonPoint.getLatitude()), Double.valueOf(latLonPoint.getLongitude()), poiItem.getTitle(), poiItem.getSnippet())).b();
                }
            } catch (AMapException e2) {
                j.a(e2, "ShareSearch", "searchPoiShareUrl");
                throw e2;
            }
        }
        throw new AMapException("无效的参数 - IllegalArgumentException");
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchPoiShareUrlAsyn(PoiItem poiItem) {
        try {
            at.a().a(new bo$1(this, poiItem));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final String searchWalkRouteShareUrl(ShareSearch$ShareWalkRouteQuery shareSearch$ShareWalkRouteQuery) throws AMapException {
        try {
            if (shareSearch$ShareWalkRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            int walkMode = shareSearch$ShareWalkRouteQuery.getWalkMode();
            ShareSearch$ShareFromAndTo shareFromAndTo = shareSearch$ShareWalkRouteQuery.getShareFromAndTo();
            if (shareFromAndTo.getFrom() == null || shareFromAndTo.getTo() == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            LatLonPoint from = shareFromAndTo.getFrom();
            LatLonPoint to = shareFromAndTo.getTo();
            String fromName = shareFromAndTo.getFromName();
            String toName = shareFromAndTo.getToName();
            String str = b;
            Double dValueOf = Double.valueOf(from.getLatitude());
            Double dValueOf2 = Double.valueOf(from.getLongitude());
            Double dValueOf3 = Double.valueOf(to.getLatitude());
            Double dValueOf4 = Double.valueOf(to.getLongitude());
            Integer numValueOf = Integer.valueOf(walkMode);
            String str2 = f;
            return new aq(this.a, String.format(str, dValueOf, dValueOf2, fromName, dValueOf3, dValueOf4, toName, numValueOf, 2, 0, str2, str2, str2)).b();
        } catch (AMapException e2) {
            j.a(e2, "ShareSearch", "searchWalkRouteShareUrl");
            throw e2;
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void searchWalkRouteShareUrlAsyn(ShareSearch$ShareWalkRouteQuery shareSearch$ShareWalkRouteQuery) {
        try {
            at.a().a(new bo$3(this, shareSearch$ShareWalkRouteQuery));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.services.interfaces.IShareSearch
    public final void setOnShareSearchListener(ShareSearch$OnShareSearchListener shareSearch$OnShareSearchListener) {
        this.g = shareSearch$OnShareSearchListener;
    }
}
