package com.amap.api.services.poisearch;

import com.amap.api.col.s.j;
import com.amap.api.services.core.LatLonPoint;
import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PoiSearchV2$Query implements Cloneable {
    private String a;
    private String b;
    private String c;
    private int d;
    private int e;
    private String f;
    private boolean g;
    private String h;
    private boolean i;
    private LatLonPoint j;
    private boolean k;
    private PoiSearchV2$ShowFields l;

    public PoiSearchV2$Query(String str, String str2, String str3) {
        this.d = 1;
        this.e = 20;
        this.f = "zh-CN";
        this.g = false;
        this.i = true;
        this.k = true;
        this.l = new PoiSearchV2$ShowFields();
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    private static String a() {
        return "";
    }

    public PoiSearchV2$Query clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "PoiSearch", "queryclone");
        }
        PoiSearchV2$Query poiSearchV2$Query = new PoiSearchV2$Query(this.a, this.b, this.c);
        poiSearchV2$Query.setPageNum(this.d);
        poiSearchV2$Query.setPageSize(this.e);
        poiSearchV2$Query.setQueryLanguage(this.f);
        poiSearchV2$Query.setCityLimit(this.g);
        poiSearchV2$Query.setBuilding(this.h);
        poiSearchV2$Query.setLocation(this.j);
        poiSearchV2$Query.setDistanceSort(this.i);
        poiSearchV2$Query.setSpecial(this.k);
        poiSearchV2$Query.setShowFields(new PoiSearchV2$ShowFields(this.l.value));
        return poiSearchV2$Query;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PoiSearchV2$Query poiSearchV2$Query = (PoiSearchV2$Query) obj;
        String str = this.b;
        String str2 = poiSearchV2$Query.b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.c;
        String str4 = poiSearchV2$Query.c;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.f;
        String str6 = poiSearchV2$Query.f;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.d != poiSearchV2$Query.d || this.e != poiSearchV2$Query.e) {
            return false;
        }
        String str7 = this.a;
        String str8 = poiSearchV2$Query.a;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        String str9 = this.h;
        String str10 = poiSearchV2$Query.h;
        if (str9 == null) {
            if (str10 != null) {
                return false;
            }
        } else if (!str9.equals(str10)) {
            return false;
        }
        if (this.g != poiSearchV2$Query.g || this.k != poiSearchV2$Query.k) {
            return false;
        }
        int i = this.l.value;
        return true;
    }

    public String getBuilding() {
        return this.h;
    }

    public String getCategory() {
        String str = this.b;
        return (str == null || str.equals("00") || this.b.equals("00|")) ? a() : this.b;
    }

    public String getCity() {
        return this.c;
    }

    public boolean getCityLimit() {
        return this.g;
    }

    public LatLonPoint getLocation() {
        return this.j;
    }

    public int getPageNum() {
        return this.d;
    }

    public int getPageSize() {
        return this.e;
    }

    public String getQueryLanguage() {
        return this.f;
    }

    public String getQueryString() {
        return this.a;
    }

    public PoiSearchV2$ShowFields getShowFields() {
        return this.l;
    }

    public int hashCode() {
        String str = this.b;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.c;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.g ? 1231 : 1237)) * 31;
        String str3 = this.f;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.d) * 31) + this.e) * 31;
        String str4 = this.a;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + (this.l.value % DataUtil.SIZE_1K);
    }

    public boolean isDistanceSort() {
        return this.i;
    }

    public boolean isSpecial() {
        return this.k;
    }

    public boolean queryEquals(PoiSearchV2$Query poiSearchV2$Query) {
        if (poiSearchV2$Query == null) {
            return false;
        }
        if (poiSearchV2$Query == this) {
            return true;
        }
        return PoiSearchV2.a(poiSearchV2$Query.a, this.a) && PoiSearchV2.a(poiSearchV2$Query.b, this.b) && PoiSearchV2.a(poiSearchV2$Query.f, this.f) && PoiSearchV2.a(poiSearchV2$Query.c, this.c) && PoiSearchV2.a(poiSearchV2$Query.h, this.h) && poiSearchV2$Query.g == this.g && poiSearchV2$Query.e == this.e && poiSearchV2$Query.i == this.i && poiSearchV2$Query.k == this.k && poiSearchV2$Query.l.value == this.l.value;
    }

    public void setBuilding(String str) {
        this.h = str;
    }

    public void setCityLimit(boolean z) {
        this.g = z;
    }

    public void setDistanceSort(boolean z) {
        this.i = z;
    }

    public void setLocation(LatLonPoint latLonPoint) {
        this.j = latLonPoint;
    }

    public void setPageNum(int i) {
        if (i <= 0) {
            i = 1;
        }
        this.d = i;
    }

    public void setPageSize(int i) {
        if (i <= 0) {
            this.e = 20;
        } else if (i > 30) {
            this.e = 30;
        } else {
            this.e = i;
        }
    }

    public void setQueryLanguage(String str) {
        if ("en".equals(str)) {
            this.f = "en";
        } else {
            this.f = "zh-CN";
        }
    }

    public void setShowFields(PoiSearchV2$ShowFields poiSearchV2$ShowFields) {
        if (poiSearchV2$ShowFields == null) {
            this.l = new PoiSearchV2$ShowFields();
        } else {
            this.l = poiSearchV2$ShowFields;
        }
    }

    public void setSpecial(boolean z) {
        this.k = z;
    }

    public PoiSearchV2$Query(String str, String str2) {
        this(str, str2, null);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m12clone() throws CloneNotSupportedException {
        return clone();
    }
}
