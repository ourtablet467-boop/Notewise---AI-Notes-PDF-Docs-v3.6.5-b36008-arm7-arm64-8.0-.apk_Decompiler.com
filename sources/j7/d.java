package j7;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f24908b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, int i11) {
        super(i11);
        this.f24908b = eVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.io.ByteArrayOutputStream
    public final String toString() {
        int i11 = ((ByteArrayOutputStream) this).count;
        if (i11 > 0 && ((ByteArrayOutputStream) this).buf[i11 - 1] == 13) {
            i11--;
        }
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, i11, this.f24908b.f24910c.name());
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }
}
