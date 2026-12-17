package y0;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x009a  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ae  */
    public static v0.g a(View view, v0.g gVar) {
        String strCoerceToStyledText;
        if (Log.isLoggable("ReceiveContent", 3)) {
            Objects.toString(gVar);
        }
        v0.f fVar = gVar.f41820a;
        if (fVar.a() == 2) {
            return gVar;
        }
        ClipData clipDataB = fVar.b();
        int iE = fVar.e();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z5 = false;
        for (int i11 = 0; i11 < clipDataB.getItemCount(); i11++) {
            ClipData.Item itemAt = clipDataB.getItemAt(i11);
            if ((iE & 1) != 0) {
                strCoerceToStyledText = itemAt.coerceToText(context);
                if (strCoerceToStyledText instanceof Spanned) {
                    strCoerceToStyledText = strCoerceToStyledText.toString();
                }
                if (strCoerceToStyledText == null) {
                    if (z5) {
                        editable.insert(Selection.getSelectionEnd(editable), "\n");
                        editable.insert(Selection.getSelectionEnd(editable), strCoerceToStyledText);
                    } else {
                        int selectionStart = Selection.getSelectionStart(editable);
                        int selectionEnd = Selection.getSelectionEnd(editable);
                        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
                        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                        Selection.setSelection(editable, iMax2);
                        editable.replace(iMax, iMax2, strCoerceToStyledText);
                        z5 = true;
                    }
                }
            } else {
                strCoerceToStyledText = itemAt.coerceToStyledText(context);
            }
            if (strCoerceToStyledText == null) {
                if (z5) {
                    int selectionStart2 = Selection.getSelectionStart(editable);
                    int selectionEnd2 = Selection.getSelectionEnd(editable);
                    int iMax3 = Math.max(0, Math.min(selectionStart2, selectionEnd2));
                    int iMax4 = Math.max(0, Math.max(selectionStart2, selectionEnd2));
                    Selection.setSelection(editable, iMax4);
                    editable.replace(iMax3, iMax4, strCoerceToStyledText);
                    z5 = true;
                } else {
                    editable.insert(Selection.getSelectionEnd(editable), "\n");
                    editable.insert(Selection.getSelectionEnd(editable), strCoerceToStyledText);
                }
            }
        }
        return null;
    }
}
