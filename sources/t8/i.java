package t8;

import android.util.Base64;
import com.onesignal.common.IVU.hoJsJDhUUYm;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f40154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f40155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q8.d f40156c;

    public i(String str, byte[] bArr, q8.d dVar) {
        this.f40154a = str;
        this.f40155b = bArr;
        this.f40156c = dVar;
    }

    public static ko.n a() {
        ko.n nVar = new ko.n(17);
        nVar.f26608e = q8.d.f36681b;
        return nVar;
    }

    public final i b(q8.d dVar) {
        ko.n nVarA = a();
        nVarA.m(this.f40154a);
        if (dVar == null) {
            throw new NullPointerException("Null priority");
        }
        nVarA.f26608e = dVar;
        nVarA.f26607d = this.f40155b;
        return nVarA.c();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f40154a.equals(iVar.f40154a) && Arrays.equals(this.f40155b, iVar.f40155b) && this.f40156c.equals(iVar.f40156c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f40154a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f40155b)) * 1000003) ^ this.f40156c.hashCode();
    }

    public final String toString() {
        byte[] bArr = this.f40155b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb2 = new StringBuilder("TransportContext(");
        sb2.append(this.f40154a);
        sb2.append(", ");
        sb2.append(this.f40156c);
        sb2.append(", ");
        return a2.b.k(sb2, strEncodeToString, hoJsJDhUUYm.JgHARajOmaowVv);
    }
}
