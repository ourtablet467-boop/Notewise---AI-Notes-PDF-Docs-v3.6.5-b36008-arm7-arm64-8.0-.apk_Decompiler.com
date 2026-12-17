package w60;

import com.huawei.hms.network.embedded.i7;
import fk.XuY.lBAtoRHGDs;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import org.msgpack.core.MessagePacker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends b implements v60.g, v60.i, Iterable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f44068c = new d(new v60.i[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v60.i[] f44069b;

    public d(v60.i[] iVarArr) {
        this.f44069b = iVarArr;
    }

    @Override // v60.i
    public final void a(MessagePacker messagePacker) throws IOException {
        v60.i[] iVarArr = this.f44069b;
        messagePacker.packArrayHeader(iVarArr.length);
        for (v60.i iVar : iVarArr) {
            iVar.a(messagePacker);
        }
    }

    @Override // w60.b, v60.i
    public final d d() {
        return this;
    }

    @Override // v60.i
    public final v60.j e() {
        return v60.j.ARRAY;
    }

    @Override // v60.i
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v60.i) {
            v60.i iVar = (v60.i) obj;
            boolean z5 = iVar instanceof d;
            v60.i[] iVarArr = this.f44069b;
            if (z5) {
                return Arrays.equals(iVarArr, ((d) iVar).f44069b);
            }
            if (((b) iVar).e() == v60.j.ARRAY) {
                d dVarD = iVar.d();
                if (iVarArr.length == dVarD.f44069b.length) {
                    Iterator it = dVarD.iterator();
                    for (v60.i iVar2 : iVarArr) {
                        c cVar = (c) it;
                        if (cVar.hasNext() && iVar2.equals(cVar.next())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 1;
        int i11 = 0;
        while (true) {
            v60.i[] iVarArr = this.f44069b;
            if (i11 >= iVarArr.length) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 31) + iVarArr[i11].hashCode();
            i11++;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.f44069b, 0);
    }

    @Override // w60.b
    /* JADX INFO: renamed from: r */
    public final d d() {
        return this;
    }

    public final String toString() {
        v60.i[] iVarArr = this.f44069b;
        if (iVarArr.length == 0) {
            return i7.f12444n;
        }
        StringBuilder sb2 = new StringBuilder("[");
        v60.i iVar = iVarArr[0];
        if (((b) iVar).e().f42303b) {
            sb2.append(iVar.b());
        } else {
            sb2.append(iVar.toString());
        }
        for (int i11 = 1; i11 < iVarArr.length; i11++) {
            sb2.append(",");
            v60.i iVar2 = iVarArr[i11];
            if (((b) iVar2).e().f42303b) {
                sb2.append(iVar2.b());
            } else {
                sb2.append(iVar2.toString());
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // v60.i
    public final String b() {
        v60.i[] iVarArr = this.f44069b;
        if (iVarArr.length == 0) {
            return i7.f12444n;
        }
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(iVarArr[0].b());
        for (int i11 = 1; i11 < iVarArr.length; i11++) {
            sb2.append(",");
            sb2.append(iVarArr[i11].b());
        }
        sb2.append(lBAtoRHGDs.WjncWjfdxAMaEh);
        return sb2.toString();
    }
}
