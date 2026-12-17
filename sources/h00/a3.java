package h00;

import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a3 extends OutputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f20927b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i00.t f20928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f20929d;

    public a3(b3 b3Var) {
        this.f20929d = b3Var;
    }

    @Override // java.io.OutputStream
    public final void write(int i11) {
        i00.t tVar = this.f20928c;
        if (tVar == null || tVar.f22861b <= 0) {
            write(new byte[]{(byte) i11}, 0, 1);
            return;
        }
        tVar.f22860a.V0((byte) i11);
        tVar.f22861b--;
        tVar.f22862c++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i11, int i12) {
        dc.f fVar = this.f20929d.f20968h;
        i00.t tVar = this.f20928c;
        ArrayList arrayList = this.f20927b;
        if (tVar == null) {
            fVar.getClass();
            i00.t tVarG = dc.f.g(i12);
            this.f20928c = tVarG;
            arrayList.add(tVarG);
        }
        while (i12 > 0) {
            int iMin = Math.min(i12, this.f20928c.f22861b);
            if (iMin == 0) {
                int iMax = Math.max(i12, this.f20928c.f22862c * 2);
                fVar.getClass();
                i00.t tVarG2 = dc.f.g(iMax);
                this.f20928c = tVarG2;
                arrayList.add(tVarG2);
            } else {
                this.f20928c.a(bArr, i11, iMin);
                i11 += iMin;
                i12 -= iMin;
            }
        }
    }
}
