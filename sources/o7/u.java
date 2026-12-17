package o7;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Appendable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Appendable f31766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31767c = true;

    public u(Appendable appendable) {
        this.f31766b = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c8) throws IOException {
        boolean z5 = this.f31767c;
        Appendable appendable = this.f31766b;
        boolean z11 = false;
        if (z5) {
            this.f31767c = false;
            appendable.append("  ");
        }
        if (c8 == '\n') {
            z11 = true;
        }
        this.f31767c = z11;
        appendable.append(c8);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i11, int i12) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z5 = this.f31767c;
        Appendable appendable = this.f31766b;
        boolean z11 = false;
        if (z5) {
            this.f31767c = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i12 - 1) == '\n') {
            z11 = true;
        }
        this.f31767c = z11;
        appendable.append(charSequence, i11, i12);
        return this;
    }
}
