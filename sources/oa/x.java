package oa;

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
public final class x implements me.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f32443f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f32444g = new me.b(SubscriberAttributeKt.JSON_NAME_KEY, s.f.s(n2.q.p(v.class, new r(1))));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final me.b f32445h = new me.b("value", s.f.s(n2.q.p(v.class, new r(2))));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final w f32446i = w.f32409b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f32447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f32448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f32449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final me.c f32450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final la.h f32451e = new la.h(this, 2);

    public x(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, me.c cVar) {
        this.f32447a = byteArrayOutputStream;
        this.f32448b = map;
        this.f32449c = map2;
        this.f32450d = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int i(me.b bVar) {
        v vVar = (v) bVar.a(v.class);
        if (vVar != null) {
            return ((r) vVar).f32328u;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // me.d
    public final me.d a(me.b bVar, double d11) throws IOException {
        c(bVar, d11, true);
        return this;
    }

    @Override // me.d
    public final me.d b(me.b bVar, Object obj) {
        d(bVar, obj, true);
        return this;
    }

    public final void c(me.b bVar, double d11, boolean z5) throws IOException {
        if (z5 && d11 == 0.0d) {
            return;
        }
        k((i(bVar) << 3) | 1);
        this.f32447a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d11).array());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d(me.b bVar, Object obj, boolean z5) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z5 && charSequence.length() == 0) {
                return;
            }
            k((i(bVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f32443f);
            k(bytes.length);
            this.f32447a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                d(bVar, it.next(), false);
            }
        } else if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                j(f32446i, bVar, (Map.Entry) it2.next(), false);
            }
        } else {
            if (obj instanceof Double) {
                c(bVar, ((Double) obj).doubleValue(), z5);
                return;
            }
            if (obj instanceof Float) {
                float fFloatValue = ((Float) obj).floatValue();
                if (z5 && fFloatValue == 0.0f) {
                    return;
                }
                k((i(bVar) << 3) | 5);
                this.f32447a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
                return;
            }
            if (obj instanceof Number) {
                long jLongValue = ((Number) obj).longValue();
                if (z5) {
                    if (jLongValue != 0) {
                    }
                }
                v vVar = (v) bVar.a(v.class);
                if (vVar == null) {
                    throw new EncodingException("Field has no @Protobuf config");
                }
                k(((r) vVar).f32328u << 3);
                l(jLongValue);
                return;
            }
            if (obj instanceof Boolean) {
                h(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z5);
                return;
            }
            if (!(obj instanceof byte[])) {
                me.c cVar = (me.c) this.f32448b.get(obj.getClass());
                if (cVar != null) {
                    j(cVar, bVar, obj, z5);
                    return;
                }
                me.e eVar = (me.e) this.f32449c.get(obj.getClass());
                if (eVar != null) {
                    la.h hVar = this.f32451e;
                    hVar.f27361b = false;
                    hVar.f27363d = bVar;
                    hVar.f27362c = z5;
                    eVar.a(obj, hVar);
                    return;
                }
                if (obj instanceof t) {
                    h(bVar, ((t) obj).zza(), true);
                    return;
                } else if (obj instanceof Enum) {
                    h(bVar, ((Enum) obj).ordinal(), true);
                    return;
                } else {
                    j(this.f32450d, bVar, obj, z5);
                    return;
                }
            }
            byte[] bArr = (byte[]) obj;
            if (!z5 || bArr.length != 0) {
                k((i(bVar) << 3) | 2);
                k(bArr.length);
                this.f32447a.write(bArr);
            }
        }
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
        v vVar = (v) bVar.a(v.class);
        if (vVar == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        k(((r) vVar).f32328u << 3);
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
        v vVar = (v) bVar.a(v.class);
        if (vVar == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        k(((r) vVar).f32328u << 3);
        k(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void j(me.c cVar, me.b bVar, Object obj, boolean z5) throws IOException {
        la.b bVar2 = new la.b(2);
        bVar2.f27274c = 0L;
        try {
            OutputStream outputStream = this.f32447a;
            this.f32447a = bVar2;
            try {
                cVar.a(obj, this);
                this.f32447a = outputStream;
                long j11 = bVar2.f27274c;
                bVar2.close();
                if (z5 && j11 == 0) {
                    return;
                }
                k((i(bVar) << 3) | 2);
                l(j11);
                cVar.a(obj, this);
            } catch (Throwable th2) {
                this.f32447a = outputStream;
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                bVar2.close();
            } catch (Throwable th4) {
                try {
                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                } catch (Exception unused) {
                }
            }
            throw th3;
        }
    }

    public final void k(int i11) throws IOException {
        while (true) {
            int i12 = i11 & 127;
            if ((i11 & (-128)) == 0) {
                this.f32447a.write(i12);
                return;
            } else {
                this.f32447a.write(i12 | 128);
                i11 >>>= 7;
            }
        }
    }

    public final void l(long j11) throws IOException {
        while (true) {
            int i11 = ((int) j11) & 127;
            if (((-128) & j11) == 0) {
                this.f32447a.write(i11);
                return;
            } else {
                this.f32447a.write(i11 | 128);
                j11 >>>= 7;
            }
        }
    }
}
