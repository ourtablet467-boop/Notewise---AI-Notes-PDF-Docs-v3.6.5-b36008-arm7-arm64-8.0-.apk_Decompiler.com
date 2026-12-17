package m9;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ i f28649c = new i(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ i f28650d = new i(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28651b;

    public /* synthetic */ i(int i11) {
        this.f28651b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f28651b) {
            case 0:
                runnable.run();
                break;
            default:
                runnable.run();
                break;
        }
    }
}
