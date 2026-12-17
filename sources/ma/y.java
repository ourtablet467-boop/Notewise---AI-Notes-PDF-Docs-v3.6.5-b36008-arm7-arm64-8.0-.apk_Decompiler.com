package ma;

import com.huawei.hms.network.embedded.va;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y extends t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t0 f29105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f29106d;

    public y(t0 t0Var, t0 t0Var2) {
        this.f29104b = 1;
        this.f29105c = t0Var;
        this.f29106d = t0Var2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ma.t0
    public boolean B(CharSequence charSequence) {
        switch (this.f29104b) {
            case 0:
                return this.f29105c.y(charSequence);
            default:
                return super.B(charSequence);
        }
    }

    @Override // ma.t0
    public final void j(BitSet bitSet) {
        switch (this.f29104b) {
            case 0:
                BitSet bitSet2 = new BitSet();
                this.f29105c.j(bitSet2);
                bitSet2.flip(0, va.f14034h);
                bitSet.or(bitSet2);
                break;
            default:
                this.f29105c.j(bitSet);
                ((t0) this.f29106d).j(bitSet);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ma.t0
    public final boolean t(char c8) {
        switch (this.f29104b) {
            case 0:
                return !this.f29105c.t(c8);
            default:
                return this.f29105c.t(c8) || ((t0) this.f29106d).t(c8);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        switch (this.f29104b) {
            case 0:
                return (String) this.f29106d;
            default:
                return n2.q.j("CharMatcher.or(", this.f29105c.toString(), ", ", ((t0) this.f29106d).toString(), ")");
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // ma.t0
    public boolean y(CharSequence charSequence) {
        switch (this.f29104b) {
            case 0:
                return this.f29105c.B(charSequence);
            default:
                return super.y(charSequence);
        }
    }

    public y(y yVar, h1 h1Var, String str) {
        this.f29104b = 0;
        this.f29106d = str;
        this.f29104b = 0;
        this.f29105c = h1Var;
    }
}
