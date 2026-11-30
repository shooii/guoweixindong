package com.alibaba.fastjson.support.spring;

import com.alibaba.fastjson.serializer.SimplePropertyPreFilter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PropertyPreFilters$MySimplePropertyPreFilter extends SimplePropertyPreFilter {
    final /* synthetic */ PropertyPreFilters this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyPreFilters$MySimplePropertyPreFilter(PropertyPreFilters propertyPreFilters) {
        super(new String[0]);
        this.this$0 = propertyPreFilters;
    }

    public PropertyPreFilters$MySimplePropertyPreFilter addExcludes(String... strArr) {
        for (String str : strArr) {
            getExcludes().add(str);
        }
        return this;
    }

    public PropertyPreFilters$MySimplePropertyPreFilter addIncludes(String... strArr) {
        for (String str : strArr) {
            getIncludes().add(str);
        }
        return this;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyPreFilters$MySimplePropertyPreFilter(PropertyPreFilters propertyPreFilters, String... strArr) {
        super(strArr);
        this.this$0 = propertyPreFilters;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyPreFilters$MySimplePropertyPreFilter(PropertyPreFilters propertyPreFilters, Class<?> cls, String... strArr) {
        super(cls, strArr);
        this.this$0 = propertyPreFilters;
    }
}
