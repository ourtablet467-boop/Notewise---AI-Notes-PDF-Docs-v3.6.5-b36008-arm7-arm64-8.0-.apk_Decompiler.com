package gf;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f20482c = new a(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f20483d = new a(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f20484e = new a(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20485b;

    public /* synthetic */ a(int i11) {
        this.f20485b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f20485b) {
            case 0:
                runnable.run();
                break;
            case 1:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
