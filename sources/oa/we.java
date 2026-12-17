package oa;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class we {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f32438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f32439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f32440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f32441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Boolean f32442e;

    public /* synthetic */ we(lo.o oVar) {
        this.f32438a = (Boolean) oVar.f27996b;
        this.f32439b = (Boolean) oVar.f27998d;
        this.f32440c = (Boolean) oVar.f27999e;
        this.f32441d = (Boolean) oVar.f28000f;
        this.f32442e = (Boolean) oVar.f27997c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof we)) {
            return false;
        }
        we weVar = (we) obj;
        return p9.e0.k(this.f32438a, weVar.f32438a) && p9.e0.k(this.f32439b, weVar.f32439b) && p9.e0.k(this.f32440c, weVar.f32440c) && p9.e0.k(this.f32441d, weVar.f32441d) && p9.e0.k(this.f32442e, weVar.f32442e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f32438a, this.f32439b, this.f32440c, this.f32441d, this.f32442e});
    }
}
