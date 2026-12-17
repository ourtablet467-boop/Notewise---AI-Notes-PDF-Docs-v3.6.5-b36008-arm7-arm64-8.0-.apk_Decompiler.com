package p1;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import n1.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends n1.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f34078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f34079b;

    public c(TextView textView, d dVar) {
        this.f34078a = new WeakReference(textView);
        this.f34079b = new WeakReference(dVar);
    }

    @Override // n1.h
    public final void b() throws Throwable {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f34078a.get();
        InputFilter inputFilter = (InputFilter) this.f34079b.get();
        if (inputFilter != null) {
            if (textView != null && (filters = textView.getFilters()) != null) {
                for (InputFilter inputFilter2 : filters) {
                    if (inputFilter2 == inputFilter) {
                        if (!textView.isAttachedToWindow()) {
                            break;
                        }
                        CharSequence text = textView.getText();
                        j jVarA = j.a();
                        if (text == null) {
                            length = 0;
                        } else {
                            jVarA.getClass();
                            length = text.length();
                        }
                        CharSequence charSequenceE = jVarA.e(text, 0, length);
                        if (text != charSequenceE) {
                            int selectionStart = Selection.getSelectionStart(charSequenceE);
                            int selectionEnd = Selection.getSelectionEnd(charSequenceE);
                            textView.setText(charSequenceE);
                            if (!(charSequenceE instanceof Spannable)) {
                                break;
                            }
                            Spannable spannable = (Spannable) charSequenceE;
                            if (selectionStart >= 0 && selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionStart, selectionEnd);
                                return;
                            } else {
                                if (selectionStart < 0) {
                                    if (selectionEnd < 0) {
                                        break;
                                    }
                                    Selection.setSelection(spannable, selectionEnd);
                                    return;
                                }
                                Selection.setSelection(spannable, selectionStart);
                                return;
                            }
                        }
                        return;
                    }
                }
            }
        }
    }
}
