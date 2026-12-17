package kj;

import com.huawei.hms.network.embedded.c4;
import kotlin.jvm.internal.Intrinsics;
import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {
    private final String entry;
    private final c level;

    public d(c level, String entry) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.level = level;
        this.entry = entry;
    }

    public static /* synthetic */ d copy$default(d dVar, c cVar, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cVar = dVar.level;
        }
        if ((i11 & 2) != 0) {
            str = dVar.entry;
        }
        return dVar.copy(cVar, str);
    }

    public final c component1() {
        return this.level;
    }

    public final String component2() {
        return this.entry;
    }

    public final d copy(c level, String entry) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(entry, "entry");
        return new d(level, entry);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.level == dVar.level && Intrinsics.areEqual(this.entry, dVar.entry)) {
            return true;
        }
        return false;
    }

    public final String getEntry() {
        return this.entry;
    }

    public final c getLevel() {
        return this.level;
    }

    public int hashCode() {
        return this.entry.hashCode() + (this.level.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OneSignalLogEvent(level=");
        sb2.append(this.level);
        sb2.append(", entry=");
        return q.k(sb2, this.entry, c4.f11940l);
    }
}
