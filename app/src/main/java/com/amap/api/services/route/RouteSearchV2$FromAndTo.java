package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable$Creator;
import com.amap.api.col.s.j;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearchV2$FromAndTo implements Parcelable, Cloneable {
    public static final Parcelable$Creator<RouteSearchV2$FromAndTo> CREATOR = new RouteSearchV2$FromAndTo$1();
    private LatLonPoint a;
    private LatLonPoint b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;

    public RouteSearchV2$FromAndTo(Parcel parcel) {
        this.a = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.b = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readString();
        this.f = parcel.readString();
    }

    public RouteSearchV2$FromAndTo clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            j.a(e, "RouteSearchV2", "FromAndToclone");
        }
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = new RouteSearchV2$FromAndTo(this.a, this.b);
        routeSearchV2$FromAndTo.setStartPoiID(this.c);
        routeSearchV2$FromAndTo.setDestinationPoiID(this.d);
        routeSearchV2$FromAndTo.setOriginType(this.e);
        routeSearchV2$FromAndTo.setDestinationType(this.f);
        return routeSearchV2$FromAndTo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RouteSearchV2$FromAndTo routeSearchV2$FromAndTo = (RouteSearchV2$FromAndTo) obj;
        String str = this.d;
        String str2 = routeSearchV2$FromAndTo.d;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        LatLonPoint latLonPoint = this.a;
        LatLonPoint latLonPoint2 = routeSearchV2$FromAndTo.a;
        if (latLonPoint == null) {
            if (latLonPoint2 != null) {
                return false;
            }
        } else if (!latLonPoint.equals(latLonPoint2)) {
            return false;
        }
        String str3 = this.c;
        String str4 = routeSearchV2$FromAndTo.c;
        if (str3 == null) {
            if (str4 != null) {
                return false;
            }
        } else if (!str3.equals(str4)) {
            return false;
        }
        LatLonPoint latLonPoint3 = this.b;
        LatLonPoint latLonPoint4 = routeSearchV2$FromAndTo.b;
        if (latLonPoint3 == null) {
            if (latLonPoint4 != null) {
                return false;
            }
        } else if (!latLonPoint3.equals(latLonPoint4)) {
            return false;
        }
        String str5 = this.e;
        String str6 = routeSearchV2$FromAndTo.e;
        if (str5 == null) {
            if (str6 != null) {
                return false;
            }
        } else if (!str5.equals(str6)) {
            return false;
        }
        String str7 = this.f;
        String str8 = routeSearchV2$FromAndTo.f;
        if (str7 == null) {
            if (str8 != null) {
                return false;
            }
        } else if (!str7.equals(str8)) {
            return false;
        }
        return true;
    }

    public String getDestinationPoiID() {
        return this.d;
    }

    public String getDestinationType() {
        return this.f;
    }

    public LatLonPoint getFrom() {
        return this.a;
    }

    public String getOriginType() {
        return this.e;
    }

    public String getPlateNumber() {
        return this.g;
    }

    public String getStartPoiID() {
        return this.c;
    }

    public LatLonPoint getTo() {
        return this.b;
    }

    public int hashCode() {
        String str = this.d;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        LatLonPoint latLonPoint = this.a;
        int iHashCode2 = (iHashCode + (latLonPoint == null ? 0 : latLonPoint.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        LatLonPoint latLonPoint2 = this.b;
        int iHashCode4 = (iHashCode3 + (latLonPoint2 == null ? 0 : latLonPoint2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public void setDestinationPoiID(String str) {
        this.d = str;
    }

    public void setDestinationType(String str) {
        this.f = str;
    }

    public void setOriginType(String str) {
        this.e = str;
    }

    public void setPlateNumber(String str) {
        this.g = str;
    }

    public void setStartPoiID(String str) {
        this.c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeString(this.e);
        parcel.writeString(this.f);
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m24clone() throws CloneNotSupportedException {
        return clone();
    }

    public RouteSearchV2$FromAndTo(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        this.a = latLonPoint;
        this.b = latLonPoint2;
    }

    public RouteSearchV2$FromAndTo() {
    }
}
