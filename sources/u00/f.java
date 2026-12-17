package u00;

import android.graphics.Rect;
import android.text.Spanned;
import android.widget.TextView;
import com.yygg.note.app.R;
import jc.x;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p00.f f40640a = new p00.f("image-destination");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p00.f f40641b = new p00.f("image-replacement-text-is-link");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p00.f f40642c = new p00.f("image-size");

    public static e[] b(TextView textView) {
        CharSequence text = textView.getText();
        int length = text != null ? text.length() : 0;
        if (length == 0 || !(text instanceof Spanned)) {
            return null;
        }
        return (e[]) ((Spanned) text).getSpans(0, length, e.class);
    }

    public static void e(TextView textView) {
        Integer num = (Integer) textView.getTag(R.id.markwon_drawables_scheduler_last_text_hashcode);
        int iHashCode = textView.getText().hashCode();
        if (num == null || num.intValue() != iHashCode) {
            textView.setTag(R.id.markwon_drawables_scheduler_last_text_hashcode, Integer.valueOf(iHashCode));
            e[] eVarArrB = b(textView);
            if (eVarArrB == null || eVarArrB.length <= 0) {
                return;
            }
            if (textView.getTag(R.id.markwon_drawables_scheduler) == null) {
                eb.b bVar = new eb.b(textView, 7);
                textView.addOnAttachStateChangeListener(bVar);
                textView.setTag(R.id.markwon_drawables_scheduler, bVar);
            }
            x xVar = new x(textView, 12);
            for (e eVar : eVarArrB) {
                b bVar2 = eVar.f40635c;
                bVar2.c(new d(textView, xVar, bVar2.getBounds()));
            }
        }
    }

    public static void f(TextView textView) {
        if (textView.getTag(R.id.markwon_drawables_scheduler_last_text_hashcode) == null) {
            return;
        }
        textView.setTag(R.id.markwon_drawables_scheduler_last_text_hashcode, null);
        e[] eVarArrB = b(textView);
        if (eVarArrB == null || eVarArrB.length <= 0) {
            return;
        }
        for (e eVar : eVarArrB) {
            eVar.f40635c.c(null);
        }
    }

    public abstract void a(b bVar);

    public abstract void c(b bVar);

    public abstract Rect d(b bVar);
}
