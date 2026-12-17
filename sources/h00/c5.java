package h00;

import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c5 implements y, y4, f00.u0, f00.x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c5 f20983c = new c5(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20984b;

    public /* synthetic */ c5(int i11) {
        this.f20984b = i11;
    }

    public static s0 h() {
        s0 s0Var = new s0();
        s0Var.f21397a = new Random();
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        s0Var.f21398b = TimeUnit.MINUTES.toNanos(2L);
        s0Var.f21399c = 1.6d;
        s0Var.f21400d = 0.2d;
        s0Var.f21401e = nanos;
        return s0Var;
    }

    @Override // f00.x0
    /* JADX INFO: renamed from: a */
    public byte[] mo275a(Object obj) {
        switch (this.f20984b) {
            case 10:
                return (byte[]) obj;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // h00.y4
    public Object b() {
        switch (this.f20984b) {
            case 8:
                return Executors.newCachedThreadPool(b1.e("grpc-default-executor-%d"));
            default:
                ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, b1.e("grpc-timer-%d"));
                try {
                    scheduledExecutorServiceNewScheduledThreadPool.getClass().getMethod("setRemoveOnCancelPolicy", Boolean.TYPE).invoke(scheduledExecutorServiceNewScheduledThreadPool, Boolean.TRUE);
                    break;
                } catch (NoSuchMethodException unused) {
                } catch (RuntimeException e10) {
                    throw e10;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
                return Executors.unconfigurableScheduledExecutorService(scheduledExecutorServiceNewScheduledThreadPool);
        }
    }

    @Override // h00.y
    public int c(c cVar, int i11, Object obj, int i12) {
        switch (this.f20984b) {
            case 2:
                return cVar.B();
            case 3:
                cVar.I(i11);
                return 0;
            case 4:
                cVar.A((byte[]) obj, i12, i11);
                return i12 + i11;
            case 5:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                int iLimit = byteBuffer.limit();
                byteBuffer.limit(byteBuffer.position() + i11);
                cVar.z(byteBuffer);
                byteBuffer.limit(iLimit);
                return 0;
            default:
                cVar.w((OutputStream) obj, i11);
                return 0;
        }
    }

    @Override // h00.y4
    public void d(Object obj) {
        switch (this.f20984b) {
            case 8:
                ((ExecutorService) ((Executor) obj)).shutdown();
                break;
            default:
                ((ScheduledExecutorService) obj).shutdown();
                break;
        }
    }

    public long e() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    @Override // f00.u0
    public Object f(String str) {
        tc.b.f(str.length() > 0, "empty timeout");
        tc.b.f(str.length() <= 9, "bad timeout format");
        long j11 = Long.parseLong(str.substring(0, str.length() - 1));
        char cCharAt = str.charAt(str.length() - 1);
        if (cCharAt == 'H') {
            return Long.valueOf(TimeUnit.HOURS.toNanos(j11));
        }
        if (cCharAt == 'M') {
            return Long.valueOf(TimeUnit.MINUTES.toNanos(j11));
        }
        if (cCharAt == 'S') {
            return Long.valueOf(TimeUnit.SECONDS.toNanos(j11));
        }
        if (cCharAt == 'u') {
            return Long.valueOf(TimeUnit.MICROSECONDS.toNanos(j11));
        }
        if (cCharAt == 'm') {
            return Long.valueOf(TimeUnit.MILLISECONDS.toNanos(j11));
        }
        if (cCharAt == 'n') {
            return Long.valueOf(j11);
        }
        throw new IllegalArgumentException("Invalid timeout unit: " + cCharAt);
    }

    @Override // f00.x0
    public Object g(byte[] bArr) {
        switch (this.f20984b) {
            case 10:
                return bArr;
            default:
                if (bArr.length < 3) {
                    throw new NumberFormatException("Malformed status code ".concat(new String(bArr, f00.f0.f18771a)));
                }
                return Integer.valueOf(bArr[2] + MessagePack.Code.INT8 + ((bArr[1] + MessagePack.Code.INT8) * 10) + ((bArr[0] + MessagePack.Code.INT8) * 100));
        }
    }

    public String toString() {
        switch (this.f20984b) {
            case 8:
                return "grpc-default-executor";
            default:
                return super.toString();
        }
    }

    @Override // f00.u0
    public String a(Object obj) {
        Long l11 = (Long) obj;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        if (l11.longValue() < 0) {
            throw new IllegalArgumentException("Timeout too small");
        }
        if (l11.longValue() < 100000000) {
            return l11 + ok.a.PUSH_MINIFIED_BUTTON_TEXT;
        }
        if (l11.longValue() < 100000000000L) {
            return timeUnit.toMicros(l11.longValue()) + "u";
        }
        if (l11.longValue() < 100000000000000L) {
            return timeUnit.toMillis(l11.longValue()) + "m";
        }
        if (l11.longValue() < 100000000000000000L) {
            return timeUnit.toSeconds(l11.longValue()) + "S";
        }
        if (l11.longValue() < 6000000000000000000L) {
            return timeUnit.toMinutes(l11.longValue()) + "M";
        }
        return timeUnit.toHours(l11.longValue()) + "H";
    }
}
