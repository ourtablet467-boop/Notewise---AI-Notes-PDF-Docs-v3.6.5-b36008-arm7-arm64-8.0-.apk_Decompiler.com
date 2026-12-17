package y2;

import android.media.MediaCodec;
import android.os.Bundle;
import android.os.HandlerThread;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ArrayDeque f45845h = new ArrayDeque();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f45846i = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MediaCodec f45847b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HandlerThread f45848c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ii.b f45849d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReference f45850e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final n2.e f45851f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f45852g;

    public e(MediaCodec mediaCodec, HandlerThread handlerThread) {
        n2.e eVar = new n2.e();
        this.f45847b = mediaCodec;
        this.f45848c = handlerThread;
        this.f45851f = eVar;
        this.f45850e = new AtomicReference();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static d c() {
        ArrayDeque arrayDeque = f45845h;
        synchronized (arrayDeque) {
            try {
                if (arrayDeque.isEmpty()) {
                    return new d();
                }
                return (d) arrayDeque.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // y2.m
    public final void a(Bundle bundle) {
        j();
        ii.b bVar = this.f45849d;
        String str = d0.f29648a;
        bVar.obtainMessage(4, bundle).sendToTarget();
    }

    @Override // y2.m
    public final void b(long j11, int i11, int i12, int i13) {
        j();
        d dVarC = c();
        dVarC.f45840a = i11;
        dVarC.f45841b = i12;
        dVarC.f45843d = j11;
        dVarC.f45844e = i13;
        ii.b bVar = this.f45849d;
        String str = d0.f29648a;
        bVar.obtainMessage(1, dVarC).sendToTarget();
    }

    @Override // y2.m
    public final void d(int i11, q2.b bVar, long j11, int i12) {
        j();
        d dVarC = c();
        dVarC.f45840a = i11;
        dVarC.f45841b = 0;
        dVarC.f45843d = j11;
        dVarC.f45844e = i12;
        MediaCodec.CryptoInfo cryptoInfo = dVarC.f45842c;
        cryptoInfo.numSubSamples = bVar.f36100f;
        int[] iArr = bVar.f36098d;
        int[] iArrCopyOf = cryptoInfo.numBytesOfClearData;
        if (iArr != null) {
            if (iArrCopyOf == null || iArrCopyOf.length < iArr.length) {
                iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArrCopyOf, 0, iArr.length);
            }
        }
        cryptoInfo.numBytesOfClearData = iArrCopyOf;
        int[] iArr2 = bVar.f36099e;
        int[] iArrCopyOf2 = cryptoInfo.numBytesOfEncryptedData;
        if (iArr2 != null) {
            if (iArrCopyOf2 == null || iArrCopyOf2.length < iArr2.length) {
                iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
            } else {
                System.arraycopy(iArr2, 0, iArrCopyOf2, 0, iArr2.length);
            }
        }
        cryptoInfo.numBytesOfEncryptedData = iArrCopyOf2;
        byte[] bArr = bVar.f36096b;
        byte[] bArrCopyOf = cryptoInfo.key;
        if (bArr != null) {
            if (bArrCopyOf == null || bArrCopyOf.length < bArr.length) {
                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
            } else {
                System.arraycopy(bArr, 0, bArrCopyOf, 0, bArr.length);
            }
        }
        bArrCopyOf.getClass();
        cryptoInfo.key = bArrCopyOf;
        byte[] bArr2 = bVar.f36095a;
        byte[] bArrCopyOf2 = cryptoInfo.iv;
        if (bArr2 != null) {
            if (bArrCopyOf2 == null || bArrCopyOf2.length < bArr2.length) {
                bArrCopyOf2 = Arrays.copyOf(bArr2, bArr2.length);
            } else {
                System.arraycopy(bArr2, 0, bArrCopyOf2, 0, bArr2.length);
            }
        }
        bArrCopyOf2.getClass();
        cryptoInfo.iv = bArrCopyOf2;
        cryptoInfo.mode = bVar.f36097c;
        cryptoInfo.setPattern(new MediaCodec.CryptoInfo.Pattern(bVar.f36101g, bVar.f36102h));
        ii.b bVar2 = this.f45849d;
        String str = d0.f29648a;
        bVar2.obtainMessage(2, dVarC).sendToTarget();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y2.m
    public final void flush() {
        if (this.f45852g) {
            try {
                ii.b bVar = this.f45849d;
                bVar.getClass();
                bVar.removeCallbacksAndMessages(null);
                n2.e eVar = this.f45851f;
                synchronized (eVar) {
                    try {
                        eVar.f29660b = false;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                ii.b bVar2 = this.f45849d;
                bVar2.getClass();
                bVar2.obtainMessage(3).sendToTarget();
                synchronized (eVar) {
                    while (!eVar.f29660b) {
                        try {
                            eVar.f29659a.getClass();
                            eVar.wait();
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // y2.m
    public final void j() {
        RuntimeException runtimeException = (RuntimeException) this.f45850e.getAndSet(null);
        if (runtimeException != null) {
            throw runtimeException;
        }
    }

    @Override // y2.m
    public final void shutdown() {
        if (this.f45852g) {
            flush();
            this.f45848c.quit();
        }
        this.f45852g = false;
    }

    @Override // y2.m
    public final void start() {
        if (!this.f45852g) {
            HandlerThread handlerThread = this.f45848c;
            handlerThread.start();
            this.f45849d = new ii.b(this, handlerThread.getLooper(), 3);
            this.f45852g = true;
        }
    }
}
