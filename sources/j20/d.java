package j20;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final JsonFactory f24484d = new JsonFactory();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final JsonGenerator f24485c;

    public d(OutputStream outputStream) {
        this.f24485c = f24484d.createGenerator(outputStream);
    }

    @Override // j20.k
    public final void A(b bVar, boolean z5) {
        this.f24485c.writeBooleanField(bVar.f24477d, z5);
    }

    @Override // j20.k
    public final void B(b bVar, byte[] bArr) {
        this.f24485c.writeBinaryField(bVar.f24477d, bArr);
    }

    @Override // j20.k
    public final void C0(b bVar, int i11) {
        this.f24485c.writeNumberField(bVar.f24477d, i11);
    }

    @Override // j20.k
    public final void D(b bVar, double d11) {
        this.f24485c.writeNumberField(bVar.f24477d, d11);
    }

    @Override // j20.k
    public final void I() {
        this.f24485c.writeEndObject();
    }

    @Override // j20.k
    public final void K0(b bVar, long j11) {
        this.f24485c.writeStringField(bVar.f24477d, Long.toString(j11));
    }

    @Override // j20.k
    public final void S0(b bVar, long j11) {
        this.f24485c.writeStringField(bVar.f24477d, Long.toString(j11));
    }

    @Override // j20.k
    public final void T0(String str, byte[] bArr) {
        this.f24485c.writeRaw(str);
    }

    @Override // j20.k
    public final void U0(b bVar, String str) {
        this.f24485c.writeStringField(bVar.f24477d, str);
    }

    @Override // j20.k
    public final void W0(b bVar, int i11) {
        this.f24485c.writeObjectFieldStart(bVar.f24477d);
    }

    @Override // j20.k
    public final void X0(b bVar) {
        this.f24485c.writeArrayFieldStart(bVar.f24477d);
    }

    @Override // j20.k
    public final void Y0(b bVar, int i11) {
        this.f24485c.writeStartObject();
    }

    @Override // j20.k
    public final void Z0(b bVar, String str, int i11, f fVar) {
        this.f24485c.writeFieldName(bVar.f24477d);
        this.f24485c.writeString(str);
    }

    @Override // j20.k
    public final void a1(b bVar, byte[] bArr) {
        this.f24485c.writeFieldName(bVar.f24477d);
        this.f24485c.writeString(new String(bArr, StandardCharsets.UTF_8));
    }

    @Override // j20.k
    public final void b1(b bVar, String str) {
        this.f24485c.writeStringField(bVar.f24477d, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f24485c.close();
    }

    @Override // j20.k
    public final void d1(b bVar, int i11) {
        this.f24485c.writeNumberField(bVar.f24477d, i11);
    }

    public final void e1(e eVar) {
        this.f24485c.writeStartObject();
        eVar.c(this);
        this.f24485c.writeEndObject();
    }

    @Override // j20.k
    public final void k(b bVar, List list) {
        this.f24485c.writeArrayFieldStart(bVar.f24477d);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e1((e) it.next());
        }
        this.f24485c.writeEndArray();
    }

    @Override // j20.k
    public final void s(b bVar, e[] eVarArr) {
        this.f24485c.writeArrayFieldStart(bVar.f24477d);
        for (e eVar : eVarArr) {
            e1(eVar);
        }
        this.f24485c.writeEndArray();
    }

    @Override // j20.k
    public final void t(b bVar, List list, m mVar, f fVar) {
        this.f24485c.writeArrayFieldStart(bVar.f24477d);
        for (int i11 = 0; i11 < list.size(); i11++) {
            Object obj = list.get(i11);
            this.f24485c.writeStartObject();
            mVar.b(this, obj, fVar);
            this.f24485c.writeEndObject();
        }
        this.f24485c.writeEndArray();
    }

    @Override // j20.k
    public final void v0() {
        this.f24485c.writeEndArray();
    }

    @Override // j20.k
    public final void w0() {
        this.f24485c.writeEndObject();
    }

    @Override // j20.k
    public final void x0(b bVar, a aVar) {
        this.f24485c.writeNumberField(bVar.f24477d, aVar.f24472a);
    }
}
