package pa;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class hb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final gb f34750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f34751b;

    public /* synthetic */ hb(oa.pa paVar) {
        this.f34750a = (gb) paVar.f32302c;
        this.f34751b = (Integer) paVar.f32303d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hb)) {
            return false;
        }
        hb hbVar = (hb) obj;
        return p9.e0.k(this.f34750a, hbVar.f34750a) && p9.e0.k(this.f34751b, hbVar.f34751b) && p9.e0.k(null, null) && p9.e0.k(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34750a, this.f34751b, null, null});
    }
}
