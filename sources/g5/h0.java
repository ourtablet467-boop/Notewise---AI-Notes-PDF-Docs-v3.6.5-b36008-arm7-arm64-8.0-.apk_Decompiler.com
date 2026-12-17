package g5;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f20037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f20038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20040d = 0;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public t2.i a() {
        if (this.f20037a || !(this.f20038b || this.f20039c)) {
            return new t2.i(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
    }
}
