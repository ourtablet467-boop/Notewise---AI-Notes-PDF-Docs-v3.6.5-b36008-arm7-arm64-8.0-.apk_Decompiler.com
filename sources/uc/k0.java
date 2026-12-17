package uc;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends t3 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bt.p f41232b;

    public k0(bt.p pVar) {
        this.f41232b = pVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f41232b.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k0) {
            return this.f41232b.equals(((k0) obj).f41232b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41232b.hashCode();
    }

    public final String toString() {
        return this.f41232b.toString();
    }
}
