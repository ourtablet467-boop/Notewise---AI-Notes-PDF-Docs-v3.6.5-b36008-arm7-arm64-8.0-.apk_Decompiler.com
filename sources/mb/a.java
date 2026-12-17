package mb;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import oa.md;
import ub.n;
import ub.o;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends md {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29131b;

    public /* synthetic */ a(Object obj, int i11) {
        this.f29130a = i11;
        this.f29131b = obj;
    }

    private final void c(int i11) {
    }

    @Override // oa.md
    public final void a(int i11) {
        switch (this.f29130a) {
            case 0:
                break;
            default:
                o oVar = (o) this.f29131b;
                oVar.f41102e = true;
                n nVar = (n) oVar.f41103f.get();
                if (nVar != null) {
                    nVar.a();
                }
                break;
        }
    }

    @Override // oa.md
    public final void b(Typeface typeface, boolean z5) {
        switch (this.f29130a) {
            case 0:
                Chip chip = (Chip) this.f29131b;
                e eVar = chip.f8889f;
                chip.setText(eVar.f29146l1 ? eVar.f29149n0 : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z5) {
                    o oVar = (o) this.f29131b;
                    oVar.f41102e = true;
                    n nVar = (n) oVar.f41103f.get();
                    if (nVar != null) {
                        nVar.a();
                    }
                }
                break;
        }
    }
}
