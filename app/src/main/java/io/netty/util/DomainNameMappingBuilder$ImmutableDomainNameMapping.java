package io.netty.util;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DomainNameMappingBuilder$ImmutableDomainNameMapping<V> extends DomainNameMapping<V> {
    private static final int REPR_CONST_PART_LENGTH = 46;
    private static final String REPR_HEADER = "ImmutableDomainNameMapping(default: ";
    private static final String REPR_MAP_CLOSING = "})";
    private static final String REPR_MAP_OPENING = ", map: {";
    private final String[] domainNamePatterns;
    private final Map<String, V> map;
    private final V[] values;

    private DomainNameMappingBuilder$ImmutableDomainNameMapping(V v, Map<String, V> map) {
        super((Map) null, v);
        Set<Map$Entry<String, V>> setEntrySet = map.entrySet();
        int size = setEntrySet.size();
        this.domainNamePatterns = new String[size];
        this.values = (V[]) new Object[size];
        LinkedHashMap linkedHashMap = new LinkedHashMap(map.size());
        int i = 0;
        for (Map$Entry<String, V> map$Entry : setEntrySet) {
            String strNormalizeHostname = DomainNameMapping.normalizeHostname(map$Entry.getKey());
            V value = map$Entry.getValue();
            this.domainNamePatterns[i] = strNormalizeHostname;
            this.values[i] = value;
            linkedHashMap.put(strNormalizeHostname, value);
            i++;
        }
        this.map = Collections.unmodifiableMap(linkedHashMap);
    }

    private StringBuilder appendMapping(StringBuilder sb, int i) {
        return appendMapping(sb, this.domainNamePatterns[i], this.values[i].toString());
    }

    private static int estimateBufferSize(int i, int i2, int i3) {
        return REPR_CONST_PART_LENGTH + i + ((int) (((double) (i3 * i2)) * 1.1d));
    }

    @Override // io.netty.util.DomainNameMapping
    @Deprecated
    public DomainNameMapping<V> add(String str, V v) {
        throw new UnsupportedOperationException("Immutable DomainNameMapping does not support modification after initial creation");
    }

    @Override // io.netty.util.DomainNameMapping
    public Map<String, V> asMap() {
        return this.map;
    }

    @Override // io.netty.util.DomainNameMapping
    /* JADX INFO: renamed from: map, reason: avoid collision after fix types in other method */
    public V map2(String str) {
        if (str != null) {
            String strNormalizeHostname = DomainNameMapping.normalizeHostname(str);
            int length = this.domainNamePatterns.length;
            for (int i = 0; i < length; i++) {
                if (DomainNameMapping.matches(this.domainNamePatterns[i], strNormalizeHostname)) {
                    return this.values[i];
                }
            }
        }
        return this.defaultValue;
    }

    @Override // io.netty.util.DomainNameMapping
    public String toString() {
        String string = this.defaultValue.toString();
        String[] strArr = this.domainNamePatterns;
        int length = strArr.length;
        if (length == 0) {
            return REPR_HEADER + string + ", map: {})";
        }
        String str = strArr[0];
        String string2 = this.values[0].toString();
        StringBuilder sb = new StringBuilder(estimateBufferSize(string.length(), length, str.length() + string2.length() + 3));
        sb.append(REPR_HEADER);
        sb.append(string);
        sb.append(REPR_MAP_OPENING);
        appendMapping(sb, str, string2);
        for (int i = 1; i < length; i++) {
            sb.append(", ");
            appendMapping(sb, i);
        }
        sb.append(REPR_MAP_CLOSING);
        return sb.toString();
    }

    private static StringBuilder appendMapping(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append('=');
        sb.append(str2);
        return sb;
    }

    @Override // io.netty.util.DomainNameMapping, io.netty.util.Mapping
    public /* bridge */ /* synthetic */ Object map(String str) {
        return map2(str);
    }

    public /* synthetic */ DomainNameMappingBuilder$ImmutableDomainNameMapping(Object obj, Map map, DomainNameMappingBuilder$1 domainNameMappingBuilder$1) {
        this(obj, map);
    }
}
