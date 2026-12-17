package la;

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
public final class g implements me.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Charset f27337f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final me.b f27338g = new me.b(SubscriberAttributeKt.JSON_NAME_KEY, s.f.s(k2.a.Z(e.class, new a(1))));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final me.b f27339h = new me.b("value", s.f.s(k2.a.Z(e.class, new a(2))));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f27340i = f.f27318b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutputStream f27341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f27342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f27343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final me.c f27344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f27345e = new h(this, 0);

    public g(ByteArrayOutputStream byteArrayOutputStream, HashMap map, HashMap map2, me.c cVar) {
        this.f27341a = byteArrayOutputStream;
        this.f27342b = map;
        this.f27343c = map2;
        this.f27344d = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int i(me.b bVar) {
        e eVar = (e) bVar.a(e.class);
        if (eVar != null) {
            return ((a) eVar).f27264u;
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
        this.f27341a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d11).array());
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
            byte[] bytes = charSequence.toString().getBytes(f27337f);
            k(bytes.length);
            this.f27341a.write(bytes);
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
                j(f27340i, bVar, (Map.Entry) it2.next(), false);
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
                this.f27341a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(fFloatValue).array());
                return;
            }
            if (obj instanceof Number) {
                long jLongValue = ((Number) obj).longValue();
                if (z5) {
                    if (jLongValue != 0) {
                    }
                }
                e eVar = (e) bVar.a(e.class);
                if (eVar == null) {
                    throw new EncodingException("Field has no @Protobuf config");
                }
                k(((a) eVar).f27264u << 3);
                l(jLongValue);
                return;
            }
            if (obj instanceof Boolean) {
                h(bVar, ((Boolean) obj).booleanValue() ? 1 : 0, z5);
                return;
            }
            if (!(obj instanceof byte[])) {
                me.c cVar = (me.c) this.f27342b.get(obj.getClass());
                if (cVar != null) {
                    j(cVar, bVar, obj, z5);
                    return;
                }
                me.e eVar2 = (me.e) this.f27343c.get(obj.getClass());
                if (eVar2 != null) {
                    h hVar = this.f27345e;
                    hVar.f27361b = false;
                    hVar.f27363d = bVar;
                    hVar.f27362c = z5;
                    eVar2.a(obj, hVar);
                    return;
                }
                if (obj instanceof c) {
                    h(bVar, ((c) obj).zza(), true);
                    return;
                } else if (obj instanceof Enum) {
                    h(bVar, ((Enum) obj).ordinal(), true);
                    return;
                } else {
                    j(this.f27344d, bVar, obj, z5);
                    return;
                }
            }
            byte[] bArr = (byte[]) obj;
            if (!z5 || bArr.length != 0) {
                k((i(bVar) << 3) | 2);
                k(bArr.length);
                this.f27341a.write(bArr);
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
        e eVar = (e) bVar.a(e.class);
        if (eVar == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        k(((a) eVar).f27264u << 3);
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
        e eVar = (e) bVar.a(e.class);
        if (eVar == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        k(((a) eVar).f27264u << 3);
        k(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void j(me.c cVar, me.b bVar, Object obj, boolean z5) throws IOException {
        b bVar2 = new b(0);
        bVar2.f27274c = 0L;
        try {
            OutputStream outputStream = this.f27341a;
            this.f27341a = bVar2;
            try {
                cVar.a(obj, this);
                this.f27341a = outputStream;
                long j11 = bVar2.f27274c;
                bVar2.close();
                if (z5 && j11 == 0) {
                    return;
                }
                k((i(bVar) << 3) | 2);
                l(j11);
                cVar.a(obj, this);
            } catch (Throwable th2) {
                this.f27341a = outputStream;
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
        while ((i11 & (-128)) != 0) {
            this.f27341a.write((i11 & 127) | 128);
            i11 >>>= 7;
        }
        this.f27341a.write(i11 & 127);
    }

    public final void l(long j11) throws IOException {
        while (((-128) & j11) != 0) {
            this.f27341a.write((((int) j11) & 127) | 128);
            j11 >>>= 7;
        }
        this.f27341a.write(((int) j11) & 127);
    }
}
