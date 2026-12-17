package m10;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28263a;

    public a(Object obj, b bVar) {
        super(obj, bVar);
        this.f28263a = System.identityHashCode(obj);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).get() == get();
        }
        return obj.equals(this);
    }

    public final int hashCode() {
        return this.f28263a;
    }

    public final String toString() {
        return String.valueOf(get());
    }
}
