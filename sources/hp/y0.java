package hp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y0 implements tc.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Boolean f22474c;

    public /* synthetic */ y0(int i11, Boolean bool) {
        this.f22473b = i11;
        this.f22474c = bool;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // tc.k, java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f22473b) {
            case 0:
                return this.f22474c;
            default:
                return Boolean.valueOf(Boolean.TRUE.equals(this.f22474c));
        }
    }
}
