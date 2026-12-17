package q40;

import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements Map.Entry, KMutableMap.Entry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f36480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36482d;

    public e(f map, int i11) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.f36480b = map;
        this.f36481c = i11;
        this.f36482d = map.f36491i;
    }

    public final void a() {
        if (this.f36480b.f36491i != this.f36482d) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Intrinsics.areEqual(entry.getKey(), getKey()) && Intrinsics.areEqual(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.f36480b.f36484b[this.f36481c];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.f36480b.f36485c;
        Intrinsics.checkNotNull(objArr);
        return objArr[this.f36481c];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        f fVar = this.f36480b;
        fVar.d();
        Object[] objArr = fVar.f36485c;
        if (objArr == null) {
            int length = fVar.f36484b.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            fVar.f36485c = objArr;
        }
        int i11 = this.f36481c;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getKey());
        sb2.append('=');
        sb2.append(getValue());
        return sb2.toString();
    }
}
