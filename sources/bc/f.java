package bc;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.android.material.search.SearchView;
import v0.q0;
import v0.w1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SearchView f2621c;

    public /* synthetic */ f(SearchView searchView, int i11) {
        this.f2620b = i11;
        this.f2621c = searchView;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Runnable
    public final void run() {
        w1 w1VarG;
        w1 w1VarG2;
        switch (this.f2620b) {
            case 0:
                SearchView searchView = this.f2621c;
                EditText editText = searchView.f9072l;
                if (editText.requestFocus()) {
                    editText.sendAccessibilityEvent(8);
                }
                if (searchView.B && (w1VarG = q0.g(editText)) != null) {
                    w1VarG.f41918a.f(8);
                } else {
                    ((InputMethodManager) editText.getContext().getSystemService(InputMethodManager.class)).showSoftInput(editText, 1);
                }
                break;
            case 1:
                this.f2621c.l();
                break;
            case 2:
                SearchView searchView2 = this.f2621c;
                EditText editText2 = searchView2.f9072l;
                editText2.clearFocus();
                if (searchView2.B && (w1VarG2 = q0.g(editText2)) != null) {
                    w1VarG2.f41918a.a(8);
                } else {
                    InputMethodManager inputMethodManager = (InputMethodManager) editText2.getContext().getSystemService(InputMethodManager.class);
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                    }
                }
                break;
            default:
                this.f2621c.j();
                break;
        }
    }
}
