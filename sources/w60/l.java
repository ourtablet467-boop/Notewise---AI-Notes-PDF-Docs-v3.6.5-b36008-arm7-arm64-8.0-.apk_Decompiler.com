package w60;

import java.io.IOException;
import org.msgpack.core.MessagePacker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends b implements v60.g, v60.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f44083c = new l(new v60.i[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v60.i[] f44084b;

    public l(v60.i[] iVarArr) {
        this.f44084b = iVarArr;
    }

    public static void F(StringBuilder sb2, v60.i iVar) {
        if (((b) iVar).e().f42303b) {
            sb2.append(iVar.b());
        } else {
            sb2.append(iVar.toString());
        }
    }

    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        v60.i[] iVarArr = this.f44084b;
        messagePacker.packMapHeader(iVarArr.length / 2);
        for (v60.i iVar : iVarArr) {
            iVar.a(messagePacker);
        }
    }

    @Override // v60.i
    public final String b() {
        v60.i[] iVarArr = this.f44084b;
        if (iVarArr.length == 0) {
            return "{}";
        }
        StringBuilder sbC = z.d.c("{");
        v60.i iVar = iVarArr[0];
        if (((b) iVar).e().f42303b) {
            sbC.append(iVar.b());
        } else {
            a.F(sbC, iVar.toString());
        }
        sbC.append(":");
        sbC.append(iVarArr[1].b());
        for (int i11 = 2; i11 < iVarArr.length; i11 += 2) {
            sbC.append(",");
            v60.i iVar2 = iVarArr[i11];
            if (((b) iVar2).e().f42303b) {
                sbC.append(iVar2.b());
            } else {
                a.F(sbC, iVar2.toString());
            }
            sbC.append(":");
            sbC.append(iVarArr[i11 + 1].b());
        }
        sbC.append("}");
        return sbC.toString();
    }

    @Override // v60.i
    public final v60.j e() {
        return v60.j.MAP;
    }

    @Override // v60.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v60.i)) {
            return false;
        }
        v60.i iVar = (v60.i) obj;
        if (((b) iVar).e() != v60.j.MAP) {
            return false;
        }
        l lVarF = iVar.f();
        k kVar = new k(this.f44084b);
        lVarF.getClass();
        return kVar.equals(new k(lVarF.f44084b));
    }

    public final int hashCode() {
        int i11 = 0;
        int iHashCode = 0;
        while (true) {
            v60.i[] iVarArr = this.f44084b;
            if (i11 >= iVarArr.length) {
                return iHashCode;
            }
            iHashCode += iVarArr[i11 + 1].hashCode() ^ iVarArr[i11].hashCode();
            i11 += 2;
        }
    }

    public final String toString() {
        v60.i[] iVarArr = this.f44084b;
        if (iVarArr.length == 0) {
            return "{}";
        }
        StringBuilder sbC = z.d.c("{");
        F(sbC, iVarArr[0]);
        sbC.append(":");
        F(sbC, iVarArr[1]);
        for (int i11 = 2; i11 < iVarArr.length; i11 += 2) {
            sbC.append(",");
            F(sbC, iVarArr[i11]);
            sbC.append(":");
            F(sbC, iVarArr[i11 + 1]);
        }
        sbC.append("}");
        return sbC.toString();
    }

    @Override // w60.b
    /* JADX INFO: renamed from: C */
    public final l f() {
        return this;
    }

    @Override // w60.b, v60.i
    public final l f() {
        return this;
    }
}
