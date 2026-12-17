package ff;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f19251b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(String str, ArrayList arrayList) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f19250a = str;
        this.f19251b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f19250a.equals(aVar.f19250a) && this.f19251b.equals(aVar.f19251b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.f19250a.hashCode() ^ 1000003) * 1000003) ^ this.f19251b.hashCode();
    }

    public final String toString() {
        return "HeartBeatResult{userAgent=" + this.f19250a + ", usedDates=" + this.f19251b + "}";
    }
}
