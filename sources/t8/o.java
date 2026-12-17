package t8;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o implements q8.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f40162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f40163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f40164c;

    public o(Set set, i iVar, q qVar) {
        this.f40162a = set;
        this.f40163b = iVar;
        this.f40164c = qVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final p a(String str, q8.c cVar, q8.e eVar) {
        Set set = this.f40162a;
        if (set.contains(cVar)) {
            return new p(this.f40163b, str, cVar, eVar, this.f40164c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", cVar, set));
    }
}
