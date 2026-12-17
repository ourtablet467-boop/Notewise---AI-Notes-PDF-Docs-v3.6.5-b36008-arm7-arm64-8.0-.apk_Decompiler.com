package p00;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Appendable, CharSequence {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayDeque f34072c = new ArrayDeque(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f34071b = new StringBuilder((CharSequence) "");

    public k() {
        b(0, "");
    }

    public static void c(k kVar, Object obj, int i11, int i12) {
        if (obj != null) {
            if (!obj.getClass().isArray()) {
                kVar.f34072c.push(new i(obj, i11, i12, 33));
                return;
            }
            for (Object obj2 : (Object[]) obj) {
                c(kVar, obj2, i11, i12);
            }
        }
    }

    public final void a(char c8) {
        this.f34071b.append(c8);
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c8) {
        this.f34071b.append(c8);
        return this;
    }

    public final void b(int i11, CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            boolean z5 = spanned instanceof j;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int length = spans != null ? spans.length : 0;
            if (length > 0) {
                ArrayDeque arrayDeque = this.f34072c;
                if (!z5) {
                    for (int i12 = 0; i12 < length; i12++) {
                        Object obj = spans[i12];
                        arrayDeque.push(new i(obj, spanned.getSpanStart(obj) + i11, spanned.getSpanEnd(obj) + i11, spanned.getSpanFlags(obj)));
                    }
                    return;
                }
                for (int i13 = length - 1; i13 >= 0; i13--) {
                    Object obj2 = spans[i13];
                    arrayDeque.push(new i(obj2, spanned.getSpanStart(obj2) + i11, spanned.getSpanEnd(obj2) + i11, spanned.getSpanFlags(obj2)));
                }
            }
        }
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i11) {
        return this.f34071b.charAt(i11);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f34071b.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i11, int i12) {
        List<i> listUnmodifiableList;
        int i13;
        StringBuilder sb2 = this.f34071b;
        int length = sb2.length();
        if (i12 <= i11 || i11 < 0 || i12 > length) {
            listUnmodifiableList = Collections.EMPTY_LIST;
        } else {
            ArrayDeque arrayDeque = this.f34072c;
            if (i11 == 0 && length == i12) {
                ArrayList arrayList = new ArrayList(arrayDeque);
                Collections.reverse(arrayList);
                listUnmodifiableList = Collections.unmodifiableList(arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList(0);
                Iterator itDescendingIterator = arrayDeque.descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    i iVar = (i) itDescendingIterator.next();
                    int i14 = iVar.f34068b;
                    if ((i14 >= i11 && i14 < i12) || (((i13 = iVar.f34069c) <= i12 && i13 > i11) || (i14 < i11 && i13 > i12))) {
                        arrayList2.add(iVar);
                    }
                }
                listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            return sb2.subSequence(i11, i12);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb2.subSequence(i11, i12));
        int length2 = spannableStringBuilder.length();
        for (i iVar2 : listUnmodifiableList) {
            int iMax = Math.max(0, iVar2.f34068b - i11);
            spannableStringBuilder.setSpan(iVar2.f34067a, iMax, Math.min(length2, (iVar2.f34069c - iVar2.f34068b) + iMax), iVar2.f34070d);
        }
        return spannableStringBuilder;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f34071b.toString();
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i11, int i12) {
        CharSequence charSequenceSubSequence = charSequence.subSequence(i11, i12);
        StringBuilder sb2 = this.f34071b;
        b(sb2.length(), charSequenceSubSequence);
        sb2.append(charSequenceSubSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        StringBuilder sb2 = this.f34071b;
        b(sb2.length(), charSequence);
        sb2.append(charSequence);
        return this;
    }
}
