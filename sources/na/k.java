package na;

import com.google.firebase.encoders.EncodingException;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements me.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f30375f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f30376g = new me.b(SubscriberAttributeKt.JSON_NAME_KEY, s.f.s(n2.q.o(j.class, new g(1))));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final me.b f30377h = new me.b("value", s.f.s(n2.q.o(j.class, new g(2))));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t8 f30378i = t8.f30538d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f30379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f30380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f30381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final me.c f30382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final la.h f30383e = new la.h(this, 1);

    public k(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, me.c cVar) {
        this.f30379a = byteArrayOutputStream;
        this.f30380b = map;
        this.f30381c = map2;
        this.f30382d = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int j(me.b bVar) {
        j jVar = (j) bVar.a(j.class);
        if (jVar != null) {
            return ((g) jVar).f30154u;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // me.d
    public final me.d a(me.b bVar, double d11) throws IOException {
        d(bVar, d11, true);
        return this;
    }

    @Override // me.d
    public final me.d b(me.b bVar, Object obj) {
        c(bVar, obj, true);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(me.b bVar, Object obj, boolean z5) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z5) {
                if (charSequence.length() != 0) {
                }
            }
            k((j(bVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f30375f);
            k(bytes.length);
            this.f30379a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                c(bVar, it.next(), false);
            }
        } else if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                i(f30378i, bVar, (Map.Entry) it2.next(), false);
            }
        } else {
            if (obj instanceof Double) {
                d(bVar, ((Double) obj).doubleValue(), z5);
                return;
            }
            if (obj instanceof Float) {
                float fFloatValue = ((Float) obj).floatValue();
                if (z5 && fFloatValue == 0.0f) {
                    return;
                }
                k((j(bVar) << 3) | 5);
                this.f30379a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
                return;
            }
            if (obj instanceof Number) {
                long jLongValue = ((Number) obj).longValue();
                if (z5) {
                    if (jLongValue != 0) {
                    }
                }
                j jVar = (j) bVar.a(j.class);
                if (jVar == null) {
                    throw new EncodingException("Field has no @Protobuf config");
                }
                k(((g) jVar).f30154u << 3);
                l(jLongValue);
                return;
            }
            if (obj instanceof Boolean) {
                h(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z5);
                return;
            }
            if (!(obj instanceof byte[])) {
                me.c cVar = (me.c) this.f30380b.get(obj.getClass());
                if (cVar != null) {
                    i(cVar, bVar, obj, z5);
                    return;
                }
                me.e eVar = (me.e) this.f30381c.get(obj.getClass());
                if (eVar != null) {
                    la.h hVar = this.f30383e;
                    hVar.f27361b = false;
                    hVar.f27363d = bVar;
                    hVar.f27362c = z5;
                    eVar.a(obj, hVar);
                    return;
                }
                if (obj instanceof h) {
                    h(bVar, ((h) obj).zza(), true);
                    return;
                } else if (obj instanceof Enum) {
                    h(bVar, ((Enum) obj).ordinal(), true);
                    return;
                } else {
                    i(this.f30382d, bVar, obj, z5);
                    return;
                }
            }
            byte[] bArr = (byte[]) obj;
            if (!z5 || bArr.length != 0) {
                k((j(bVar) << 3) | 2);
                k(bArr.length);
                this.f30379a.write(bArr);
            }
        }
    }

    public final void d(me.b bVar, double d11, boolean z5) throws IOException {
        if (z5 && d11 == 0.0d) {
            return;
        }
        k((j(bVar) << 3) | 1);
        this.f30379a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d11).array());
    }

    @Override // me.d
    public final /* synthetic */ me.d e(me.b bVar, int i11) {
        h(bVar, i11, true);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // me.d
    public final me.d f(me.b bVar, long j11) throws IOException {
        if (j11 == 0) {
            return this;
        }
        j jVar = (j) bVar.a(j.class);
        if (jVar == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        k(((g) jVar).f30154u << 3);
        l(j11);
        return this;
    }

    @Override // me.d
    public final /* synthetic */ me.d g(me.b bVar, boolean z5) {
        h(bVar, z5 ? 1 : 0, true);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void h(me.b bVar, int i11, boolean z5) {
        if (z5 && i11 == 0) {
            return;
        }
        j jVar = (j) bVar.a(j.class);
        if (jVar == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        k(((g) jVar).f30154u << 3);
        k(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void i(me.c cVar, me.b bVar, Object obj, boolean z5) throws IOException {
        la.b bVar2 = new la.b(1);
        bVar2.f27274c = 0L;
        try {
            OutputStream outputStream = this.f30379a;
            this.f30379a = bVar2;
            try {
                cVar.a(obj, this);
                this.f30379a = outputStream;
                long j11 = bVar2.f27274c;
                bVar2.close();
                if (z5 && j11 == 0) {
                    return;
                }
                k((j(bVar) << 3) | 2);
                l(j11);
                cVar.a(obj, this);
            } catch (Throwable th2) {
                this.f30379a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                bVar2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public final void k(int i11) throws IOException {
        while (true) {
            int i12 = i11 & 127;
            if ((i11 & (-128)) == 0) {
                this.f30379a.write(i12);
                return;
            } else {
                this.f30379a.write(i12 | 128);
                i11 >>>= 7;
            }
        }
    }

    public final void l(long j11) throws IOException {
        while (true) {
            int i11 = ((int) j11) & 127;
            if (((-128) & j11) == 0) {
                this.f30379a.write(i11);
                return;
            } else {
                this.f30379a.write(i11 | 128);
                j11 >>>= 7;
            }
        }
    }
}
