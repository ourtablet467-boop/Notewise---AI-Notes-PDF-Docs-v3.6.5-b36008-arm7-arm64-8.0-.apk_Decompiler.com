package mq;

import java.util.concurrent.Callable;
import vo.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Callable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29328c;

    public /* synthetic */ f(String str, int i11) {
        this.f29327b = i11;
        this.f29328c = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f29327b) {
            case 0:
                return this.f29328c;
            case 1:
                return this.f29328c.toLowerCase();
            case 2:
                return this.f29328c.toLowerCase();
            default:
                i.n(this.f29328c);
                return null;
        }
    }
}
