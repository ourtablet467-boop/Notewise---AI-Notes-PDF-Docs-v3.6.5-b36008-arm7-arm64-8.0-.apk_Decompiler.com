package rh;

import oq.TPLH.OKzW;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f38183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f38184d;

    public static String a(int[] iArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('\"');
        for (int i11 : iArr) {
            l.b(i11, sb2);
        }
        sb2.append('\"');
        return sb2.toString();
    }

    public final String toString() {
        int i11 = this.f38181a;
        String str = OKzW.LJfyIAkfkZzgyc;
        switch (i11) {
            case 1:
                return "alt -> " + this.f38182b + ", " + this.f38183c;
            case 2:
                return "altmatch -> " + this.f38182b + ", " + this.f38183c;
            case 3:
                return "cap " + this.f38183c + str + this.f38182b;
            case 4:
                return "empty " + this.f38183c + str + this.f38182b;
            case 5:
                return "fail";
            case 6:
                return "match";
            case 7:
                return "nop -> " + this.f38182b;
            case 8:
                if (this.f38184d == null) {
                    return "rune <null>";
                }
                StringBuilder sb2 = new StringBuilder("rune ");
                sb2.append(a(this.f38184d));
                sb2.append((this.f38183c & 1) != 0 ? "/i" : "");
                sb2.append(str);
                sb2.append(this.f38182b);
                return sb2.toString();
            case 9:
                return "rune1 " + a(this.f38184d) + str + this.f38182b;
            case 10:
                return "any -> " + this.f38182b;
            case 11:
                return "anynotnl -> " + this.f38182b;
            default:
                throw new IllegalStateException("unhandled case in Inst.toString");
        }
    }
}
