package x00;

import io.realm.v1;
import r60.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44780e;

    @Override // x00.h
    public final v1 b() {
        switch (this.f44780e) {
            case 0:
                int i11 = this.f44787d + 1;
                this.f44787d = i11;
                if (c() != '[') {
                    return null;
                }
                this.f44787d++;
                u uVarF = f("![");
                i iVar = this.f44784a;
                o60.c cVar = iVar.f44801j;
                o60.c cVar2 = new o60.c(uVarF, i11, cVar, iVar.f44800i, true);
                if (cVar != null) {
                    cVar.f31550g = true;
                }
                iVar.f44801j = cVar2;
                return uVarF;
            default:
                int i12 = this.f44787d;
                this.f44787d = i12 + 1;
                u uVarF2 = f("[");
                i iVar2 = this.f44784a;
                o60.c cVar3 = iVar2.f44801j;
                o60.c cVar4 = new o60.c(uVarF2, i12, cVar3, iVar2.f44800i, false);
                if (cVar3 != null) {
                    cVar3.f31550g = true;
                }
                iVar2.f44801j = cVar4;
                return uVarF2;
        }
    }

    @Override // x00.h
    public final char d() {
        switch (this.f44780e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
