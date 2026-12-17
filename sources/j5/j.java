package j5;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import na.qc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements p5.a, y50.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p5.a f24760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y50.c f24761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t40.i f24762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f24763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f24764f;

    public j(p5.a delegate) {
        y50.c lock = new y50.c();
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.f24760b = delegate;
        this.f24761c = lock;
        this.f24764f = new i(this);
    }

    @Override // p5.a
    public final boolean M() {
        return this.f24760b.M();
    }

    @Override // p5.a
    public final p5.c P0(String sql) {
        Intrinsics.checkNotNullParameter(sql, "sql");
        i iVar = this.f24764f;
        if (iVar == null) {
            return this.f24760b.P0(sql);
        }
        Object objC = iVar.c(sql);
        Intrinsics.checkNotNull(objC);
        return new h((p5.c) objC);
    }

    @Override // y50.a
    public final void b(Object obj) {
        this.f24761c.b(null);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        i iVar = this.f24764f;
        if (iVar != null) {
            iVar.f(-1);
        }
        this.f24760b.close();
    }

    @Override // y50.a
    public final Object i(v40.c cVar) {
        return this.f24761c.i(cVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void j(StringBuilder builder) {
        int i11;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.f24762d == null && this.f24763e == null) {
            builder.append("\t\tStatus: Free connection");
            builder.append('\n');
        } else {
            builder.append("\t\tStatus: Acquired connection");
            builder.append('\n');
            t40.i iVar = this.f24762d;
            if (iVar != null) {
                builder.append("\t\tCoroutine: " + iVar);
                builder.append('\n');
            }
            Throwable th2 = this.f24763e;
            if (th2 != null) {
                builder.append("\t\tAcquired:");
                builder.append('\n');
                String strB = qc.b(th2);
                Intrinsics.checkNotNullParameter(strB, "<this>");
                Intrinsics.checkNotNullParameter(strB, "<this>");
                Iterator it = p40.p.s(j50.k.h(new a50.d(strB, 3))).iterator();
                while (it.hasNext()) {
                    builder.append("\t\t" + ((String) it.next()));
                    builder.append('\n');
                }
            }
        }
        if (this.f24764f != null) {
            StringBuilder sb2 = new StringBuilder("\t\tPrepared Statement Cache Size: ");
            i iVar2 = this.f24764f;
            synchronized (iVar2.f43700c) {
                try {
                    i11 = iVar2.f43701d;
                } catch (Throwable th3) {
                    throw th3;
                }
            }
            sb2.append(i11);
            builder.append(sb2.toString());
            builder.append('\n');
        }
    }

    public final String toString() {
        return this.f24760b.toString();
    }
}
