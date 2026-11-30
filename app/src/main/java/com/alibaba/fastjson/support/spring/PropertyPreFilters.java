package com.alibaba.fastjson.support.spring;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PropertyPreFilters {
    private List<PropertyPreFilters$MySimplePropertyPreFilter> filters = new ArrayList();

    public PropertyPreFilters$MySimplePropertyPreFilter addFilter() {
        PropertyPreFilters$MySimplePropertyPreFilter propertyPreFilters$MySimplePropertyPreFilter = new PropertyPreFilters$MySimplePropertyPreFilter(this);
        this.filters.add(propertyPreFilters$MySimplePropertyPreFilter);
        return propertyPreFilters$MySimplePropertyPreFilter;
    }

    public List<PropertyPreFilters$MySimplePropertyPreFilter> getFilters() {
        return this.filters;
    }

    public void setFilters(List<PropertyPreFilters$MySimplePropertyPreFilter> list) {
        this.filters = list;
    }

    public PropertyPreFilters$MySimplePropertyPreFilter[] toFilters() {
        return (PropertyPreFilters$MySimplePropertyPreFilter[]) this.filters.toArray(new PropertyPreFilters$MySimplePropertyPreFilter[0]);
    }

    public PropertyPreFilters$MySimplePropertyPreFilter addFilter(String... strArr) {
        PropertyPreFilters$MySimplePropertyPreFilter propertyPreFilters$MySimplePropertyPreFilter = new PropertyPreFilters$MySimplePropertyPreFilter(this, strArr);
        this.filters.add(propertyPreFilters$MySimplePropertyPreFilter);
        return propertyPreFilters$MySimplePropertyPreFilter;
    }

    public PropertyPreFilters$MySimplePropertyPreFilter addFilter(Class<?> cls, String... strArr) {
        PropertyPreFilters$MySimplePropertyPreFilter propertyPreFilters$MySimplePropertyPreFilter = new PropertyPreFilters$MySimplePropertyPreFilter(this, cls, strArr);
        this.filters.add(propertyPreFilters$MySimplePropertyPreFilter);
        return propertyPreFilters$MySimplePropertyPreFilter;
    }
}
