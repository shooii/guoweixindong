package com.amap.api.services.poisearch;

import com.amap.api.col.s.j;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PoiSearch$Query implements Cloneable {
    private String a;
    private String b;
    private String c;
    private int d;
    private int e;
    private String f;
    private boolean g;
    private boolean h;
    private String i;
    private boolean j;
    private LatLonPoint k;
    private boolean l;
    private String m;

    public PoiSearch$Query(String str, String str2, String str3) {
        this.d = 1;
        this.e = 20;
        this.f = "zh-CN";
        this.g = false;
        this.h = false;
        this.j = true;
        this.l = true;
        this.m = "base";
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    private static String a() {
        return "";
    }

    public PoiSearch$Query clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "PoiSearch", "queryclone");
        }
        PoiSearch$Query poiSearch$Query = new PoiSearch$Query(this.a, this.b, this.c);
        poiSearch$Query.setPageNum(this.d);
        poiSearch$Query.setPageSize(this.e);
        poiSearch$Query.setQueryLanguage(this.f);
        poiSearch$Query.setCityLimit(this.g);
        poiSearch$Query.requireSubPois(this.h);
        poiSearch$Query.setBuilding(this.i);
        poiSearch$Query.setLocation(this.k);
        poiSearch$Query.setDistanceSort(this.j);
        poiSearch$Query.setSpecial(this.l);
        poiSearch$Query.setExtensions(this.m);
        return poiSearch$Query;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PoiSearch$Query poiSearch$Query = (PoiSearch$Query) obj;
        String str = this.b;
        String str2 = poiSearch$Query.b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        String str3 = this.c;
        String str4 = poiSearch$Query.c;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        String str5 = this.f;
        String str6 = poiSearch$Query.f;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        if (this.d != poiSearch$Query.d || this.e != poiSearch$Query.e) {
            return false;
        }
        String str7 = this.a;
        String str8 = poiSearch$Query.a;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        String str9 = this.i;
        String str10 = poiSearch$Query.i;
        if (str9 == null) {
            if (str10 != null) {
                return false;
            }
        } else if (!str9.equals(str10)) {
            return false;
        }
        if (this.g != poiSearch$Query.g || this.h != poiSearch$Query.h || this.l != poiSearch$Query.l) {
            return false;
        }
        String str11 = this.m;
        String str12 = poiSearch$Query.m;
        if (str11 == null) {
            if (str12 != null) {
                return false;
            }
        } else if (!str11.equals(str12)) {
            return false;
        }
        return true;
    }

    public String getBuilding() {
        return this.i;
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

    public String getExtensions() {
        return this.m;
    }

    public LatLonPoint getLocation() {
        return this.k;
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

    public int hashCode() {
        String str = this.b;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.c;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.g ? 1231 : 1237)) * 31) + (this.h ? 1231 : 1237)) * 31;
        String str3 = this.f;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.d) * 31) + this.e) * 31;
        String str4 = this.a;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public boolean isDistanceSort() {
        return this.j;
    }

    public boolean isRequireSubPois() {
        return this.h;
    }

    public boolean isSpecial() {
        return this.l;
    }

    public boolean queryEquals(PoiSearch$Query poiSearch$Query) {
        if (poiSearch$Query == null) {
            return false;
        }
        if (poiSearch$Query == this) {
            return true;
        }
        return PoiSearch.a(poiSearch$Query.a, this.a) && PoiSearch.a(poiSearch$Query.b, this.b) && PoiSearch.a(poiSearch$Query.f, this.f) && PoiSearch.a(poiSearch$Query.c, this.c) && PoiSearch.a(poiSearch$Query.m, this.m) && PoiSearch.a(poiSearch$Query.i, this.i) && poiSearch$Query.g == this.g && poiSearch$Query.e == this.e && poiSearch$Query.j == this.j && poiSearch$Query.l == this.l;
    }

    public void requireSubPois(boolean z) {
        this.h = z;
    }

    public void setBuilding(String str) {
        this.i = str;
    }

    public void setCityLimit(boolean z) {
        this.g = z;
    }

    public void setDistanceSort(boolean z) {
        this.j = z;
    }

    public void setExtensions(String str) {
        this.m = str;
    }

    public void setLocation(LatLonPoint latLonPoint) {
        this.k = latLonPoint;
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

    public void setSpecial(boolean z) {
        this.l = z;
    }

    public PoiSearch$Query(String str, String str2) {
        this(str, str2, null);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m10clone() throws CloneNotSupportedException {
        return clone();
    }
}
