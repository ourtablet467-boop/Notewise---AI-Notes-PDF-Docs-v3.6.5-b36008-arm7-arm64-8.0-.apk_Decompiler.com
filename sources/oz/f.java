package oz;

import com.google.common.util.concurrent.r0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f33669b;

    public /* synthetic */ f(r0 r0Var, int i11) {
        this.f33668a = i11;
        this.f33669b = r0Var;
    }

    public final void a(Object obj) {
        switch (this.f33668a) {
            case 0:
                this.f33669b.x(obj);
                break;
            default:
                this.f33669b.y((Throwable) obj);
                break;
        }
    }
}
