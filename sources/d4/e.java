package d4;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f16415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f16416c;

    public /* synthetic */ e(boolean z5, boolean z11, boolean z12) {
        this.f16414a = z5;
        this.f16415b = z11;
        this.f16416c = z12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public t2.g a() {
        if (this.f16414a || !(this.f16415b || this.f16416c)) {
            return new t2.g(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }

    public boolean b() {
        if (this.f16416c || this.f16415b) {
            if (this.f16414a) {
                return true;
            }
        }
        return false;
    }
}
