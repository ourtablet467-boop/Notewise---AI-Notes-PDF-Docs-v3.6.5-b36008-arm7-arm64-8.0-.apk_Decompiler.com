package w;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f43680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f43681c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f43683e;

    public c(e eVar) {
        this.f43683e = eVar;
        this.f43680b = eVar.f43706d - 1;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f43682d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i11 = this.f43681c;
            e eVar = this.f43683e;
            if (Intrinsics.areEqual(key, eVar.g(i11)) && Intrinsics.areEqual(entry.getValue(), eVar.k(this.f43681c))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f43682d) {
            return this.f43683e.g(this.f43681c);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f43682d) {
            return this.f43683e.k(this.f43681c);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43681c < this.f43680b;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f43682d) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i11 = this.f43681c;
        e eVar = this.f43683e;
        Object objG = eVar.g(i11);
        Object objK = eVar.k(this.f43681c);
        int iHashCode = 0;
        int iHashCode2 = objG == null ? 0 : objG.hashCode();
        if (objK != null) {
            iHashCode = objK.hashCode();
        }
        return iHashCode2 ^ iHashCode;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f43681c++;
        this.f43682d = true;
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f43682d) {
            throw new IllegalStateException();
        }
        this.f43683e.i(this.f43681c);
        this.f43681c--;
        this.f43680b--;
        this.f43682d = false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f43682d) {
            return this.f43683e.j(this.f43681c, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
