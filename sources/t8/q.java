package t8;

import android.content.Context;
import com.google.android.gms.internal.mlkit_vision_digital_ink.qw;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import lo.h0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile w10.d f40170e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c9.a f40171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c9.a f40172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y8.c f40173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final qw f40174d;

    public q(c9.a aVar, c9.a aVar2, y8.c cVar, qw qwVar, h0 h0Var) {
        this.f40171a = aVar;
        this.f40172b = aVar2;
        this.f40173c = cVar;
        this.f40174d = qwVar;
        ((Executor) h0Var.f27938d).execute(new t2.c(h0Var, 25));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static q a() {
        w10.d dVar = f40170e;
        if (dVar != null) {
            return (q) ((n40.a) dVar.f43769h).get();
        }
        throw new IllegalStateException("Not initialized!");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void b(Context context) {
        if (f40170e == null) {
            synchronized (q.class) {
                try {
                    if (f40170e == null) {
                        n1.m mVar = new n1.m();
                        context.getClass();
                        mVar.f29599c = context;
                        f40170e = mVar.e();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final o c(j jVar) {
        byte[] bytes;
        Set setUnmodifiableSet = jVar != null ? Collections.unmodifiableSet(r8.a.f37965d) : Collections.singleton(new q8.c("proto"));
        ko.n nVarA = i.a();
        jVar.getClass();
        nVarA.f26606c = "cct";
        r8.a aVar = (r8.a) jVar;
        String str = aVar.f37968a;
        String str2 = aVar.f37969b;
        if (str2 == null && str == null) {
            bytes = null;
        } else {
            if (str2 == null) {
                str2 = "";
            }
            bytes = k2.a.W("1$", str, "\\", str2).getBytes(Charset.forName("UTF-8"));
        }
        nVarA.f26607d = bytes;
        return new o(setUnmodifiableSet, nVarA.c(), this);
    }
}
