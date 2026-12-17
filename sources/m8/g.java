package m8;

import b3.i1;
import c9.tz.ShkgrRFrwilc;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import v00.EMc.BQOEwofRsxA;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final c70.a f28612q = c70.b.e(g.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ByteBuffer f28613a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte f28616d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i1 f28618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f28619g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f28621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28622j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f28624m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f28625n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f28626o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f28614b = ByteBuffer.allocate(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a50.a f28615c = new a50.a(512, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ByteArrayOutputStream f28620h = new ByteArrayOutputStream(1024);
    public final long k = 67108864;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f28623l = 67108864;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f28627p = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f28617e = new c(this);

    public g() {
        f();
    }

    public final void a(ByteBuffer byteBuffer, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        c cVar = this.f28617e;
        if (!this.f28626o) {
            f();
            throw new IOException("decodeChunk() called without startDecoding()");
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining() + this.f28614b.remaining());
        byteBufferAllocate.put(this.f28614b);
        byteBufferAllocate.put(byteBuffer);
        byteBufferAllocate.flip();
        this.f28614b = byteBufferAllocate.duplicate();
        try {
            int iE = e(byteBufferAllocate);
            if (iE == 0) {
                iE = d(byteBufferAllocate);
            }
            a50.a aVar = this.f28615c;
            if (iE == 0) {
                while (byteBufferAllocate.hasRemaining() && cVar.a(byteBufferAllocate) == 0 && !c()) {
                    if (!this.f28627p) {
                        byteArrayOutputStream.write(aVar.s(), this.f28625n, aVar.size() - this.f28625n);
                        aVar.reset();
                        cVar.f28595j = 0;
                        this.f28625n = 0;
                    }
                }
            }
            this.f28614b = byteBufferAllocate;
            ByteBuffer byteBufferT = aVar.t();
            byteBufferT.position(this.f28625n);
            while (byteBufferT.hasRemaining()) {
                byteArrayOutputStream.write(byteBufferT.get());
            }
            this.f28625n = byteBufferT.limit();
        } catch (IOException e10) {
            f();
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0034  */
    /* JADX WARN: Code duplicated, block: B:25:0x0038 A[Catch: all -> 0x0040, TRY_ENTER, TryCatch #0 {all -> 0x0040, blocks: (B:2:0x0000, B:4:0x0004, B:9:0x000f, B:10:0x0015, B:25:0x0038, B:26:0x003f, B:11:0x0017, B:14:0x001d, B:17:0x0024, B:20:0x002b, B:29:0x0042, B:30:0x0049), top: B:33:0x0000 }] */
    public final void b() {
        boolean zHasRemaining;
        try {
            if (!this.f28626o) {
                throw new IOException("finishDecoding() called before startDecoding(), or called after decodeChunk() returned false");
            }
            boolean z5 = true;
            if (this.f28618f != null) {
                if (this.f28621i != null || this.f28617e.f28587b) {
                    z5 = false;
                } else if (!c()) {
                    zHasRemaining = this.f28614b.hasRemaining();
                }
                if (z5) {
                    throw new IOException("finishDecoding() called before parsing entire delta file window");
                }
                f();
            }
            zHasRemaining = this.f28614b.hasRemaining();
            z5 = true ^ zHasRemaining;
            if (z5) {
                throw new IOException("finishDecoding() called before parsing entire delta file window");
            }
            f();
        } catch (Throwable th2) {
            f();
            throw th2;
        }
    }

    public final boolean c() {
        int i11 = this.f28622j;
        if (i11 == -3) {
            return false;
        }
        long j11 = this.f28624m;
        long j12 = i11;
        if (j11 <= j12) {
            return j11 == j12;
        }
        throw new IllegalStateException(String.format("Internal error: Decoded data size %d exceeds planned target file size %d", Long.valueOf(this.f28624m), Integer.valueOf(this.f28622j)));
    }

    public final int d(ByteBuffer byteBuffer) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = this.f28620h;
        g gVar = this.f28621i;
        if (gVar == null) {
            return 0;
        }
        if (this.f28619g == null) {
            throw new IllegalStateException("Internal error: custom_code_table_decoder_ is set, but custom_code_table_ is null");
        }
        try {
            gVar.a(ByteBuffer.wrap(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()), byteArrayOutputStream);
            int size = byteArrayOutputStream.size();
            int i11 = a.k;
            if (size < i11) {
                byteBuffer.position(byteBuffer.limit());
                return -2;
            }
            this.f28621i.b();
            if (byteArrayOutputStream.size() != i11) {
                throw new IOException(String.format("Decoded custom code table size (%d) does not match size of a code table (%d)", Integer.valueOf(byteArrayOutputStream.size()), Integer.valueOf(i11)));
            }
            this.f28619g = new a(byteArrayOutputStream.toByteArray());
            byteArrayOutputStream.reset();
            byteBuffer.position(byteBuffer.limit() - this.f28621i.f28614b.remaining());
            this.f28621i = null;
            a aVar = this.f28619g;
            short sB = this.f28618f.b();
            c cVar = this.f28617e;
            cVar.getClass();
            cVar.f28598n = new b(aVar, sB);
            return 0;
        } catch (IOException e10) {
            IOException iOException = new IOException("Failed to write to custom_code_table_string_");
            iOException.initCause(e10);
            throw iOException;
        }
    }

    public final void f() {
        this.f28626o = false;
        this.f28613a = null;
        this.f28616d = (byte) 0;
        this.f28622j = -3;
        this.f28624m = 0L;
        this.f28618f = null;
        this.f28619g = null;
        this.f28621i = null;
        this.f28617e.b();
        this.f28625n = 0;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    public final int e(ByteBuffer byteBuffer) throws IOException {
        boolean z5;
        int iPosition;
        boolean z11;
        if (this.f28618f != null) {
            return 0;
        }
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
        byteBufferAllocate.put((ByteBuffer) byteBuffer.slice().limit(Math.min(5, byteBuffer.remaining())));
        byteBufferAllocate.rewind();
        byte b11 = byteBufferAllocate.get();
        byte b12 = byteBufferAllocate.get();
        byte b13 = byteBufferAllocate.get();
        byte b14 = byteBufferAllocate.get();
        byte b15 = byteBufferAllocate.get();
        if (iRemaining != 0) {
            z5 = true;
            if (iRemaining != 1) {
                if (iRemaining == 2) {
                    z11 = false;
                } else {
                    if (iRemaining != 3) {
                        this.f28616d = b14;
                        if (b14 != 0 && b14 != 83) {
                            throw new IOException("Unrecognized VCDIFF format version");
                        }
                    }
                    if (b13 != -60) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                if (b12 != -61) {
                    z11 = true;
                }
            } else {
                z11 = false;
            }
            if (b11 == -42) {
                z5 = z11;
            }
        } else {
            z5 = false;
        }
        if (z5) {
            throw new IOException("Did not find VCDIFF header bytes; input is not a VCDIFF delta file");
        }
        if (iRemaining >= 5) {
            int i11 = b15 & 252;
            if (i11 != 0) {
                throw new IOException(String.format("Unrecognized hdr_indicator flags: %02x", Integer.valueOf(i11)));
            }
            if ((b15 & 1) != 0) {
                throw new IOException("Secondary compression is not supported");
            }
            if ((b15 & 2) == 0) {
                this.f28618f = new i1((short) 4, (short) 3);
                byteBuffer.position(byteBuffer.position() + 5);
                return 0;
            }
            f fVar = new f(ByteBuffer.wrap(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset() + 5, byteBuffer.remaining() - 5).slice());
            Integer numB = fVar.b(BQOEwofRsxA.DPk);
            c70.a aVar = f28612q;
            if (numB == null) {
                aVar.warn("Failed to parse size of near cache");
                iPosition = fVar.f28607a;
            } else {
                Integer numB2 = fVar.b("size of same cache");
                if (numB2 == null) {
                    aVar.warn("Failed to parse size of same cache");
                    iPosition = fVar.f28607a;
                } else {
                    this.f28619g = new a();
                    this.f28620h.reset();
                    this.f28618f = new i1(numB.shortValue(), numB2.shortValue());
                    this.f28621i = new g();
                    byte[] bArrC = a.f28573j.c();
                    g gVar = this.f28621i;
                    gVar.getClass();
                    gVar.g(ByteBuffer.wrap(bArrC));
                    this.f28621i.f28622j = bArrC.length;
                    iPosition = fVar.f28610d.duplicate().asReadOnlyBuffer().position();
                }
            }
            if (iPosition != -2) {
                byteBuffer.position(byteBuffer.position() + 5 + iPosition);
                return 0;
            }
        }
        return -2;
    }

    public final void g(ByteBuffer byteBuffer) {
        if (this.f28626o) {
            throw new IllegalStateException(ShkgrRFrwilc.FrwSFqTTXv);
        }
        this.f28614b = ByteBuffer.allocate(0);
        this.f28615c.reset();
        f();
        this.f28613a = byteBuffer;
        this.f28626o = true;
    }
}
