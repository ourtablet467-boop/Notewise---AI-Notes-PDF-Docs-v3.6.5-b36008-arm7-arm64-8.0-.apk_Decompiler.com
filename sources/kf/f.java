package kf;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f26263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f26264b;

    public f(j jVar, TaskCompletionSource taskCompletionSource) {
        this.f26263a = jVar;
        this.f26264b = taskCompletionSource;
    }

    @Override // kf.i
    public final boolean a(Exception exc) {
        this.f26264b.trySetException(exc);
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // kf.i
    public final boolean b(lf.b bVar) {
        if (bVar.f27687b != 4 || this.f26263a.a(bVar)) {
            return false;
        }
        String str = bVar.f27688c;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        long j11 = bVar.f27690e;
        long j12 = bVar.f27691f;
        byte b11 = (byte) (((byte) 1) | 2);
        if (b11 == 3) {
            this.f26264b.setResult(new a(j11, j12, str));
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b11 & 1) == 0) {
            sb2.append(" tokenExpirationTimestamp");
        }
        if ((b11 & 2) == 0) {
            sb2.append(" tokenCreationTimestamp");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
