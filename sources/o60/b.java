package o60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends t60.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r60.b f31543a = new r60.b();

    public static boolean h(f fVar, int i11) {
        CharSequence charSequence = fVar.f31563a;
        return fVar.f31569g < 4 && i11 < charSequence.length() && charSequence.charAt(i11) == '>';
    }

    @Override // t60.a
    public final r60.a d() {
        return this.f31543a;
    }

    @Override // t60.a
    public final nc.c g(f fVar) {
        char cCharAt;
        int i11 = fVar.f31567e;
        if (!h(fVar, i11)) {
            return null;
        }
        int i12 = fVar.f31565c + fVar.f31569g;
        int i13 = i12 + 1;
        CharSequence charSequence = fVar.f31563a;
        int i14 = i11 + 1;
        if (i14 < charSequence.length() && ((cCharAt = charSequence.charAt(i14)) == '\t' || cCharAt == ' ')) {
            i13 = i12 + 2;
        }
        return new nc.c(-1, i13, false);
    }
}
