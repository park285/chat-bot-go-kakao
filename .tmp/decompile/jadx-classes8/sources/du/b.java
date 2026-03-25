package du;

import Au.n;
import Yt.f;
import com.kakao.talk.drawer.expiring.model.ExpiringMediaItemKey;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u0082\u0001\t\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Ldu/b;", "", "a", "f", "b", "g", "e", "i", "h", "c", "d", "Ldu/b$a;", "Ldu/b$b;", "Ldu/b$c;", "Ldu/b$d;", "Ldu/b$e;", "Ldu/b$f;", "Ldu/b$g;", "Ldu/b$h;", "Ldu/b$i;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b {

    /* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldu/b$a;", "Ldu/b;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements b {
        public static final a a = new a();
    }

    /* JADX INFO: renamed from: du.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldu/b$b;", "Ldu/b;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C0354b implements b {
        public static final C0354b a = new C0354b();
    }

    /* JADX INFO: renamed from: du.b$c, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ldu/b$c;", "Ldu/b;", "LAu/n;", "item", "<init>", "(LAu/n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LAu/n;", "()LAu/n;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class MoveToChatLog implements b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final n item;

        public MoveToChatLog(n nVar) {
            Intrinsics.j(nVar, "item");
            this.item = nVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final n getItem() {
            return this.item;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MoveToChatLog) && Intrinsics.e(this.item, ((MoveToChatLog) other).item);
        }

        public int hashCode() {
            return this.item.hashCode();
        }

        public String toString() {
            return "MoveToChatLog(item=" + this.item + ")";
        }
    }

    /* JADX INFO: renamed from: du.b$d, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Ldu/b$d;", "Ldu/b;", "Lcom/kakao/talk/drawer/model/b;", "fileItem", "", "isWarehouseChat", "<init>", "(Lcom/kakao/talk/drawer/model/b;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/drawer/model/b;", "()Lcom/kakao/talk/drawer/model/b;", "b", "Z", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenWithDownloadFileIfNeeded implements b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final com.kakao.talk.drawer.model.b fileItem;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isWarehouseChat;

        public OpenWithDownloadFileIfNeeded(com.kakao.talk.drawer.model.b bVar, boolean z) {
            Intrinsics.j(bVar, "fileItem");
            this.fileItem = bVar;
            this.isWarehouseChat = z;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final com.kakao.talk.drawer.model.b getFileItem() {
            return this.fileItem;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIsWarehouseChat() {
            return this.isWarehouseChat;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenWithDownloadFileIfNeeded)) {
                return false;
            }
            OpenWithDownloadFileIfNeeded openWithDownloadFileIfNeeded = (OpenWithDownloadFileIfNeeded) other;
            return Intrinsics.e(this.fileItem, openWithDownloadFileIfNeeded.fileItem) && this.isWarehouseChat == openWithDownloadFileIfNeeded.isWarehouseChat;
        }

        public int hashCode() {
            return (this.fileItem.hashCode() * 31) + Boolean.hashCode(this.isWarehouseChat);
        }

        public String toString() {
            return "OpenWithDownloadFileIfNeeded(fileItem=" + this.fileItem + ", isWarehouseChat=" + this.isWarehouseChat + ")";
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldu/b$e;", "Ldu/b;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements b {
        public static final e a = new e();
    }

    /* JADX INFO: renamed from: du.b$f, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, d2 = {"Ldu/b$f;", "Ldu/b;", "", "message", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ShowToast implements b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int message;

        public ShowToast(int i) {
            this.message = i;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getMessage() {
            return this.message;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowToast) && this.message == ((ShowToast) other).message;
        }

        public int hashCode() {
            return Integer.hashCode(this.message);
        }

        public String toString() {
            return "ShowToast(message=" + this.message + ")";
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ldu/b$g;", "Ldu/b;", "<init>", "()V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements b {
        public static final g a = new g();
    }

    /* JADX INFO: renamed from: du.b$h, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ldu/b$h;", "Ldu/b;", "Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "key", "<init>", "(Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "()Lcom/kakao/talk/drawer/expiring/model/ExpiringMediaItemKey;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StartMediaDetailActivity implements b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final ExpiringMediaItemKey key;

        public StartMediaDetailActivity(ExpiringMediaItemKey expiringMediaItemKey) {
            Intrinsics.j(expiringMediaItemKey, "key");
            this.key = expiringMediaItemKey;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ExpiringMediaItemKey getKey() {
            return this.key;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartMediaDetailActivity) && Intrinsics.e(this.key, ((StartMediaDetailActivity) other).key);
        }

        public int hashCode() {
            return this.key.hashCode();
        }

        public String toString() {
            return "StartMediaDetailActivity(key=" + this.key + ")";
        }
    }

    /* JADX INFO: renamed from: du.b$i, reason: from toString */
    /* JADX INFO: compiled from: ExpiringMediaUiEvent.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, d2 = {"Ldu/b$i;", "Ldu/b;", "", "LYt/f;", "items", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StartSaveAll implements b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<f> items;

        /* JADX WARN: Multi-variable type inference failed */
        public StartSaveAll(List<? extends f> list) {
            Intrinsics.j(list, "items");
            this.items = list;
        }

        public final List<f> a() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StartSaveAll) && Intrinsics.e(this.items, ((StartSaveAll) other).items);
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        public String toString() {
            return "StartSaveAll(items=" + this.items + ")";
        }
    }
}
