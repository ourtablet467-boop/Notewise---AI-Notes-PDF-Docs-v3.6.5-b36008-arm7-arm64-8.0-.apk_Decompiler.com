package t4;

import android.view.View;
import android.widget.TextView;
import com.yygg.note.app.R;
import g5.s1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n extends s1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final TextView f39861u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final View f39862v;

    public n(View view) {
        super(view);
        this.f39861u = (TextView) view.findViewById(R.id.exo_text);
        this.f39862v = view.findViewById(R.id.exo_check);
    }
}
