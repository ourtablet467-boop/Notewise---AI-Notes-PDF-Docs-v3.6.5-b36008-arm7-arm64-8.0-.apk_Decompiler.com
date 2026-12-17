package p1;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import n1.j;
import p.m2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements TextWatcher {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EditText f34088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m2 f34089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34090d = true;

    public h(EditText editText) {
        this.f34088b = editText;
    }

    public static void a(EditText editText, int i11) {
        int length;
        if (i11 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            j jVarA = j.a();
            if (editableText == null) {
                length = 0;
            } else {
                jVarA.getClass();
                length = editableText.length();
            }
            jVarA.e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) throws Throwable {
        EditText editText = this.f34088b;
        if (!editText.isInEditMode() && this.f34090d && j.k != null && i12 <= i13 && (charSequence instanceof Spannable)) {
            int iB = j.a().b();
            if (iB != 0) {
                if (iB == 1) {
                    j.a().e((Spannable) charSequence, i11, i13 + i11);
                    return;
                } else if (iB != 3) {
                    return;
                }
            }
            j jVarA = j.a();
            if (this.f34089c == null) {
                this.f34089c = new m2(editText);
            }
            jVarA.f(this.f34089c);
        }
    }
}
