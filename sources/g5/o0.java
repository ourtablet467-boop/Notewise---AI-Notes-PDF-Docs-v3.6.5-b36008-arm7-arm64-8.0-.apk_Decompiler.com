package g5;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20129d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o0(androidx.recyclerview.widget.a aVar, int i11) {
        super(aVar);
        this.f20129d = i11;
    }

    @Override // g5.p0
    public final int d(View view) {
        int iE;
        int i11;
        switch (this.f20129d) {
            case 0:
                d1 d1Var = (d1) view.getLayoutParams();
                ((androidx.recyclerview.widget.a) this.f20151b).getClass();
                iE = androidx.recyclerview.widget.a.E(view);
                i11 = ((ViewGroup.MarginLayoutParams) d1Var).rightMargin;
                break;
            default:
                d1 d1Var2 = (d1) view.getLayoutParams();
                ((androidx.recyclerview.widget.a) this.f20151b).getClass();
                iE = androidx.recyclerview.widget.a.z(view);
                i11 = ((ViewGroup.MarginLayoutParams) d1Var2).bottomMargin;
                break;
        }
        return iE + i11;
    }

    @Override // g5.p0
    public final int e(View view) {
        int iD;
        int i11;
        switch (this.f20129d) {
            case 0:
                d1 d1Var = (d1) view.getLayoutParams();
                ((androidx.recyclerview.widget.a) this.f20151b).getClass();
                iD = androidx.recyclerview.widget.a.D(view) + ((ViewGroup.MarginLayoutParams) d1Var).leftMargin;
                i11 = ((ViewGroup.MarginLayoutParams) d1Var).rightMargin;
                break;
            default:
                d1 d1Var2 = (d1) view.getLayoutParams();
                ((androidx.recyclerview.widget.a) this.f20151b).getClass();
                iD = androidx.recyclerview.widget.a.C(view) + ((ViewGroup.MarginLayoutParams) d1Var2).topMargin;
                i11 = ((ViewGroup.MarginLayoutParams) d1Var2).bottomMargin;
                break;
        }
        return iD + i11;
    }

    @Override // g5.p0
    public final int f(View view) {
        int iC;
        int i11;
        switch (this.f20129d) {
            case 0:
                d1 d1Var = (d1) view.getLayoutParams();
                ((androidx.recyclerview.widget.a) this.f20151b).getClass();
                iC = androidx.recyclerview.widget.a.C(view) + ((ViewGroup.MarginLayoutParams) d1Var).topMargin;
                i11 = ((ViewGroup.MarginLayoutParams) d1Var).bottomMargin;
                break;
            default:
                d1 d1Var2 = (d1) view.getLayoutParams();
                ((androidx.recyclerview.widget.a) this.f20151b).getClass();
                iC = androidx.recyclerview.widget.a.D(view) + ((ViewGroup.MarginLayoutParams) d1Var2).leftMargin;
                i11 = ((ViewGroup.MarginLayoutParams) d1Var2).rightMargin;
                break;
        }
        return iC + i11;
    }

    @Override // g5.p0
    public final int g(View view) {
        int iB;
        int i11;
        switch (this.f20129d) {
            case 0:
                d1 d1Var = (d1) view.getLayoutParams();
                ((androidx.recyclerview.widget.a) this.f20151b).getClass();
                iB = androidx.recyclerview.widget.a.B(view);
                i11 = ((ViewGroup.MarginLayoutParams) d1Var).leftMargin;
                break;
            default:
                d1 d1Var2 = (d1) view.getLayoutParams();
                ((androidx.recyclerview.widget.a) this.f20151b).getClass();
                iB = androidx.recyclerview.widget.a.F(view);
                i11 = ((ViewGroup.MarginLayoutParams) d1Var2).topMargin;
                break;
        }
        return iB - i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.p0
    public final int h() {
        switch (this.f20129d) {
            case 0:
                return ((androidx.recyclerview.widget.a) this.f20151b).f1278n;
            default:
                return ((androidx.recyclerview.widget.a) this.f20151b).f1279o;
        }
    }

    @Override // g5.p0
    public final int i() {
        int i11;
        int iJ;
        switch (this.f20129d) {
            case 0:
                androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) this.f20151b;
                i11 = aVar.f1278n;
                iJ = aVar.J();
                break;
            default:
                androidx.recyclerview.widget.a aVar2 = (androidx.recyclerview.widget.a) this.f20151b;
                i11 = aVar2.f1279o;
                iJ = aVar2.H();
                break;
        }
        return i11 - iJ;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.p0
    public final int j() {
        switch (this.f20129d) {
            case 0:
                return ((androidx.recyclerview.widget.a) this.f20151b).J();
            default:
                return ((androidx.recyclerview.widget.a) this.f20151b).H();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.p0
    public final int k() {
        switch (this.f20129d) {
            case 0:
                return ((androidx.recyclerview.widget.a) this.f20151b).f1276l;
            default:
                return ((androidx.recyclerview.widget.a) this.f20151b).f1277m;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.p0
    public final int l() {
        switch (this.f20129d) {
            case 0:
                return ((androidx.recyclerview.widget.a) this.f20151b).f1277m;
            default:
                return ((androidx.recyclerview.widget.a) this.f20151b).f1276l;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.p0
    public final int m() {
        switch (this.f20129d) {
            case 0:
                return ((androidx.recyclerview.widget.a) this.f20151b).I();
            default:
                return ((androidx.recyclerview.widget.a) this.f20151b).K();
        }
    }

    @Override // g5.p0
    public final int n() {
        int I;
        int iJ;
        switch (this.f20129d) {
            case 0:
                androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) this.f20151b;
                I = aVar.f1278n - aVar.I();
                iJ = aVar.J();
                break;
            default:
                androidx.recyclerview.widget.a aVar2 = (androidx.recyclerview.widget.a) this.f20151b;
                I = aVar2.f1279o - aVar2.K();
                iJ = aVar2.H();
                break;
        }
        return I - iJ;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.p0
    public final int p(View view) {
        switch (this.f20129d) {
            case 0:
                androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) this.f20151b;
                Rect rect = (Rect) this.f20152c;
                aVar.O(view, rect);
                return rect.right;
            default:
                androidx.recyclerview.widget.a aVar2 = (androidx.recyclerview.widget.a) this.f20151b;
                Rect rect2 = (Rect) this.f20152c;
                aVar2.O(view, rect2);
                return rect2.bottom;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.p0
    public final int q(View view) {
        switch (this.f20129d) {
            case 0:
                androidx.recyclerview.widget.a aVar = (androidx.recyclerview.widget.a) this.f20151b;
                Rect rect = (Rect) this.f20152c;
                aVar.O(view, rect);
                return rect.left;
            default:
                androidx.recyclerview.widget.a aVar2 = (androidx.recyclerview.widget.a) this.f20151b;
                Rect rect2 = (Rect) this.f20152c;
                aVar2.O(view, rect2);
                return rect2.top;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // g5.p0
    public final void r(int i11) {
        switch (this.f20129d) {
            case 0:
                ((androidx.recyclerview.widget.a) this.f20151b).T(i11);
                break;
            default:
                ((androidx.recyclerview.widget.a) this.f20151b).U(i11);
                break;
        }
    }
}
