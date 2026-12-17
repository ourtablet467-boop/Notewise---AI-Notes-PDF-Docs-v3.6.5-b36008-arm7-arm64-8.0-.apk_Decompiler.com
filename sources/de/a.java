package de;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16887c;

    public a(int i11, String str) {
        this.f16885a = 0;
        this.f16887c = i11;
        this.f16886b = str;
    }

    public String a(int i11) {
        return this.f16886b.substring(i11, this.f16887c);
    }

    public boolean b(char c8) {
        return this.f16886b.charAt(this.f16887c) == c8;
    }

    public boolean c(String str) {
        return g().startsWith(str);
    }

    public boolean d() {
        return this.f16887c < this.f16886b.length();
    }

    public int e() {
        return this.f16886b.codePointAt(this.f16887c);
    }

    public int f() {
        int iCodePointAt = this.f16886b.codePointAt(this.f16887c);
        this.f16887c = Character.charCount(iCodePointAt) + this.f16887c;
        return iCodePointAt;
    }

    public String g() {
        return this.f16886b.substring(this.f16887c);
    }

    public void h(int i11) {
        this.f16887c += i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String toString() {
        switch (this.f16885a) {
            case 1:
                return g();
            default:
                return super.toString();
        }
    }

    public a(String str) {
        this.f16885a = 1;
        this.f16887c = 0;
        this.f16886b = str;
    }
}
