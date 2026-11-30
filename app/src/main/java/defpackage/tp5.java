package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationClientOption$GeoLanguage;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.cl;
import java.nio.ByteBuffer;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tp5 {
    public StringBuilder a = new StringBuilder();
    public AMapLocationClientOption b = new AMapLocationClientOption();

    public static void f(yo5 yo5Var, short s) {
        if ("-1".equals(yo5Var.A())) {
            if (s == 101) {
                s = 100;
            }
            yo5Var.setConScenario(s);
        } else {
            if (s == -1) {
                s = 0;
            } else if (s == 0) {
                s = -1;
            }
            yo5Var.setConScenario(s);
        }
    }

    public static String i(String str) {
        return "[]".equals(str) ? "" : str;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0271  */
    /* JADX WARN: Code duplicated, block: B:97:0x0266  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.location.Location, com.amap.api.location.AMapLocation, yo5] */
    public final yo5 a(yo5 yo5Var, byte[] bArr, ro5 ro5Var) {
        ByteBuffer byteBufferWrap;
        yo5 yo5Var2;
        yo5 yo5Var3;
        ByteBuffer byteBuffer;
        byte b;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        ?? r2 = yo5Var;
        try {
            if (bArr == null) {
                r2.setErrorCode(5);
                ro5Var.p("#0504");
                this.a.append("binaryResult is null#0504");
                r2.setLocationDetail(this.a.toString());
                StringBuilder sb = this.a;
                sb.delete(0, sb.length());
                return r2;
            }
            byteBufferWrap = ByteBuffer.wrap(bArr);
            try {
                try {
                    if (byteBufferWrap.get() != 0) {
                        r2.setLongitude(gq5.a(((double) byteBufferWrap.getInt()) / 1000000.0d));
                        r2.setLatitude(gq5.a(((double) byteBufferWrap.getInt()) / 1000000.0d));
                        r2.setAccuracy(byteBufferWrap.getShort());
                        r2.z(String.valueOf((int) byteBufferWrap.get()));
                        r2.B(String.valueOf((int) byteBufferWrap.get()));
                        if (byteBufferWrap.get() == 1) {
                            byte[] bArr2 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr2);
                            try {
                                r2.setCountry(new String(bArr2, "UTF-8"));
                            } catch (Throwable unused) {
                            }
                            byte[] bArr3 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr3);
                            try {
                                str = new String(bArr3, "UTF-8");
                                try {
                                    r2.setProvince(str);
                                } catch (Throwable unused2) {
                                }
                            } catch (Throwable unused3) {
                                str = "";
                            }
                            byte[] bArr4 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr4);
                            try {
                                str2 = new String(bArr4, "UTF-8");
                                try {
                                    r2.setCity(str2);
                                } catch (Throwable unused4) {
                                }
                            } catch (Throwable unused5) {
                                str2 = "";
                            }
                            byte[] bArr5 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr5);
                            try {
                                str3 = new String(bArr5, "UTF-8");
                                try {
                                    r2.setDistrict(str3);
                                } catch (Throwable unused6) {
                                }
                            } catch (Throwable unused7) {
                                str3 = "";
                            }
                            byte[] bArr6 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr6);
                            try {
                                str4 = new String(bArr6, "UTF-8");
                                try {
                                    r2.setStreet(str4);
                                    r2.setRoad(str4);
                                } catch (Throwable unused8) {
                                }
                            } catch (Throwable unused9) {
                                str4 = "";
                            }
                            byte[] bArr7 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr7);
                            try {
                                str5 = new String(bArr7, "UTF-8");
                                try {
                                    r2.setNumber(str5);
                                } catch (Throwable unused10) {
                                }
                            } catch (Throwable unused11) {
                                str5 = "";
                            }
                            byte[] bArr8 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr8);
                            try {
                                str6 = new String(bArr8, "UTF-8");
                                try {
                                    r2.setPoiName(str6);
                                } catch (Throwable unused12) {
                                }
                            } catch (Throwable unused13) {
                                str6 = "";
                            }
                            byte[] bArr9 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr9);
                            try {
                                r2.setAoiName(new String(bArr9, "UTF-8"));
                            } catch (Throwable unused14) {
                            }
                            byte[] bArr10 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr10);
                            try {
                                str7 = new String(bArr10, "UTF-8");
                                try {
                                    r2.setAdCode(str7);
                                } catch (Throwable unused15) {
                                }
                            } catch (Throwable unused16) {
                                str7 = "";
                            }
                            byte[] bArr11 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr11);
                            try {
                                r2.setCityCode(new String(bArr11, "UTF-8"));
                            } catch (Throwable unused17) {
                            }
                            String str8 = str7;
                            byteBuffer = byteBufferWrap;
                            b = 1;
                            try {
                                e(r2, str, str2, str3, str4, str5, str6, str8);
                            } catch (Throwable th) {
                                th = th;
                                byteBufferWrap = byteBuffer;
                                yo5Var2 = new yo5("");
                                yo5Var2.setErrorCode(5);
                                ro5Var.p("#0505");
                                this.a.append("parser data error:" + th.getMessage() + "#0505");
                                dq5.p(null, 2054);
                                yo5Var2.setLocationDetail(this.a.toString());
                                yo5Var3 = yo5Var2;
                                if (byteBufferWrap != null) {
                                    byteBufferWrap.clear();
                                    yo5Var3 = yo5Var2;
                                }
                            }
                        } else {
                            byteBuffer = byteBufferWrap;
                            b = 1;
                        }
                        byteBuffer.get(new byte[byteBuffer.get() & 255]);
                        if (byteBuffer.get() == b) {
                            byteBuffer.getInt();
                            byteBuffer.getInt();
                            byteBuffer.getShort();
                        }
                        if (byteBuffer.get() == b) {
                            byte[] bArr12 = new byte[byteBuffer.get() & 255];
                            byteBuffer.get(bArr12);
                            try {
                                r2.setBuildingId(new String(bArr12, (String) r5));
                            } catch (Throwable unused18) {
                            }
                            byte[] bArr13 = new byte[byteBuffer.get() & 255];
                            byteBuffer.get(bArr13);
                            try {
                                r2.setFloor(new String(bArr13, (String) r5));
                            } catch (Throwable unused19) {
                            }
                        }
                        if (byteBuffer.get() == b) {
                            byteBuffer.get();
                            byteBuffer.getInt();
                            byteBuffer.get();
                        }
                        if (byteBuffer.get() == b) {
                            r2.setTime(byteBuffer.getLong());
                        }
                        int i = byteBuffer.getShort();
                        if (i > 0) {
                            byte[] bArr14 = new byte[i];
                            byteBuffer.get(bArr14);
                            if (i > 0) {
                                try {
                                    r2.s(new String(Base64.decode(bArr14, 0), "UTF-8"));
                                } catch (Throwable unused20) {
                                }
                            }
                        }
                        int i2 = byteBuffer.getShort();
                        if (i2 > 0) {
                            byteBuffer.get(new byte[i2]);
                        }
                        if (Double.valueOf(xp5.a).doubleValue() >= 5.1d) {
                            f(r2, byteBuffer.getShort());
                            r2.r(byteBuffer.get());
                        }
                        byteBuffer.clear();
                        yo5Var3 = r2;
                        if (this.a.length() > 0) {
                            StringBuilder sb2 = this.a;
                            sb2.delete(0, sb2.length());
                        }
                        return yo5Var3;
                    }
                    try {
                        r2.w(String.valueOf((int) byteBufferWrap.getShort()));
                        byteBufferWrap.clear();
                        byteBufferWrap.clear();
                        return r2;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                yo5Var2 = new yo5("");
                yo5Var2.setErrorCode(5);
                ro5Var.p("#0505");
                this.a.append("parser data error:" + th.getMessage() + "#0505");
                dq5.p(null, 2054);
                yo5Var2.setLocationDetail(this.a.toString());
                yo5Var3 = yo5Var2;
                if (byteBufferWrap != null) {
                    byteBufferWrap.clear();
                    yo5Var3 = yo5Var2;
                }
                if (this.a.length() > 0) {
                    StringBuilder sb3 = this.a;
                    sb3.delete(0, sb3.length());
                }
                return yo5Var3;
            } catch (Throwable th4) {
                if (byteBufferWrap != null) {
                    byteBufferWrap.clear();
                }
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
            byteBufferWrap = null;
        }
    }

    public final yo5 b(String str) {
        String str2;
        String str3;
        try {
            yo5 yo5Var = new yo5("");
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("regeocode");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("addressComponent");
            yo5Var.setCountry(i(jSONObjectOptJSONObject2.optString(bv.O)));
            String strI = i(jSONObjectOptJSONObject2.optString("province"));
            yo5Var.setProvince(strI);
            String strI2 = i(jSONObjectOptJSONObject2.optString("citycode"));
            yo5Var.setCityCode(strI2);
            String strOptString = jSONObjectOptJSONObject2.optString("city");
            if (!strI2.endsWith("010") && !strI2.endsWith("021") && !strI2.endsWith("022") && !strI2.endsWith("023")) {
                strOptString = i(strOptString);
                yo5Var.setCity(strOptString);
            } else if (strI != null && strI.length() > 0) {
                yo5Var.setCity(strI);
                strOptString = strI;
            }
            if (TextUtils.isEmpty(strOptString)) {
                yo5Var.setCity(strI);
                str2 = strI;
            } else {
                str2 = strOptString;
            }
            String strI3 = i(jSONObjectOptJSONObject2.optString("district"));
            yo5Var.setDistrict(strI3);
            String strI4 = i(jSONObjectOptJSONObject2.optString("adcode"));
            yo5Var.setAdCode(strI4);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("streetNumber");
            String strI5 = i(jSONObjectOptJSONObject3.optString("street"));
            yo5Var.setStreet(strI5);
            yo5Var.setRoad(strI5);
            String strI6 = i(jSONObjectOptJSONObject3.optString("number"));
            yo5Var.setNumber(strI6);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pois");
            if (jSONArrayOptJSONArray.length() > 0) {
                String strI7 = i(jSONArrayOptJSONArray.getJSONObject(0).optString("name"));
                yo5Var.setPoiName(strI7);
                str3 = strI7;
            } else {
                str3 = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("aois");
            if (jSONArrayOptJSONArray2.length() > 0) {
                yo5Var.setAoiName(i(jSONArrayOptJSONArray2.getJSONObject(0).optString("name")));
            }
            e(yo5Var, strI, str2, strI3, strI5, strI6, str3, strI4);
            return yo5Var;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final yo5 c(String str, Context context, gl5 gl5Var, ro5 ro5Var) {
        yo5 yo5Var = new yo5("");
        yo5Var.setErrorCode(7);
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("#SHA1AndPackage#");
            stringBuffer.append(tq5.i(context));
            String str2 = (String) ((List) gl5Var.b.get("gsid")).get(0);
            if (!TextUtils.isEmpty(str2)) {
                stringBuffer.append("#gsid#");
                stringBuffer.append(str2);
            }
            String str3 = gl5Var.c;
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("#csid#".concat(String.valueOf(str3)));
            }
        } catch (Throwable unused) {
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has(cl.i) || !jSONObject.has("info")) {
                ro5Var.p("#0702");
                StringBuilder sb = this.a;
                sb.append("json is error:");
                sb.append(str);
                sb.append(stringBuffer);
                sb.append("#0702");
            }
            String string = jSONObject.getString(cl.i);
            String string2 = jSONObject.getString("info");
            String string3 = jSONObject.getString("infocode");
            if ("0".equals(string)) {
                ro5Var.p("#0701");
                StringBuilder sb2 = this.a;
                sb2.append("auth fail:");
                sb2.append(string2);
                sb2.append(stringBuffer);
                sb2.append("#0701");
                dq5.r(gl5Var.d, string3, string2);
            }
        } catch (Throwable th) {
            ro5Var.p("#0703");
            StringBuilder sb3 = this.a;
            sb3.append("json exception error:");
            sb3.append(th.getMessage());
            sb3.append(stringBuffer);
            sb3.append("#0703");
            xp5.h(th, "parser", "paseAuthFailurJson");
        }
        yo5Var.setLocationDetail(this.a.toString());
        if (this.a.length() > 0) {
            StringBuilder sb4 = this.a;
            sb4.delete(0, sb4.length());
        }
        return yo5Var;
    }

    public final void d(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            this.b = new AMapLocationClientOption();
        } else {
            this.b = aMapLocationClientOption;
        }
    }

    public final void e(yo5 yo5Var, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str2)) {
            g(str, str2, sb);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(str4);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append(str5);
            sb.append(" ");
        }
        if (!TextUtils.isEmpty(str6)) {
            h(str7, str6, sb, yo5Var);
        }
        Bundle bundle = new Bundle();
        bundle.putString("citycode", yo5Var.getCityCode());
        bundle.putString("desc", sb.toString());
        bundle.putString("adcode", yo5Var.getAdCode());
        yo5Var.setExtras(bundle);
        yo5Var.H(sb.toString());
        String adCode = yo5Var.getAdCode();
        yo5Var.setAddress((adCode == null || adCode.trim().length() <= 0 || this.b.getGeoLanguage() == AMapLocationClientOption$GeoLanguage.EN) ? sb.toString() : sb.toString().replace(" ", ""));
    }

    public final void g(String str, String str2, StringBuilder sb) {
        if (this.b.getGeoLanguage() == AMapLocationClientOption$GeoLanguage.EN) {
            if (str2.equals(str)) {
                return;
            }
        } else if (str.contains("市") && str.equals(str2)) {
            return;
        }
        sb.append(str2);
        sb.append(" ");
    }

    public final void h(String str, String str2, StringBuilder sb, yo5 yo5Var) {
        String strConcat;
        if (TextUtils.isEmpty(str) || this.b.getGeoLanguage() == AMapLocationClientOption$GeoLanguage.EN) {
            sb.append("Near ".concat(String.valueOf(str2)));
            strConcat = "Near ".concat(String.valueOf(str2));
        } else {
            sb.append("靠近");
            sb.append(str2);
            sb.append(" ");
            strConcat = "在" + str2 + "附近";
        }
        yo5Var.setDescription(strConcat);
    }
}
