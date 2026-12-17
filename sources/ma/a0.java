package ma;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends b0 implements Iterable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f28673b = new ArrayList();

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof a0) && ((a0) obj).f28673b.equals(this.f28673b);
        }
        return true;
    }

    public final int hashCode() {
        return this.f28673b.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f28673b.iterator();
    }
}
