package df;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final jm.c f16932a;

    public l(jm.c cVar) {
        this.f16932a = cVar;
    }

    public final h a() {
        jm.c cVar = this.f16932a;
        return new h((Context) ((j) cVar.f25135c).f16929b, (String) ((j) cVar.f25136d).get(), (c) ((ef.c) cVar.f25137e).get(), (Executor) ((j) cVar.f25138f).f16929b, (Executor) ((j) cVar.f25139g).f16929b);
    }
}
