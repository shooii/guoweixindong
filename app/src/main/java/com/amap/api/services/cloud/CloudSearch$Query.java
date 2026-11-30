package com.amap.api.services.cloud;

import com.amap.api.col.s.ad;
import com.amap.api.col.s.j;
import com.amap.api.services.core.AMapException;
import defpackage.zi5;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CloudSearch$Query implements Cloneable {
    private String a;
    private String d;
    private CloudSearch$SearchBound e;
    private CloudSearch$Sortingrules f;
    private int b = 1;
    private int c = 20;
    private ArrayList<ad> g = new ArrayList<>();
    private List<String> h = new ArrayList();

    public CloudSearch$Query(String str, String str2, CloudSearch$SearchBound cloudSearch$SearchBound) throws AMapException {
        if (j.a(str) || cloudSearch$SearchBound == null) {
            zi5.a("无效的参数 - IllegalArgumentException");
            throw null;
        }
        this.d = str;
        this.a = str2;
        this.e = cloudSearch$SearchBound;
    }

    private ArrayList<ad> a() {
        if (this.g == null) {
            return null;
        }
        ArrayList<ad> arrayList = new ArrayList<>();
        arrayList.addAll(this.g);
        return arrayList;
    }

    private ArrayList<String> b() {
        if (this.h == null) {
            return null;
        }
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.addAll(this.h);
        return arrayList;
    }

    public void addFilterNum(String str, String str2, String str3) {
        this.g.add(new ad(str, str2, str3));
    }

    public void addFilterString(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        this.h.add(str.concat(str2));
    }

    public CloudSearch$Query clone() {
        CloudSearch$Query cloudSearch$Query;
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        CloudSearch$Query cloudSearch$Query2 = null;
        try {
            cloudSearch$Query = new CloudSearch$Query(this.d, this.a, this.e);
            try {
                cloudSearch$Query.setPageNum(this.b);
                cloudSearch$Query.setPageSize(this.c);
                cloudSearch$Query.setSortingrules(getSortingrules());
                cloudSearch$Query.g = a();
                cloudSearch$Query.h = b();
            } catch (AMapException e2) {
                e = e2;
                cloudSearch$Query2 = cloudSearch$Query;
                e.printStackTrace();
                cloudSearch$Query = cloudSearch$Query2;
            }
        } catch (AMapException e3) {
            e = e3;
        }
        return cloudSearch$Query == null ? new CloudSearch$Query() : cloudSearch$Query;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof CloudSearch$Query)) {
            if (obj == this) {
                return true;
            }
            CloudSearch$Query cloudSearch$Query = (CloudSearch$Query) obj;
            if (queryEquals(cloudSearch$Query) && cloudSearch$Query.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public CloudSearch$SearchBound getBound() {
        return this.e;
    }

    public String getFilterNumString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            int size = this.g.size();
            for (int i = 0; i < size; i++) {
                ad adVar = this.g.get(i);
                stringBuffer.append(adVar.a());
                stringBuffer.append(">=");
                stringBuffer.append(adVar.b());
                stringBuffer.append("&&");
                stringBuffer.append(adVar.a());
                stringBuffer.append("<=");
                stringBuffer.append(adVar.c());
                if (i != size - 1) {
                    stringBuffer.append("&&");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return stringBuffer.toString();
    }

    public String getFilterString() {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            int size = this.h.size();
            for (int i = 0; i < size; i++) {
                stringBuffer.append(this.h.get(i));
                if (i != size - 1) {
                    stringBuffer.append("&&");
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return stringBuffer.toString();
    }

    public int getPageNum() {
        return this.b;
    }

    public int getPageSize() {
        return this.c;
    }

    public String getQueryString() {
        return this.a;
    }

    public CloudSearch$Sortingrules getSortingrules() {
        return this.f;
    }

    public String getTableID() {
        return this.d;
    }

    public int hashCode() {
        ArrayList<ad> arrayList = this.g;
        int iHashCode = ((arrayList == null ? 0 : arrayList.hashCode()) + 31) * 31;
        List<String> list = this.h;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        CloudSearch$SearchBound cloudSearch$SearchBound = this.e;
        int iHashCode3 = (((((iHashCode2 + (cloudSearch$SearchBound == null ? 0 : cloudSearch$SearchBound.hashCode())) * 31) + this.b) * 31) + this.c) * 31;
        String str = this.a;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        CloudSearch$Sortingrules cloudSearch$Sortingrules = this.f;
        int iHashCode5 = (iHashCode4 + (cloudSearch$Sortingrules == null ? 0 : cloudSearch$Sortingrules.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public boolean queryEquals(CloudSearch$Query cloudSearch$Query) {
        if (cloudSearch$Query == null) {
            return false;
        }
        if (cloudSearch$Query == this) {
            return true;
        }
        return CloudSearch.a(cloudSearch$Query.a, this.a) && CloudSearch.a(cloudSearch$Query.getTableID(), getTableID()) && CloudSearch.a(cloudSearch$Query.getFilterString(), getFilterString()) && CloudSearch.a(cloudSearch$Query.getFilterNumString(), getFilterNumString()) && cloudSearch$Query.c == this.c && a(cloudSearch$Query.getBound(), getBound()) && a(cloudSearch$Query.getSortingrules(), getSortingrules());
    }

    public void setBound(CloudSearch$SearchBound cloudSearch$SearchBound) {
        this.e = cloudSearch$SearchBound;
    }

    public void setPageNum(int i) {
        this.b = i;
    }

    public void setPageSize(int i) {
        if (i <= 0) {
            this.c = 20;
        } else if (i > 100) {
            this.c = 100;
        } else {
            this.c = i;
        }
    }

    public void setSortingrules(CloudSearch$Sortingrules cloudSearch$Sortingrules) {
        this.f = cloudSearch$Sortingrules;
    }

    public void setTableID(String str) {
        this.d = str;
    }

    private static boolean a(CloudSearch$SearchBound cloudSearch$SearchBound, CloudSearch$SearchBound cloudSearch$SearchBound2) {
        if (cloudSearch$SearchBound == null && cloudSearch$SearchBound2 == null) {
            return true;
        }
        if (cloudSearch$SearchBound == null || cloudSearch$SearchBound2 == null) {
            return false;
        }
        return cloudSearch$SearchBound.equals(cloudSearch$SearchBound2);
    }

    private static boolean a(CloudSearch$Sortingrules cloudSearch$Sortingrules, CloudSearch$Sortingrules cloudSearch$Sortingrules2) {
        if (cloudSearch$Sortingrules == null && cloudSearch$Sortingrules2 == null) {
            return true;
        }
        if (cloudSearch$Sortingrules == null || cloudSearch$Sortingrules2 == null) {
            return false;
        }
        return cloudSearch$Sortingrules.equals(cloudSearch$Sortingrules2);
    }

    private CloudSearch$Query() {
    }

    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m7clone() throws CloneNotSupportedException {
        return clone();
    }
}
