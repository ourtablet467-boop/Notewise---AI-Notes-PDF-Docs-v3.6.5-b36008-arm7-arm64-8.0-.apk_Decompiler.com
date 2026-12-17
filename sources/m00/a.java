package m00;

import com.google.protobuf.e2;
import com.google.protobuf.t;
import com.google.protobuf.v;
import com.google.protobuf.w1;
import f00.h0;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends InputStream implements h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w1 f28210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e2 f28211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteArrayInputStream f28212d;

    public a(w1 w1Var, e2 e2Var) {
        this.f28210b = w1Var;
        this.f28211c = e2Var;
    }

    @Override // java.io.InputStream
    public final int available() {
        w1 w1Var = this.f28210b;
        if (w1Var != null) {
            return w1Var.getSerializedSize();
        }
        ByteArrayInputStream byteArrayInputStream = this.f28212d;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // java.io.InputStream
    public final int read() {
        if (this.f28210b != null) {
            this.f28212d = new ByteArrayInputStream(this.f28210b.toByteArray());
            this.f28210b = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f28212d;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        w1 w1Var = this.f28210b;
        if (w1Var != null) {
            int serializedSize = w1Var.getSerializedSize();
            if (serializedSize == 0) {
                this.f28210b = null;
                this.f28212d = null;
                return -1;
            }
            if (i12 >= serializedSize) {
                Logger logger = v.f10013d;
                t tVar = new t(bArr, i11, serializedSize);
                this.f28210b.writeTo(tVar);
                if (tVar.Z() == 0) {
                    this.f28210b = null;
                    this.f28212d = null;
                    return serializedSize;
                }
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            this.f28212d = new ByteArrayInputStream(this.f28210b.toByteArray());
            this.f28210b = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f28212d;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i11, i12);
        }
        return -1;
    }
}
