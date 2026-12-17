package ao;

import java.util.List;
import uc.f1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class l extends v {
    public static final String COLLECTION_NAME = "ocrResult";
    private re.d data;
    private String noteId;
    private Integer ocrFailureReason;
    private List<String> ocrLanguages;
    private int ocrStatus;
    private String ownerId;
    private String pageId;
    private String pdfId;
    private Integer pdfPageNumber;
    private int type;

    public l() {
        int i11 = f1.f41183c;
        this.ocrLanguages = w3.f41348e;
    }

    public re.d getData() {
        return this.data;
    }

    public String getNoteId() {
        return this.noteId;
    }

    public Integer getOcrFailureReason() {
        return this.ocrFailureReason;
    }

    public List<String> getOcrLanguages() {
        return this.ocrLanguages;
    }

    public int getOcrStatus() {
        return this.ocrStatus;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getPageId() {
        return this.pageId;
    }

    public String getPdfId() {
        return this.pdfId;
    }

    public Integer getPdfPageNumber() {
        return this.pdfPageNumber;
    }

    public int getType() {
        return this.type;
    }

    public void setData(re.d dVar) {
        this.data = dVar;
    }

    public void setNoteId(String str) {
        this.noteId = str;
    }

    public void setOcrFailureReason(Integer num) {
        this.ocrFailureReason = num;
    }

    public void setOcrLanguages(List<String> list) {
        this.ocrLanguages = list;
    }

    public void setOcrStatus(int i11) {
        this.ocrStatus = i11;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setPageId(String str) {
        this.pageId = str;
    }

    public void setPdfId(String str) {
        this.pdfId = str;
    }

    public void setPdfPageNumber(Integer num) {
        this.pdfPageNumber = num;
    }

    public void setType(int i11) {
        this.type = i11;
    }
}
