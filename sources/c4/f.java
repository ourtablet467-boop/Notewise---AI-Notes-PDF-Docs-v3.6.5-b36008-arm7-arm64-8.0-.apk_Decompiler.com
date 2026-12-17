package c4;

import es.wMBu.UeRcSHE;
import java.util.Objects;
import k2.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f4060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f4061c;

    public f(float f10, e eVar, e eVar2) {
        this.f4059a = f10;
        this.f4060b = eVar;
        this.f4061c = eVar2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f4059a, fVar.f4059a) == 0 && Objects.equals(this.f4060b, fVar.f4060b) && Objects.equals(this.f4061c, fVar.f4061c);
    }

    public final int hashCode() {
        int iHashCode = Float.hashCode(this.f4059a) * 31;
        e eVar = this.f4060b;
        int iHashCode2 = (iHashCode + (eVar != null ? eVar.hashCode() : 0)) * 31;
        e eVar2 = this.f4061c;
        return iHashCode2 + (eVar2 != null ? eVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ReplayGain Xing/Info: peak=" + this.f4059a + ", field 1=" + this.f4060b + UeRcSHE.EnA + this.f4061c;
    }
}
