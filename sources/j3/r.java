package j3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class r implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f24640c;

    public /* synthetic */ r(Object obj, long j11, int i11) {
        this.f24638a = i11;
        this.f24640c = obj;
        this.f24639b = j11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // j3.z
    public final boolean c() {
        switch (this.f24638a) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // j3.z
    public final y e(long j11) {
        switch (this.f24638a) {
            case 0:
                s sVar = (s) this.f24640c;
                sVar.k.getClass();
                gf.h hVar = sVar.k;
                long[] jArr = (long[]) hVar.f20505c;
                long[] jArr2 = (long[]) hVar.f20506d;
                int iE = n2.d0.e(jArr, n2.d0.i((((long) sVar.f24645e) * j11) / 1000000, 0L, sVar.f24650j - 1), false);
                long j12 = iE == -1 ? 0L : jArr[iE];
                long j13 = iE != -1 ? jArr2[iE] : 0L;
                int i11 = sVar.f24645e;
                long j14 = (j12 * 1000000) / ((long) i11);
                long j15 = this.f24639b;
                a0 a0Var = new a0(j14, j13 + j15);
                if (j14 == j11 || iE == jArr.length - 1) {
                    return new y(a0Var, a0Var);
                }
                int i12 = iE + 1;
                return new y(a0Var, new a0((jArr[i12] * 1000000) / ((long) i11), j15 + jArr2[i12]));
            case 1:
                return (y) this.f24640c;
            default:
                l3.b bVar = (l3.b) this.f24640c;
                y yVarB = bVar.f27059i[0].b(j11);
                int i13 = 1;
                while (true) {
                    l3.e[] eVarArr = bVar.f27059i;
                    if (i13 >= eVarArr.length) {
                        return yVarB;
                    }
                    y yVarB2 = eVarArr[i13].b(j11);
                    if (yVarB2.f24680a.f24554b < yVarB.f24680a.f24554b) {
                        yVarB = yVarB2;
                    }
                    i13++;
                }
                break;
        }
    }

    @Override // j3.z
    public final long g() {
        switch (this.f24638a) {
            case 0:
                return ((s) this.f24640c).b();
            case 1:
                return this.f24639b;
            default:
                return this.f24639b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(long j11) {
        this(j11, 0L);
        this.f24638a = 1;
    }

    public r(long j11, long j12) {
        this.f24638a = 1;
        this.f24639b = j11;
        a0 a0Var = j12 == 0 ? a0.f24552c : new a0(0L, j12);
        this.f24640c = new y(a0Var, a0Var);
    }
}
