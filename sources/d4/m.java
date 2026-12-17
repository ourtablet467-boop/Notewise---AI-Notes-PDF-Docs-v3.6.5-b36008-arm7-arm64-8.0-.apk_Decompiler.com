package d4;

import j3.a0;
import j3.y;
import j3.z;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n[] f16469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16470c;

    public m(long j11, n[] nVarArr, int i11) {
        this.f16468a = j11;
        this.f16469b = nVarArr;
        this.f16470c = i11;
    }

    @Override // j3.z
    public final boolean c() {
        return true;
    }

    @Override // j3.z
    public final y e(long j11) {
        long j12;
        long jMin;
        long j13;
        long j14;
        long j15;
        int iB;
        long j16 = j11;
        n[] nVarArr = this.f16469b;
        int length = nVarArr.length;
        a0 a0Var = a0.f24552c;
        if (length == 0) {
            return new y(a0Var, a0Var);
        }
        int i11 = this.f16470c;
        int i12 = -1;
        if (i11 != -1) {
            w wVar = nVarArr[i11].f16472b;
            int iA = wVar.a(j16);
            if (iA == -1) {
                iA = wVar.b(j16);
            }
            long[] jArr = wVar.f16545c;
            long[] jArr2 = wVar.f16548f;
            if (iA == -1) {
                return new y(a0Var, a0Var);
            }
            long j17 = jArr2[iA];
            j12 = jArr[iA];
            if (j17 >= j16 || iA >= wVar.f16544b - 1 || (iB = wVar.b(j16)) == -1 || iB == iA) {
                j15 = -1;
                j13 = -9223372036854775807L;
            } else {
                j13 = jArr2[iB];
                j15 = jArr[iB];
            }
            jMin = j15;
            j16 = j17;
        } else {
            j12 = LongCompanionObject.MAX_VALUE;
            jMin = -1;
            j13 = -9223372036854775807L;
        }
        int i13 = 0;
        long jMin2 = j12;
        while (i13 < nVarArr.length) {
            if (i13 != i11) {
                w wVar2 = nVarArr[i13].f16472b;
                long[] jArr3 = wVar2.f16545c;
                int iA2 = wVar2.a(j16);
                if (iA2 == i12) {
                    iA2 = wVar2.b(j16);
                }
                if (iA2 != i12) {
                    jMin2 = Math.min(jArr3[iA2], jMin2);
                }
                if (j13 != -9223372036854775807L) {
                    int iA3 = wVar2.a(j14);
                    if (iA3 == -1) {
                        j14 = j13;
                        iA3 = wVar2.b(j14);
                    }
                    if (iA3 == -1) {
                        j13 = j14;
                    } else {
                        j13 = j14;
                        jMin = Math.min(jArr3[iA3], jMin);
                    }
                }
            } else {
                j13 = j13;
            }
            i13++;
            j13 = j13;
            i12 = -1;
        }
        long j18 = j13;
        a0 a0Var2 = new a0(j16, jMin2);
        return j18 == -9223372036854775807L ? new y(a0Var2, a0Var2) : new y(a0Var2, new a0(j18, jMin));
    }

    @Override // j3.z
    public final long g() {
        return this.f16468a;
    }
}
