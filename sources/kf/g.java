package kf;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TaskCompletionSource f26265a;

    public g(TaskCompletionSource taskCompletionSource) {
        this.f26265a = taskCompletionSource;
    }

    @Override // kf.i
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // kf.i
    public final boolean b(lf.b bVar) {
        int i11 = bVar.f27687b;
        if (i11 != 3 && i11 != 4 && i11 != 5) {
            return false;
        }
        this.f26265a.trySetResult(bVar.f27686a);
        return true;
    }
}
