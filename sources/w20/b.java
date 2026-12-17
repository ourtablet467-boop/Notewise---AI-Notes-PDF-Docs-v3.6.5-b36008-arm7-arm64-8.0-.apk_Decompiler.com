package w20;

import java.util.HashMap;
import oa.na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends HashMap implements b10.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f43781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f43782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f43783d = 0;

    public b(long j11, int i11) {
        this.f43781b = j11;
        this.f43782c = i11;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object put(g10.d dVar, Object obj) {
        if (obj == null) {
            return null;
        }
        this.f43783d++;
        if (size() < this.f43781b || containsKey(dVar)) {
            return super.put(dVar, na.a(this.f43782c, obj));
        }
        return null;
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AttributesMap{data=");
        sb2.append(super.toString());
        sb2.append(", capacity=");
        sb2.append(this.f43781b);
        sb2.append(", totalAddedValues=");
        return k2.a.X(sb2, this.f43783d, '}');
    }
}
