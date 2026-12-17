package z60;

import android.graphics.Paint;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends h {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f47567j;
    public Object k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(w70.b bVar, w70.b bVar2, int i11) {
        super(bVar, bVar2);
        this.f47567j = i11;
    }

    @Override // z60.h
    public void a(int i11, h hVar) {
        switch (this.f47567j) {
            case 0:
                e(hVar);
                super.a(0, hVar);
                break;
            default:
                super.a(i11, hVar);
                break;
        }
    }

    @Override // z60.h
    public void b(h hVar) {
        switch (this.f47567j) {
            case 0:
                e(hVar);
                super.b(hVar);
                break;
            default:
                super.b(hVar);
                break;
        }
    }

    @Override // z60.h
    public final void c(w70.a aVar, float f10, float f11) {
        float f12;
        switch (this.f47567j) {
            case 0:
                this.f47545c = aVar.b();
                w70.b bVar = this.f47544b;
                if (bVar != null) {
                    aVar.f(bVar);
                    float f13 = this.f47547e;
                    float f14 = f11 - f13;
                    float f15 = this.f47546d;
                    float f16 = f13 + this.f47548f;
                    Paint paint = aVar.f44089b;
                    paint.setStyle(Paint.Style.FILL);
                    f12 = f10;
                    aVar.f44090c.drawRect(f12, f14, f10 + f15, f14 + f16, paint);
                } else {
                    f12 = f10;
                }
                w70.b bVar2 = this.f47543a;
                if (bVar2 == null) {
                    aVar.f(this.f47545c);
                } else {
                    aVar.f(bVar2);
                }
                for (h hVar : this.f47551i) {
                    hVar.c(aVar, f12, hVar.f47549g + f11);
                    f12 += hVar.f47546d;
                }
                aVar.f(this.f47545c);
                break;
            default:
                aVar.i(f10, f11);
                aVar.e(-1.0d, 1.0d);
                ((h) this.k).c(aVar, -this.f47546d, 0.0f);
                aVar.e(-1.0d, 1.0d);
                aVar.i(-f10, -f11);
                break;
        }
    }

    @Override // z60.h
    public final int d() {
        switch (this.f47567j) {
            case 0:
                LinkedList linkedList = this.f47551i;
                ListIterator listIterator = linkedList.listIterator(linkedList.size());
                int iD = -1;
                while (iD == -1 && listIterator.hasPrevious()) {
                    iD = ((h) listIterator.previous()).d();
                }
                return iD;
            default:
                return ((h) this.k).d();
        }
    }

    public void e(h hVar) {
        this.f47546d += hVar.f47546d;
        LinkedList linkedList = this.f47551i;
        this.f47547e = Math.max(linkedList.size() == 0 ? Float.NEGATIVE_INFINITY : this.f47547e, hVar.f47547e - hVar.f47549g);
        this.f47548f = Math.max(linkedList.size() != 0 ? this.f47548f : Float.NEGATIVE_INFINITY, hVar.f47548f + hVar.f47549g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(h hVar) {
        super(null, null);
        this.f47567j = 0;
        b(hVar);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(h hVar, float f10, int i11) {
        super(null, null);
        this.f47567j = 0;
        if (f10 != Float.POSITIVE_INFINITY) {
            float f11 = f10 - hVar.f47546d;
            if (f11 <= 0.0f) {
                e(hVar);
                super.b(hVar);
                return;
            }
            if (i11 == 2 || i11 == 5) {
                g0 g0Var = new g0(f11 / 2.0f, 0.0f, 0.0f, 0.0f);
                e(g0Var);
                super.b(g0Var);
                e(hVar);
                super.b(hVar);
                e(g0Var);
                super.b(g0Var);
                return;
            }
            if (i11 == 0) {
                e(hVar);
                super.b(hVar);
                g0 g0Var2 = new g0(f11, 0.0f, 0.0f, 0.0f);
                e(g0Var2);
                super.b(g0Var2);
                return;
            }
            if (i11 == 1) {
                g0 g0Var3 = new g0(f11, 0.0f, 0.0f, 0.0f);
                e(g0Var3);
                super.b(g0Var3);
                e(hVar);
                super.b(hVar);
                return;
            }
            e(hVar);
            super.b(hVar);
            return;
        }
        b(hVar);
    }
}
