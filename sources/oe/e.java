package oe;

import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements me.d, me.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32546a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final JsonWriter f32547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f32548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f32549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final me.c f32550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f32551f;

    public e(Writer writer, Map map, Map map2, me.c cVar, boolean z5) {
        this.f32547b = new JsonWriter(writer);
        this.f32548c = map;
        this.f32549d = map2;
        this.f32550e = cVar;
        this.f32551f = z5;
    }

    @Override // me.d
    public final me.d a(me.b bVar, double d11) throws IOException {
        String str = bVar.f29171a;
        j();
        JsonWriter jsonWriter = this.f32547b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(d11);
        return this;
    }

    @Override // me.d
    public final me.d b(me.b bVar, Object obj) throws IOException {
        i(obj, bVar.f29171a);
        return this;
    }

    @Override // me.f
    public final me.f c(String str) throws IOException {
        j();
        this.f32547b.value(str);
        return this;
    }

    @Override // me.f
    public final me.f d(boolean z5) throws IOException {
        j();
        this.f32547b.value(z5);
        return this;
    }

    @Override // me.d
    public final me.d e(me.b bVar, int i11) throws IOException {
        String str = bVar.f29171a;
        j();
        JsonWriter jsonWriter = this.f32547b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(i11);
        return this;
    }

    @Override // me.d
    public final me.d f(me.b bVar, long j11) throws IOException {
        String str = bVar.f29171a;
        j();
        JsonWriter jsonWriter = this.f32547b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(j11);
        return this;
    }

    @Override // me.d
    public final me.d g(me.b bVar, boolean z5) throws IOException {
        String str = bVar.f29171a;
        j();
        JsonWriter jsonWriter = this.f32547b;
        jsonWriter.name(str);
        j();
        jsonWriter.value(z5);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final e h(Object obj) throws IOException {
        JsonWriter jsonWriter = this.f32547b;
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
            return this;
        }
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                jsonWriter.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    h(it.next());
                }
                jsonWriter.endArray();
                return this;
            }
            if (obj instanceof Map) {
                jsonWriter.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        i(entry.getValue(), (String) key);
                    } catch (ClassCastException e10) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e10);
                    }
                }
                jsonWriter.endObject();
                return this;
            }
            me.c cVar = (me.c) this.f32548c.get(obj.getClass());
            if (cVar != null) {
                jsonWriter.beginObject();
                cVar.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            me.e eVar = (me.e) this.f32549d.get(obj.getClass());
            if (eVar != null) {
                eVar.a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                jsonWriter.beginObject();
                this.f32550e.a(obj, this);
                jsonWriter.endObject();
                return this;
            }
            if (obj instanceof f) {
                int number = ((f) obj).getNumber();
                j();
                jsonWriter.value(number);
                return this;
            }
            String strName = ((Enum) obj).name();
            j();
            jsonWriter.value(strName);
            return this;
        }
        if (obj instanceof byte[]) {
            j();
            jsonWriter.value(Base64.encodeToString((byte[]) obj, 2));
            return this;
        }
        jsonWriter.beginArray();
        int i11 = 0;
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int length = iArr.length;
            while (i11 < length) {
                jsonWriter.value(iArr[i11]);
                i11++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i11 < length2) {
                long j11 = jArr[i11];
                j();
                jsonWriter.value(j11);
                i11++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i11 < length3) {
                jsonWriter.value(dArr[i11]);
                i11++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i11 < length4) {
                jsonWriter.value(zArr[i11]);
                i11++;
            }
        } else if (obj instanceof Number[]) {
            Number[] numberArr = (Number[]) obj;
            int length5 = numberArr.length;
            while (i11 < length5) {
                h(numberArr[i11]);
                i11++;
            }
        } else {
            Object[] objArr = (Object[]) obj;
            int length6 = objArr.length;
            while (i11 < length6) {
                h(objArr[i11]);
                i11++;
            }
        }
        jsonWriter.endArray();
        return this;
    }

    public final e i(Object obj, String str) throws IOException {
        boolean z5 = this.f32551f;
        JsonWriter jsonWriter = this.f32547b;
        if (z5) {
            if (obj == null) {
                return this;
            }
            j();
            jsonWriter.name(str);
            h(obj);
            return this;
        }
        j();
        jsonWriter.name(str);
        if (obj == null) {
            jsonWriter.nullValue();
            return this;
        }
        h(obj);
        return this;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void j() {
        if (!this.f32546a) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
    }
}
