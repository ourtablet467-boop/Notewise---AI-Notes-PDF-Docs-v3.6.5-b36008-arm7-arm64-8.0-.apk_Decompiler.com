package y3;

import java.util.ArrayList;
import k2.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f45928a;

    public b(ArrayList arrayList) {
        this.f45928a = arrayList;
        boolean z5 = false;
        if (!arrayList.isEmpty()) {
            long j11 = ((a) arrayList.get(0)).f45926b;
            for (int i11 = 1; i11 < arrayList.size(); i11++) {
                if (((a) arrayList.get(i11)).f45925a < j11) {
                    z5 = true;
                    break;
                }
                j11 = ((a) arrayList.get(i11)).f45926b;
            }
        }
        tc.b.e(!z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        return this.f45928a.equals(((b) obj).f45928a);
    }

    public final int hashCode() {
        return this.f45928a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f45928a;
    }
}
