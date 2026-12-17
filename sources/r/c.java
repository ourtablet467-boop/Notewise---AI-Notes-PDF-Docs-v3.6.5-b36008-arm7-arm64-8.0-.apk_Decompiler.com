package r;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f37205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f37206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f37207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f37208e;

    public c(Object obj, Object obj2) {
        this.f37205b = obj;
        this.f37206c = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f37205b.equals(cVar.f37205b) && this.f37206c.equals(cVar.f37206c);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f37205b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f37206c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f37205b.hashCode() ^ this.f37206c.hashCode();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f37205b + "=" + this.f37206c;
    }
}
