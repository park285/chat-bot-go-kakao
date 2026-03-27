package eu;

import eu.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpiringMediaUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Leu/i;", "", "a", "b", "Leu/i$a;", "Leu/i$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface i {

    /* JADX INFO: compiled from: ExpiringMediaUiState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Leu/i$a;", "Leu/i;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements i {
        public static final a a = new a();
    }

    /* JADX INFO: renamed from: eu.i$b, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaUiState.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b'\u0010\u001fR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00048\u0006¢\u0006\f\n\u0004\b(\u0010!\u001a\u0004\b(\u0010#R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b \u0010\u0016R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b$\u0010\u001fR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b\u001c\u0010#¨\u0006*"}, d2 = {"Leu/i$b;", "Leu/i;", "", "alarmLogId", "", "LYt/f;", "items", "", "thumbnailTotalCount", "thumbnailTotalSize", "Leu/h$b;", "thumbnailItems", "fileTotalCount", "fileTotalSize", "Leu/h$a;", "fileItems", "<init>", "(JLjava/util/List;IJLjava/util/List;IJLjava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getAlarmLogId", "()J", "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "c", "I", "f", "g", "e", "h", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Success implements i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final long alarmLogId;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Yt.f> items;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final int thumbnailTotalCount;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final long thumbnailTotalSize;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final List<h.Thumbnail> thumbnailItems;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final int fileTotalCount;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final long fileTotalSize;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final List<h.File> fileItems;

        /* JADX WARN: Multi-variable type inference failed */
        public Success(long j, List<? extends Yt.f> list, int i, long j2, List<h.Thumbnail> list2, int i2, long j3, List<h.File> list3) {
            Intrinsics.j(list, "items");
            Intrinsics.j(list2, "thumbnailItems");
            Intrinsics.j(list3, "fileItems");
            this.alarmLogId = j;
            this.items = list;
            this.thumbnailTotalCount = i;
            this.thumbnailTotalSize = j2;
            this.thumbnailItems = list2;
            this.fileTotalCount = i2;
            this.fileTotalSize = j3;
            this.fileItems = list3;
        }

        public final List<h.File> a() {
            return this.fileItems;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFileTotalCount() {
            return this.fileTotalCount;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getFileTotalSize() {
            return this.fileTotalSize;
        }

        public final List<Yt.f> d() {
            return this.items;
        }

        public final List<h.Thumbnail> e() {
            return this.thumbnailItems;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return this.alarmLogId == success.alarmLogId && Intrinsics.e(this.items, success.items) && this.thumbnailTotalCount == success.thumbnailTotalCount && this.thumbnailTotalSize == success.thumbnailTotalSize && Intrinsics.e(this.thumbnailItems, success.thumbnailItems) && this.fileTotalCount == success.fileTotalCount && this.fileTotalSize == success.fileTotalSize && Intrinsics.e(this.fileItems, success.fileItems);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getThumbnailTotalCount() {
            return this.thumbnailTotalCount;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final long getThumbnailTotalSize() {
            return this.thumbnailTotalSize;
        }

        public int hashCode() {
            return (((((((((((((Long.hashCode(this.alarmLogId) * 31) + this.items.hashCode()) * 31) + Integer.hashCode(this.thumbnailTotalCount)) * 31) + Long.hashCode(this.thumbnailTotalSize)) * 31) + this.thumbnailItems.hashCode()) * 31) + Integer.hashCode(this.fileTotalCount)) * 31) + Long.hashCode(this.fileTotalSize)) * 31) + this.fileItems.hashCode();
        }

        public String toString() {
            return "Success(alarmLogId=" + this.alarmLogId + ", items=" + this.items + ", thumbnailTotalCount=" + this.thumbnailTotalCount + ", thumbnailTotalSize=" + this.thumbnailTotalSize + ", thumbnailItems=" + this.thumbnailItems + ", fileTotalCount=" + this.fileTotalCount + ", fileTotalSize=" + this.fileTotalSize + ", fileItems=" + this.fileItems + ")";
        }
    }
}
