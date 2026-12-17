package p1;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import n1.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f34080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f34081b;

    public d(TextView textView) {
        this.f34080a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i11, int i12, Spanned spanned, int i13, int i14) throws Throwable {
        TextView textView = this.f34080a;
        if (!textView.isInEditMode()) {
            int iB = j.a().b();
            if (iB != 0) {
                if (iB != 1) {
                    if (iB != 3) {
                    }
                } else if ((i14 != 0 || i13 != 0 || spanned.length() != 0 || charSequence != textView.getText()) && charSequence != null) {
                    if (i11 != 0 || i12 != charSequence.length()) {
                        charSequence = charSequence.subSequence(i11, i12);
                    }
                    charSequence = j.a().e(charSequence, 0, charSequence.length());
                }
            }
            j jVarA = j.a();
            if (this.f34081b == null) {
                this.f34081b = new c(textView, this);
            }
            jVarA.f(this.f34081b);
            return charSequence;
        }
        return charSequence;
    }
}
