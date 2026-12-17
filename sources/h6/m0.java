package h6;

import androidx.work.Worker;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m0 implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Worker f22113c;

    public /* synthetic */ m0(Worker worker, int i11) {
        this.f22112b = i11;
        this.f22113c = worker;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f22112b) {
            case 0:
                return this.f22113c.a();
            default:
                this.f22113c.getClass();
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
        }
    }
}
