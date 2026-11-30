package com.amap.api.col.s;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import defpackage.oq5;
import defpackage.s20;
import defpackage.zi5;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j {
    private static void a(int i, String str) throws JSONException, AMapException {
        if (i != 0) {
            if (i == 22000) {
                oq5.a(AMapException.AMAP_SERVICE_TABLEID_NOT_EXIST, str);
                return;
            }
            if (i == 32200) {
                oq5.a(AMapException.AMAP_NEARBY_INVALID_USERID, str);
                return;
            }
            if (i == 32201) {
                oq5.a(AMapException.AMAP_NEARBY_KEY_NOT_BIND, str);
                return;
            }
            switch (i) {
                case 10000:
                    return;
                case 10001:
                    oq5.a(AMapException.AMAP_INVALID_USER_KEY, str);
                    return;
                case s20.CAMERA_CHARACTERISTICS_CREATION_ERROR /* 10002 */:
                    oq5.a(AMapException.AMAP_SERVICE_NOT_AVAILBALE, str);
                    return;
                case 10003:
                    oq5.a(AMapException.AMAP_DAILY_QUERY_OVER_LIMIT, str);
                    return;
                case 10004:
                    oq5.a(AMapException.AMAP_ACCESS_TOO_FREQUENT, str);
                    return;
                case 10005:
                    oq5.a(AMapException.AMAP_INVALID_USER_IP, str);
                    return;
                case 10006:
                    oq5.a(AMapException.AMAP_INVALID_USER_DOMAIN, str);
                    return;
                case 10007:
                    oq5.a("用户签名未通过", str);
                    return;
                case 10008:
                    oq5.a(AMapException.AMAP_INVALID_USER_SCODE, str);
                    return;
                case 10009:
                    oq5.a(AMapException.AMAP_USERKEY_PLAT_NOMATCH, str);
                    return;
                case 10010:
                    oq5.a(AMapException.AMAP_IP_QUERY_OVER_LIMIT, str);
                    return;
                case 10011:
                    oq5.a(AMapException.AMAP_NOT_SUPPORT_HTTPS, str);
                    return;
                case 10012:
                    oq5.a(AMapException.AMAP_INSUFFICIENT_PRIVILEGES, str);
                    return;
                case 10013:
                    oq5.a(AMapException.AMAP_USER_KEY_RECYCLED, str);
                    return;
                default:
                    switch (i) {
                        case 20000:
                            oq5.a(AMapException.AMAP_SERVICE_INVALID_PARAMS, str);
                            return;
                        case 20001:
                            oq5.a(AMapException.AMAP_SERVICE_MISSING_REQUIRED_PARAMS, str);
                            return;
                        case 20002:
                            oq5.a(AMapException.AMAP_SERVICE_ILLEGAL_REQUEST, str);
                            return;
                        case 20003:
                            oq5.a(AMapException.AMAP_SERVICE_UNKNOWN_ERROR, str);
                            return;
                        default:
                            switch (i) {
                                case 20800:
                                    oq5.a(AMapException.AMAP_ROUTE_OUT_OF_SERVICE, str);
                                    return;
                                case 20801:
                                    oq5.a(AMapException.AMAP_ROUTE_NO_ROADS_NEARBY, str);
                                    return;
                                case 20802:
                                    oq5.a(AMapException.AMAP_ROUTE_FAIL, str);
                                    return;
                                case 20803:
                                    oq5.a(AMapException.AMAP_OVER_DIRECTION_RANGE, str);
                                    return;
                                default:
                                    switch (i) {
                                        case 30000:
                                            oq5.a(AMapException.AMAP_ENGINE_RESPONSE_ERROR, str);
                                            return;
                                        case 30001:
                                            oq5.a(AMapException.AMAP_ENGINE_RESPONSE_DATA_ERROR, str);
                                            return;
                                        case 30002:
                                            oq5.a(AMapException.AMAP_ENGINE_CONNECT_TIMEOUT, str);
                                            return;
                                        case 30003:
                                            oq5.a(AMapException.AMAP_ENGINE_RETURN_TIMEOUT, str);
                                            return;
                                        default:
                                            switch (i) {
                                                case 32000:
                                                    oq5.a(AMapException.AMAP_ENGINE_TABLEID_NOT_EXIST, str);
                                                    return;
                                                case 32001:
                                                    oq5.a(AMapException.AMAP_ID_NOT_EXIST, str);
                                                    return;
                                                case 32002:
                                                    oq5.a(AMapException.AMAP_SERVICE_MAINTENANCE, str);
                                                    return;
                                                default:
                                                    if (!TextUtils.isEmpty(str) && i > 0) {
                                                        throw new AMapException(str, 2, str, i);
                                                    }
                                                    throw new AMapException(str, 2, str);
                                            }
                                    }
                            }
                    }
            }
        }
    }

    public static void b(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                a(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"));
                return;
            }
            if (jSONObject.has("status")) {
                String string = jSONObject.getString("status");
                if (string.equals(WakedResultReceiver.CONTEXT_KEY)) {
                    return;
                }
                if (string.equals("0") && !jSONObject.has("infocode")) {
                    throw new AMapException(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
                }
                int i = jSONObject.getInt("infocode");
                if (string.equals("0")) {
                    a(i, jSONObject.getString("info"));
                }
            }
        } catch (JSONException e) {
            a(e, "CoreUtil", "paseAuthFailurJson");
            zi5.a("协议解析错误 - ProtocolException");
        }
    }

    public static void c(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("errcode")) {
                a(jSONObject.getInt("errcode"), jSONObject.getString("errmsg"));
                return;
            }
            if (jSONObject.has("status")) {
                if (jSONObject.optInt("status") == 0) {
                    if (!jSONObject.has("infocode")) {
                        throw new AMapException(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
                    }
                    a(jSONObject.getInt("infocode"), jSONObject.getString("info"));
                }
                int iOptInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
                if (iOptInt == 0) {
                    return;
                }
                String strOptString = jSONObject.optString("message");
                throw new AMapException(strOptString, 2, strOptString, Integer.parseInt(WakedResultReceiver.CONTEXT_KEY.concat(String.valueOf(iOptInt))));
            }
        } catch (JSONException e) {
            a(e, "CoreUtil", "paseAuthFailurJson");
            zi5.a("协议解析错误 - ProtocolException");
        }
    }

    public static Date d(String str) {
        if (str != null && !str.trim().equals("")) {
            try {
                return new SimpleDateFormat("HHmm").parse(str);
            } catch (ParseException e) {
                a(e, "CoreUtil", "parseString2Time");
            }
        }
        return null;
    }

    public static Date e(String str) {
        if (str != null && !str.trim().equals("")) {
            try {
                return new SimpleDateFormat("HH:mm").parse(str);
            } catch (ParseException e) {
                a(e, "CoreUtil", "parseTime");
            }
        }
        return null;
    }

    public static double b(List<LatLonPoint> list) {
        double latitude = 0.0d;
        if (list == null || list.size() < 3) {
            return 0.0d;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            LatLonPoint latLonPoint = list.get(i);
            i++;
            LatLonPoint latLonPoint2 = list.get(i % size);
            double longitude = latLonPoint.getLongitude() * 111319.49079327357d * Math.cos(latLonPoint.getLatitude() * 0.017453292519943295d);
            double latitude2 = latLonPoint.getLatitude() * 111319.49079327357d;
            latitude += (longitude * (latLonPoint2.getLatitude() * 111319.49079327357d)) - (((latLonPoint2.getLongitude() * 111319.49079327357d) * Math.cos(latLonPoint2.getLatitude() * 0.017453292519943295d)) * latitude2);
        }
        return Math.abs(latitude / 2.0d);
    }

    public static boolean a(String str) {
        return str == null || str.trim().length() == 0;
    }

    public static double a(double d) {
        return Double.parseDouble(new DecimalFormat("0.000000", new DecimalFormatSymbols(Locale.US)).format(d));
    }

    public static String a(LatLonPoint latLonPoint) {
        if (latLonPoint == null) {
            return "";
        }
        return a(latLonPoint.getLongitude()) + "," + a(latLonPoint.getLatitude());
    }

    public static String a(Date date) {
        return date != null ? new SimpleDateFormat("HH:mm").format(date) : "";
    }

    public static String a(List<LatLonPoint> list) {
        return a(list, ";");
    }

    public static String a(List<LatLonPoint> list, String str) {
        if (list == null) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); i++) {
            LatLonPoint latLonPoint = list.get(i);
            if (latLonPoint != null) {
                double dA = a(latLonPoint.getLongitude());
                double dA2 = a(latLonPoint.getLatitude());
                stringBuffer.append(dA);
                stringBuffer.append(",");
                stringBuffer.append(dA2);
                stringBuffer.append(str);
            }
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        return stringBuffer.toString();
    }

    public static void a(Throwable th, String str, String str2) {
        try {
            cs csVarC = cs.c();
            if (csVarC != null) {
                csVarC.b(th, str, str2);
            }
            th.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static float a(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        if (latLonPoint != null && latLonPoint2 != null) {
            try {
                double longitude = latLonPoint.getLongitude();
                double d = longitude * 0.01745329251994329d;
                double latitude = latLonPoint.getLatitude() * 0.01745329251994329d;
                double longitude2 = latLonPoint2.getLongitude() * 0.01745329251994329d;
                double latitude2 = latLonPoint2.getLatitude() * 0.01745329251994329d;
                double dSin = Math.sin(d);
                double dSin2 = Math.sin(latitude);
                double dCos = Math.cos(d);
                double dCos2 = Math.cos(latitude);
                double dSin3 = Math.sin(longitude2);
                double dSin4 = Math.sin(latitude2);
                double dCos3 = Math.cos(longitude2);
                double dCos4 = Math.cos(latitude2);
                double[] dArr = {dCos * dCos2, dCos2 * dSin, dSin2};
                double[] dArr2 = {dCos3 * dCos4, dCos4 * dSin3, dSin4};
                double d2 = dArr[0];
                double d3 = dArr2[0];
                double d4 = (d2 - d3) * (d2 - d3);
                double d5 = dArr[1];
                double d6 = dArr2[1];
                double d7 = d4 + ((d5 - d6) * (d5 - d6));
                double d8 = dArr[2];
                double d9 = dArr2[2];
                return (float) (Math.asin(Math.sqrt(d7 + ((d8 - d9) * (d8 - d9))) / 2.0d) * 1.27420015798544E7d);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return BitmapDescriptorFactory.HUE_RED;
    }

    public static String a(int i) {
        StringBuilder sb = new StringBuilder();
        if ((i & 1) != 0) {
            sb.append("cost,");
        }
        if ((i & 2) != 0) {
            sb.append("tmcs,");
        }
        if ((i & 4) != 0) {
            sb.append("navi,");
        }
        if ((i & 8) != 0) {
            sb.append("cities,");
        }
        if ((i & 16) != 0) {
            sb.append("polyline,");
        }
        if ((i & 32) != 0) {
            sb.append("elec_consume_info,");
        }
        if ((i & 64) != 0) {
            sb.append("charge_station_info,");
        }
        sb.replace(sb.length() - 1, sb.length(), "");
        return sb.toString();
    }
}
