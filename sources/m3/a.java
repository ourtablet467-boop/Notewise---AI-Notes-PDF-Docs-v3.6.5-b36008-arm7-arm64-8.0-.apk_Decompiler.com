package m3;

import j3.b0;
import j3.j;
import j3.m;
import j3.n;
import j3.o;
import j3.q;
import java.io.EOFException;
import java.io.InterruptedIOException;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f28352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f28353c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public a(int i11) {
        this.f28351a = i11;
        switch (i11) {
            case 1:
                this.f28352b = new r(4);
                this.f28353c = new b0(-1, -1, "image/webp");
                break;
            default:
                this.f28352b = new r(4);
                this.f28353c = new b0(-1, -1, "image/avif");
                break;
        }
    }

    private final void f() {
    }

    private final void g() {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // j3.m
    public final int a(n nVar, q qVar) {
        switch (this.f28351a) {
            case 0:
                break;
        }
        return this.f28353c.a(nVar, qVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // j3.m
    public final void b(o oVar) {
        switch (this.f28351a) {
            case 0:
                this.f28353c.b(oVar);
                break;
            default:
                this.f28353c.b(oVar);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // j3.m
    public final void c(long j11, long j12) {
        switch (this.f28351a) {
            case 0:
                this.f28353c.c(j11, j12);
                break;
            default:
                this.f28353c.c(j11, j12);
                break;
        }
    }

    @Override // j3.m
    public final boolean d(n nVar) throws EOFException, InterruptedIOException {
        switch (this.f28351a) {
            case 0:
                j jVar = (j) nVar;
                boolean z5 = false;
                jVar.a(4, false);
                r rVar = this.f28352b;
                rVar.J(4);
                jVar.h(rVar.f29710a, 0, 4, false);
                if (rVar.B() == 1718909296) {
                    rVar.J(4);
                    jVar.h(rVar.f29710a, 0, 4, false);
                    if (rVar.B() == 1635150182) {
                        z5 = true;
                    }
                }
                return z5;
            default:
                r rVar2 = this.f28352b;
                rVar2.J(4);
                j jVar2 = (j) nVar;
                boolean z11 = false;
                jVar2.h(rVar2.f29710a, 0, 4, false);
                if (rVar2.B() == 1380533830) {
                    jVar2.a(4, false);
                    rVar2.J(4);
                    jVar2.h(rVar2.f29710a, 0, 4, false);
                    if (rVar2.B() == 1464156752) {
                        z11 = true;
                    }
                }
                return z11;
        }
    }

    @Override // j3.m
    public final void release() {
        int i11 = this.f28351a;
    }
}
