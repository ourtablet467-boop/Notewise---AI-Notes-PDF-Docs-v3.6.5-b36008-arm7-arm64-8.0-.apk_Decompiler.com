package k8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25961a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k8.e
    public final boolean a(x0 x0Var) {
        switch (this.f25961a) {
            case 0:
                return !(x0Var instanceof v0) || ((v0) x0Var).getChildren().size() == 0;
            case 1:
                return x0Var.f26158b == null;
            default:
                return false;
        }
    }

    public final String toString() {
        switch (this.f25961a) {
            case 0:
                return "empty";
            case 1:
                return "root";
            default:
                return "target";
        }
    }
}
