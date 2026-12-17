package oa;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class ra {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qa f32337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f32338b;

    public /* synthetic */ ra(pa paVar) {
        this.f32337a = (qa) paVar.f32302c;
        this.f32338b = (Integer) paVar.f32303d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ra)) {
            return false;
        }
        ra raVar = (ra) obj;
        return p9.e0.k(this.f32337a, raVar.f32337a) && p9.e0.k(this.f32338b, raVar.f32338b) && p9.e0.k(null, null) && p9.e0.k(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f32337a, this.f32338b, null, null});
    }
}
