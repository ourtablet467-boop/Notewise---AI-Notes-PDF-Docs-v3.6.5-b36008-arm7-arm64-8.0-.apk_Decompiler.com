package j20;

import bt.f0;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final aa.k f24511b;

    static {
        AtomicInteger atomicInteger = f.f24486n;
        f24511b = new aa.k();
    }

    public abstract void A(b bVar, boolean z5);

    public abstract void B(b bVar, byte[] bArr);

    public abstract void C0(b bVar, int i11);

    public abstract void D(b bVar, double d11);

    public abstract void I();

    public abstract void K0(b bVar, long j11);

    public abstract void S0(b bVar, long j11);

    public abstract void T0(String str, byte[] bArr);

    public abstract void U0(b bVar, String str);

    public void V0(b bVar, String str, f fVar) {
        U0(bVar, str);
    }

    public abstract void W0(b bVar, int i11);

    public abstract void X0(b bVar);

    public abstract void Y0(b bVar, int i11);

    public abstract void Z0(b bVar, String str, int i11, f fVar);

    public abstract void a1(b bVar, byte[] bArr);

    public final void b(b bVar, e eVar) {
        W0(bVar, eVar.a());
        eVar.c(this);
        I();
    }

    public abstract void b1(b bVar, String str);

    public void c1(b bVar, String str, f fVar) {
        b1(bVar, str);
    }

    public abstract void d1(b bVar, int i11);

    public final void i(b bVar, b10.i iVar, f fVar) {
        l20.a aVar = l20.a.f27013b;
        W0(bVar, fVar.e());
        aVar.b(this, iVar, fVar);
        I();
    }

    public final void j(b bVar, Object obj, Object obj2, l lVar, f fVar) {
        W0(bVar, fVar.e());
        lVar.c(this, obj, obj2, fVar);
        I();
    }

    public abstract void k(b bVar, List list);

    public abstract void s(b bVar, e[] eVarArr);

    public abstract void t(b bVar, List list, m mVar, f fVar);

    public final void u(b bVar, Map map, l lVar, f fVar, aa.k kVar) throws IOException {
        X0(bVar);
        if (!map.isEmpty()) {
            j jVar = (j) fVar.d(kVar, new f0(12));
            jVar.f24507a = bVar;
            jVar.f24508b = this;
            jVar.f24509c = lVar;
            jVar.f24510d = fVar;
            try {
                map.forEach(jVar);
            } catch (UncheckedIOException e10) {
                throw e10.getCause();
            }
        }
        v0();
    }

    public abstract void v0();

    public final void w(b bVar, byte[] bArr) {
        if (bArr.length == 0) {
            return;
        }
        a1(bVar, bArr);
    }

    public abstract void w0();

    public abstract void x0(b bVar, a aVar);

    public final void z(b bVar, String str, f fVar) {
        if (str == null || str.isEmpty()) {
            return;
        }
        if (fVar.f24487a) {
            Z0(bVar, str, fVar.e(), fVar);
        } else {
            a1(bVar, (byte[]) fVar.c(byte[].class));
        }
    }
}
