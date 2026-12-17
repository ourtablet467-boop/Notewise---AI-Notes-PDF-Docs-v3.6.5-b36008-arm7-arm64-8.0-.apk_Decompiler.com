package p60;

import io.realm.v1;
import o60.d;
import r60.e;
import r60.t;
import r60.u;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements u60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f34413a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(int i11) {
        this('*');
        switch (i11) {
            case 1:
                this('_');
                break;
            default:
                break;
        }
    }

    @Override // u60.a
    public final int a(d dVar, d dVar2) {
        if (dVar.f31554d || dVar2.f31553c) {
            int i11 = dVar2.f31558h;
            if (i11 % 3 != 0 && (dVar.f31558h + i11) % 3 == 0) {
                return 0;
            }
        }
        return (dVar.f31557g < 2 || dVar2.f31557g < 2) ? 1 : 2;
    }

    @Override // u60.a
    public final void b(u uVar, u uVar2, int i11) {
        String.valueOf(this.f34413a);
        v1 eVar = i11 == 1 ? new e() : new t();
        v1 v1Var = (v1) uVar.f23944f;
        while (v1Var != null && v1Var != uVar2) {
            v1 v1Var2 = (v1) v1Var.f23944f;
            eVar.d(v1Var);
            v1Var = v1Var2;
        }
        eVar.t();
        v1 v1Var3 = (v1) uVar.f23944f;
        eVar.f23944f = v1Var3;
        if (v1Var3 != null) {
            v1Var3.f23943e = eVar;
        }
        eVar.f23943e = uVar;
        uVar.f23944f = eVar;
        v1 v1Var4 = (v1) uVar.f23940b;
        eVar.f23940b = v1Var4;
        if (((v1) eVar.f23944f) == null) {
            v1Var4.f23942d = eVar;
        }
    }

    @Override // u60.a
    public final char c() {
        return this.f34413a;
    }

    @Override // u60.a
    public final int d() {
        return 1;
    }

    @Override // u60.a
    public final char e() {
        return this.f34413a;
    }

    public a(char c8) {
        this.f34413a = c8;
    }
}
