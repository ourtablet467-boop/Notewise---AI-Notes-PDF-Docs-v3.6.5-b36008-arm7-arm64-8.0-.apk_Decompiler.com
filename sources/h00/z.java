package h00;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c5 f21492f = new c5(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c5 f21493g = new c5(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c5 f21494h = new c5(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c5 f21495i = new c5(5);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c5 f21496j = new c5(6);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f21497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayDeque f21498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f21500e;

    public z() {
        new ArrayDeque(2);
        this.f21497b = new ArrayDeque();
    }

    @Override // h00.c
    public final void A(byte[] bArr, int i11, int i12) {
        C0(f21494h, i12, bArr, i11);
    }

    @Override // h00.c
    public final int B() {
        return C0(f21492f, 1, null, 0);
    }

    public final int C0(c5 c5Var, int i11, Object obj, int i12) {
        try {
            return x0(c5Var, i11, obj, i12);
        } catch (IOException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // h00.c
    public final int D() {
        return this.f21499d;
    }

    @Override // h00.c
    public final void I(int i11) {
        C0(f21493g, i11, null, 0);
    }

    @Override // h00.c, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        while (true) {
            ArrayDeque arrayDeque = this.f21497b;
            if (arrayDeque.isEmpty()) {
                break;
            } else {
                ((c) arrayDeque.remove()).close();
            }
        }
        if (this.f21498c != null) {
            while (!this.f21498c.isEmpty()) {
                ((c) this.f21498c.remove()).close();
            }
        }
    }

    @Override // h00.c
    public final void reset() {
        if (!this.f21500e) {
            throw new InvalidMarkException();
        }
        ArrayDeque arrayDeque = this.f21497b;
        c cVar = (c) arrayDeque.peek();
        if (cVar != null) {
            int iD = cVar.D();
            cVar.reset();
            this.f21499d = (cVar.D() - iD) + this.f21499d;
        }
        while (true) {
            c cVar2 = (c) this.f21498c.pollLast();
            if (cVar2 == null) {
                return;
            }
            cVar2.reset();
            arrayDeque.addFirst(cVar2);
            this.f21499d = cVar2.D() + this.f21499d;
        }
    }

    @Override // h00.c
    public final void s() throws IOException {
        ArrayDeque arrayDeque = this.f21498c;
        ArrayDeque arrayDeque2 = this.f21497b;
        if (arrayDeque == null) {
            this.f21498c = new ArrayDeque(Math.min(arrayDeque2.size(), 16));
        }
        while (!this.f21498c.isEmpty()) {
            ((c) this.f21498c.remove()).close();
        }
        this.f21500e = true;
        c cVar = (c) arrayDeque2.peek();
        if (cVar != null) {
            cVar.s();
        }
    }

    @Override // h00.c
    public final boolean t() {
        Iterator it = this.f21497b.iterator();
        while (it.hasNext()) {
            if (!((c) it.next()).t()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        r1 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [h00.c] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [h00.c] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [h00.z] */
    /* JADX WARN: Type inference failed for: r1v3, types: [h00.z] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // h00.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final h00.c u(int r8) throws java.io.IOException {
        /*
            r7 = this;
            if (r8 > 0) goto L5
            h00.r3 r8 = h00.s3.f21407a
            return r8
        L5:
            r7.i(r8)
            int r0 = r7.f21499d
            int r0 = r0 - r8
            r7.f21499d = r0
            r0 = 0
            r1 = r0
        Lf:
            java.util.ArrayDeque r2 = r7.f21497b
            java.lang.Object r3 = r2.peek()
            h00.c r3 = (h00.c) r3
            int r4 = r3.D()
            if (r4 <= r8) goto L23
            h00.c r8 = r3.u(r8)
            r3 = 0
            goto L39
        L23:
            boolean r5 = r7.f21500e
            if (r5 == 0) goto L2f
            h00.c r3 = r3.u(r4)
            r7.w0()
            goto L35
        L2f:
            java.lang.Object r3 = r2.poll()
            h00.c r3 = (h00.c) r3
        L35:
            int r8 = r8 - r4
            r6 = r3
            r3 = r8
            r8 = r6
        L39:
            if (r0 != 0) goto L3d
            r0 = r8
            goto L5a
        L3d:
            if (r1 != 0) goto L57
            h00.z r1 = new h00.z
            r4 = 2
            if (r3 != 0) goto L45
            goto L50
        L45:
            int r2 = r2.size()
            int r2 = r2 + r4
            r4 = 16
            int r4 = java.lang.Math.min(r2, r4)
        L50:
            r1.<init>(r4)
            r1.v0(r0)
            r0 = r1
        L57:
            r1.v0(r8)
        L5a:
            if (r3 > 0) goto L5d
            return r0
        L5d:
            r8 = r3
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: h00.z.u(int):h00.c");
    }

    public final void v0(c cVar) throws IOException {
        boolean z5 = this.f21500e;
        ArrayDeque arrayDeque = this.f21497b;
        boolean z11 = z5 && arrayDeque.isEmpty();
        if (cVar instanceof z) {
            z zVar = (z) cVar;
            ArrayDeque arrayDeque2 = zVar.f21497b;
            while (!arrayDeque2.isEmpty()) {
                arrayDeque.add((c) arrayDeque2.remove());
            }
            this.f21499d += zVar.f21499d;
            zVar.f21499d = 0;
            zVar.close();
        } else {
            arrayDeque.add(cVar);
            this.f21499d = cVar.D() + this.f21499d;
        }
        if (z11) {
            ((c) arrayDeque.peek()).s();
        }
    }

    @Override // h00.c
    public final void w(OutputStream outputStream, int i11) throws IOException {
        x0(f21496j, i11, outputStream, 0);
    }

    public final void w0() throws IOException {
        boolean z5 = this.f21500e;
        ArrayDeque arrayDeque = this.f21497b;
        if (!z5) {
            ((c) arrayDeque.remove()).close();
            return;
        }
        this.f21498c.add((c) arrayDeque.remove());
        c cVar = (c) arrayDeque.peek();
        if (cVar != null) {
            cVar.s();
        }
    }

    public final int x0(y yVar, int i11, Object obj, int i12) throws IOException {
        i(i11);
        ArrayDeque arrayDeque = this.f21497b;
        if (!arrayDeque.isEmpty() && ((c) arrayDeque.peek()).D() == 0) {
            w0();
        }
        while (i11 > 0 && !arrayDeque.isEmpty()) {
            c cVar = (c) arrayDeque.peek();
            int iMin = Math.min(i11, cVar.D());
            i12 = yVar.c(cVar, iMin, obj, i12);
            i11 -= iMin;
            this.f21499d -= iMin;
            if (((c) arrayDeque.peek()).D() == 0) {
                w0();
            }
        }
        if (i11 <= 0) {
            return i12;
        }
        throw new AssertionError("Failed executing read operation");
    }

    @Override // h00.c
    public final void z(ByteBuffer byteBuffer) {
        C0(f21495i, byteBuffer.remaining(), byteBuffer, 0);
    }

    public z(int i11) {
        new ArrayDeque(2);
        this.f21497b = new ArrayDeque(i11);
    }
}
