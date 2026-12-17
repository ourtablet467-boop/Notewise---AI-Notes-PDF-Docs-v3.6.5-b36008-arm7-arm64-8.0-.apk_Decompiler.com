package r60;

import io.realm.v1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends v1 {
    @Override // io.realm.v1
    public final v1 h() {
        return (a) ((v1) this.f23940b);
    }

    @Override // io.realm.v1
    public final void o(v1 v1Var) {
        if (!(v1Var instanceof a)) {
            throw new IllegalArgumentException("Parent of block must also be block (can not be inline)");
        }
        this.f23940b = v1Var;
    }
}
